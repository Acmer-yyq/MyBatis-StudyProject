package com.powernode.mybatis.test;

import com.powernode.mybatis.mapper.ClazzMapper;
import com.powernode.mybatis.mapper.StudentMapper;
import com.powernode.mybatis.pojo.Clazz;
import com.powernode.mybatis.pojo.Student;
import com.powernode.mybatis.utils.SqlSessionUtil;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

public class MapperTest2 {

    @Test
    public void test2() {
        SqlSession sqlSession = SqlSessionUtil.openSession();
        ClazzMapper claMapper = sqlSession.getMapper(ClazzMapper.class);
        Clazz clazz = claMapper.selectByStep1(1000);
        System.out.println(clazz);
        sqlSession.close();
    }
    @Test
    public void test1() {
        SqlSession sqlSession = SqlSessionUtil.openSession();
        ClazzMapper claMapper = sqlSession.getMapper(ClazzMapper.class);
        Clazz clazz = claMapper.selectByCollection(1000);
        System.out.println(clazz);
        sqlSession.close();
    }
}
