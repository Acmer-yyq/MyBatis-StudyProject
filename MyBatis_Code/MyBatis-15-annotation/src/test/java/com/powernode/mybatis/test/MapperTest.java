package com.powernode.mybatis.test;

import com.powernode.mybatis.mapper.StudentMapper;
import com.powernode.mybatis.pojo.Student;
import com.powernode.mybatis.utils.SqlSessionUtil;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.util.List;

public class MapperTest {

    @Test
    public void test1() {
        SqlSession sqlSession = SqlSessionUtil.openSession();
        StudentMapper stuMapper = sqlSession.getMapper(StudentMapper.class);
        stuMapper.insert(new Student(1, "张三"));
        sqlSession.commit();
        sqlSession.close();
    }
}
