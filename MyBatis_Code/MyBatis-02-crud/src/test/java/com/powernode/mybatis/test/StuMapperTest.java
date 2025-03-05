package com.powernode.mybatis.test;

import com.powernode.mybatis.pojo.Stu;
import com.powernode.mybatis.utils.SqlSessionUtil;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StuMapperTest {
    @Test
    public void testNamespace(){
        // 获取SqlSession对象
        SqlSession sqlSession = SqlSessionUtil.openSession();
        // 执⾏SQL语句
        List<Object> stus = sqlSession.selectList("qqqq.selectAll");
        //List<Object> stus = sqlSession.selectList("selectAll");
        // 输出结果
        stus.forEach(stu -> System.out.println(stu));
    }
    @Test
    public void testSelectAll(){
        SqlSession sqlSession = SqlSessionUtil.openSession();
        // 数据封装

        //第二个参数：封装数据的对象
        List<Object> student = sqlSession.selectList("selectAll");
        for (Object stu : student) {
            System.out.println(stu);
        }


        sqlSession.close();
    }
    @Test
    public void testSelectStuPojo(){
        SqlSession sqlSession = SqlSessionUtil.openSession();
        // 数据封装

        //第二个参数：封装数据的对象
        Object student = sqlSession.selectOne("selectStu", 1);
        System.out.println(student);

        sqlSession.close();
    }
    @Test
    public void testUpdateStuPojo(){
        SqlSession sqlSession = SqlSessionUtil.openSession();
        // 数据封装
        Stu stu = new Stu(21L, "QWQ",20L, "男");
        //第二个参数：封装数据的对象
        int cnt = sqlSession.update("updateStu", stu);
        System.out.println(cnt);
        sqlSession.commit();
        sqlSession.close();
    }
    @Test
    public void testDelById(){
        SqlSession sqlSession = SqlSessionUtil.openSession();

        //第二个参数：封装数据的对象
        int cnt = sqlSession.delete("deleteStu", 20);
        System.out.println(cnt);
        sqlSession.commit();
        sqlSession.close();
    }

    @Test
    public void testInsetStuPojo(){
        SqlSession sqlSession = SqlSessionUtil.openSession();
        // 数据封装
        Stu stu = new Stu(null, "QWQ",20L, "男");
        //第二个参数：封装数据的对象
        int cnt = sqlSession.insert("insertStu", stu);
        System.out.println(cnt);
        sqlSession.commit();
        sqlSession.close();
    }
    @Test
    public void testInsetStu(){
        SqlSession sqlSession = SqlSessionUtil.openSession();
        // 先使用Map集合进行数据封装
        Map<String, Object> map = new HashMap<>();
        map.put("name", "qwq");
        map.put("age", "1");
        map.put("sex", "男");
        //第二个参数：封装数据的对象
        int cnt = sqlSession.insert("insertStu", map);
        System.out.println(cnt);
        sqlSession.commit();
        sqlSession.close();
    }
}
