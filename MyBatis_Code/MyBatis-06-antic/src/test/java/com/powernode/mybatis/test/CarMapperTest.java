package com.powernode.mybatis.test;

import com.powernode.mybatis.mapper.CarMapper;
import com.powernode.mybatis.pojo.Stu;
import com.powernode.mybatis.utils.SqlSessionUtil;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.util.List;

public class CarMapperTest {
    @Test
    public void test5() {
        SqlSession sqlSession = SqlSessionUtil.openSession();
        CarMapper mapper = sqlSession.getMapper(CarMapper.class);
        Stu stu = new Stu(null, "ppp", 20L, "男");
        mapper.insertStuUseGeneratedKeys(stu);
        System.out.println(stu);
        sqlSession.commit();
        sqlSession.close();
    }

    @Test
    public void test4() {
        SqlSession sqlSession = SqlSessionUtil.openSession();
        CarMapper mapper = sqlSession.getMapper(CarMapper.class);
        List<Stu> stus = mapper.selectByBrandLike("AX");
        stus.forEach(stu -> System.out.println(stu));
        sqlSession.close();
    }
    @Test
    public void test03() {
        SqlSession sqlSession = SqlSessionUtil.openSession();
        CarMapper mapper = sqlSession.getMapper(CarMapper.class);
        int cnt = mapper.deleteBatchById("32,33,36");
        System.out.println(cnt);
        sqlSession.commit();
        sqlSession.close();
    }
    @Test
    public void test02() {
        SqlSession sqlSession = SqlSessionUtil.openSession();
        CarMapper mapper = sqlSession.getMapper(CarMapper.class);
        List<Stu> stus = mapper.selectAllByAscOrDesc("asc");
        stus.forEach(stu -> System.out.println(stu));
        sqlSession.close();
    }
    @Test
    public void test01() {
        SqlSession sqlSession = SqlSessionUtil.openSession();
        CarMapper mapper = sqlSession.getMapper(CarMapper.class);
        List<Stu> stus = mapper.selectByStuName("qwq");
        stus.forEach(stu -> System.out.println(stu));
        sqlSession.close();
    }
}
