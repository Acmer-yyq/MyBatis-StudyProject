package com.powernode.mybatis.test;

import com.powernode.mybatis.mapper.StudentMapper;
import com.powernode.mybatis.pojo.Student;
import com.powernode.mybatis.utils.SqlSessionUtil;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

public class MapperTest {

    @Test
    public void test3() {
        SqlSession sqlSession = SqlSessionUtil.openSession();
        StudentMapper stuMapper = sqlSession.getMapper(StudentMapper.class);
        Student student = stuMapper.selectByIdStep1(1);
        //System.out.println(student);
        String sname = student.getSname();
        System.out.println(sname);
        sqlSession.close();
    }
    @Test
    public void test2() {
        SqlSession sqlSession = SqlSessionUtil.openSession();
        StudentMapper stuMapper = sqlSession.getMapper(StudentMapper.class);
        Student student = stuMapper.selectByIdAss(1);
        System.out.println(student);
        sqlSession.close();
    }
    @Test
    public void test1() {
        SqlSession sqlSession = SqlSessionUtil.openSession();
        StudentMapper stuMapper = sqlSession.getMapper(StudentMapper.class);
        Student student = stuMapper.selectById(1);
        sqlSession.close();
    }
}
