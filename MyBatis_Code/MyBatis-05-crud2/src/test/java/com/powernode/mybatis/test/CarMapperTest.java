package com.powernode.mybatis.test;

import com.powernode.mybatis.mapper.CarMapper;
import com.powernode.mybatis.pojo.Stu;
import com.powernode.mybatis.utils.SqlSessionUtil;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

public class CarMapperTest {

    @Test
    public void testInsert(){
        SqlSession sqlSession = SqlSessionUtil.openSession();
        CarMapper mapper = sqlSession.getMapper(CarMapper.class);
        Stu stu = new Stu(null, "www", 12L, "男");
        int cnt = mapper.insert(stu);
        System.out.println(cnt);
        sqlSession.commit();
    }

    @Test
    public void testDelete(){

    }
    @Test
    public void testUpdate(){

    }
    @Test
    public void testSelectById(){

    }
    @Test
    public void testSelectAll(){

    }
}

