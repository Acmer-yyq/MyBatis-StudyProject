package com.powernode.bank.utils;

import org.apache.ibatis.javassist.CannotCompileException;
import org.apache.ibatis.javassist.ClassPool;
import org.apache.ibatis.javassist.CtClass;
import org.apache.ibatis.javassist.CtMethod;
import org.apache.ibatis.mapping.SqlCommandType;
import org.apache.ibatis.session.SqlSession;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

/**
 * 工具类：动态生成Dao的实现类
 */
public class GenerateDaoProxy {
    /**
     * 生成dao接口实现类，并且将实现类的对象创建出来并返回
     * @param daoInterface dao接口
     * @return dao接口实现类的实例化对象
     */
    public static Object generate(SqlSession sqlSession, Class daoInterface){
        // 类池
        ClassPool pool = ClassPool.getDefault();
        // 生成代理类
        CtClass ctClass = pool.makeClass(daoInterface.getName() + "Proxy");
        // 接口
        CtClass ctInterface = pool.makeClass(daoInterface.getName());
        // 代理类实现接口
        ctClass.addInterface(ctInterface);
        // 获取所有的方法
        Method[] methods = daoInterface.getDeclaredMethods();
        Arrays.stream(methods).forEach(method -> {

            try {
                // 拼接方法的签名
                StringBuilder methodStr = new StringBuilder();
                methodStr.append("public ");
                String returnTypeName = method.getReturnType().getName();
                methodStr.append(returnTypeName);
                methodStr.append(" ");
                String methodName = method.getName();
                methodStr.append(methodName);
                methodStr.append("(");
                // 需要方法的形式参数列表
                Class<?>[] parameterTypes = method.getParameterTypes();
                for (int i = 0; i < parameterTypes.length; i++) {
                    methodStr.append(parameterTypes[i].getName());
                    methodStr.append(" arg" + i);
                    if (i != parameterTypes.length - 1) {
                        methodStr.append(",");
                    }
                }
                methodStr.append("){");
                // 方法体当中的代码怎么写？
                methodStr.append("org.apache.ibatis.session.SqlSession sqlSession = com.powernode.bank.utils.SqlSessionUtil.openSession();");
                // 获取sqlId（这里非常重要：因为这行代码导致以后namespace必须是接口的全限定接口名，sqlId必须是接口中方法的方法名。）
                String sqlId = daoInterface.getName() + "." + methodName;
                // 获取SqlCommondType，什么类型的sql语句
                SqlCommandType sqlCommondType= sqlSession.getConfiguration().getMappedStatement(sqlId).getSqlCommandType();
                if (sqlCommondType == SqlCommandType.INSERT) {
                    methodStr.append("Object obj = sqlSession.selectOne(\"" + sqlId + "\", arg0);");
                    methodStr.append("return (" + returnTypeName + ")obj;");
                } else if (sqlCommondType == SqlCommandType.UPDATE) {
                    methodStr.append("return sqlSession.update(\"" + sqlId + "\", arg0);");
                } else if (sqlCommondType == SqlCommandType.DELETE) {

                } else if (sqlCommondType == SqlCommandType.SELECT) {
                    String returnType = method.getReturnType().getName();
                    methodStr.append("return (" + returnType + ")sqlSession.selectOne(\"" + sqlId + "\", arg0);");
                }
                methodStr.append("}");
                System.out.println(methodStr);
                // 创建CtMethod对象
                CtMethod ctMethod = CtMethod.make(methodStr.toString(), ctClass);
                // 将方法添加到类
                ctClass.addMethod(ctMethod);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        Object obj = null;
        try {
            // 创建代理对象
            Class<?> clazz = ctClass.toClass();
            //Constructor<?> defaultCon = clazz.getDeclaredConstructor();
            obj = clazz.newInstance();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return obj;
    }
}
