package com.powernode.mybatis.test;

import com.github.pagehelper.PageHelper;
import com.powernode.mybatis.mapper.StudentMapper;
import com.powernode.mybatis.pojo.Student;
import com.powernode.mybatis.utils.SqlSessionUtil;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Test;

import java.util.List;

public class MapperTest {

    @Test
    public void test2() {
        SqlSession sqlSession = SqlSessionUtil.openSession();
        StudentMapper stuMapper = sqlSession.getMapper(StudentMapper.class);
        int pageNum = 1;
        int pageSize = 3;
        PageHelper.startPage(pageNum, pageSize);
        List<Student> students = stuMapper.selectAll();
        students.forEach(student -> System.out.println(student));
        sqlSession.close();
    }

    @Test
    public void test1() {
        int pageSize = 3;
        int pageNum = 1;
        int pageIndex = (pageNum - 1) * pageSize;

        SqlSession sqlSession = SqlSessionUtil.openSession();
        StudentMapper stuMapper = sqlSession.getMapper(StudentMapper.class);
        List<Student> students = stuMapper.selectByPage(pageIndex, pageSize);
        students.forEach(student -> System.out.println(student));
        sqlSession.close();
    }
}
