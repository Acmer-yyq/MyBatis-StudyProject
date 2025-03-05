package com.powernode.mybatis.test;

import com.powernode.mybatis.mapper.StudentMapper;
import com.powernode.mybatis.pojo.Student;
import com.powernode.mybatis.pojo.StudentExample;
import com.powernode.mybatis.utils.SqlSessionUtil;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.util.List;

public class MapperTest {

    @Test
    public void test1(){
        SqlSession sqlSession = SqlSessionUtil.openSession();
        StudentMapper mapper = sqlSession.getMapper(StudentMapper.class);
//        Student student = mapper.selectByPrimaryKey(2);
//        System.out.println(student);
//        List<Student> students = mapper.selectByExample(null);
//        students.forEach(student -> System.out.println(student));

        StudentExample studentExample = new StudentExample();
        studentExample.createCriteria().andSnameLike("王五").andCidEqualTo(1000);
        studentExample.or().andCidEqualTo(1001);
        List<Student> students = mapper.selectByExample(studentExample);
        students.forEach(student -> System.out.println(student));
        sqlSession.close();
    }
}
