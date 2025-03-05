package com.powernode.mybatis.test;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Test;

import java.io.IOException;

public class ConfigurationTest {

    @Test
    public void testDataSource() throws Exception {
        // 获取SqlSessionFactory对象（默认方式）
        SqlSessionFactoryBuilder sqlSessionFactoryBuilder = new SqlSessionFactoryBuilder();
//        SqlSessionFactory对象：一个SqlSessionFactory对应一个environment，一个environment通常是一个数据库
        // 这种方式是获取默认环境
        SqlSessionFactory sqlSessionFactory = sqlSessionFactoryBuilder.build(Resources.getResourceAsStream("mybatis-config.xml"));
        SqlSession sqlSession1 = sqlSessionFactory.openSession();
        sqlSession1.insert("yyyyq.insertStu");
        sqlSession1.commit();
        sqlSession1.close();

        SqlSession sqlSession2 = sqlSessionFactory.openSession();
        sqlSession2.insert("yyyyq.insertStu");
        sqlSession2.commit();
        sqlSession2.close();

    }
    @Test
    public void testEnvironment() throws Exception {
        // 获取SqlSessionFactory对象（默认方式）
        SqlSessionFactoryBuilder sqlSessionFactoryBuilder = new SqlSessionFactoryBuilder();
//        SqlSessionFactory对象：一个SqlSessionFactory对应一个environment，一个environment通常是一个数据库
        // 这种方式是获取默认环境
        SqlSessionFactory sqlSessionFactory = sqlSessionFactoryBuilder.build(Resources.getResourceAsStream("mybatis-config.xml"));
        SqlSession sqlSession = sqlSessionFactory.openSession();
        sqlSession.insert("yyyyq.insertStu");
        sqlSession.commit();
        sqlSession.close();
        // 这种方式是通过环境id来使用指定的环境
        SqlSessionFactory sqlSessionFactory1 = sqlSessionFactoryBuilder.build(Resources.getResourceAsStream("mybatis-config.xml"), "b·");
        SqlSession sqlSession1 = sqlSessionFactory1.openSession();
        sqlSession1.insert("yyyyq.insertStu");
        sqlSession1.commit();
        sqlSession1.close();

    }
}
