package com.powernode.mybatis.test;

import com.powernode.mybatis.mapper.StudentMapper;
import com.powernode.mybatis.pojo.Student;
import com.powernode.mybatis.utils.SqlSessionUtil;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Test;

public class MapperTest {

    @Test
    public void test2() throws Exception {
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(Resources.getResourceAsStream("mybatis-config.xml"));
        SqlSession sqlSession1 = sqlSessionFactory.openSession();
        SqlSession sqlSession2 = sqlSessionFactory.openSession();

        StudentMapper mapper1 = sqlSession1.getMapper(StudentMapper.class);
        Student stu1 = mapper1.selectById(1);
        System.out.println(stu1);
        StudentMapper mapper2 = sqlSession2.getMapper(StudentMapper.class);
        Student stu2 = mapper2.selectById(1);
        System.out.println(stu2);

        sqlSession1.close();
        sqlSession2.close();
    }

    @Test
    public void test1() {
        SqlSession sqlSession = SqlSessionUtil.openSession();
        StudentMapper stuMapper = sqlSession.getMapper(StudentMapper.class);
        Student student = stuMapper.selectById(1);
        System.out.println(student);
        Student student1 = stuMapper.selectById(1);
        System.out.println(student1);
        sqlSession.close();
    }
}
