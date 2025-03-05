package com.powernode.mybatis.test;

import com.powernode.mybatis.mapper.StudentMapper;
import com.powernode.mybatis.pojo.Student;
import com.powernode.mybatis.utils.SqlSessionUtil;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class StudentMapperTest {

    @Test
    public void testStudent8() {
        SqlSession sqlSession = SqlSessionUtil.openSession();
        StudentMapper mapper = sqlSession.getMapper(StudentMapper.class);
        List<Student> students = new ArrayList<>();
        Student student1 = new Student(null, "小猫", 22,1.76, new Date(2000, 11, 22), '女');
        Student student2 = new Student(null, "小狗", 23,1.77, new Date(2001, 9, 2), '女');
        Student student3 = new Student(null, "小猪", 24,1.78, new Date(2002, 1, 12), '女');
        students.add(student1);
        students.add(student2);
        students.add(student3);
        mapper.insertBatch(students);
        sqlSession.commit();
        sqlSession.close();
    }
    @Test
    public void testStudent7() {
        SqlSession sqlSession = SqlSessionUtil.openSession();
        StudentMapper mapper = sqlSession.getMapper(StudentMapper.class);
        Long[] ids = {5L, 6L};
        mapper.deleteByIds(ids);
        sqlSession.commit();
        sqlSession.close();
    }

    @Test
    public void testStudent6() {
        SqlSession sqlSession = SqlSessionUtil.openSession();
        StudentMapper mapper = sqlSession.getMapper(StudentMapper.class);
        List<Student> stus = mapper.selectByChoose(null, 20);
        stus.forEach(student -> System.out.println(student));
        sqlSession.close();
    }
    @Test
    public void testStudent5() {
        SqlSession sqlSession = SqlSessionUtil.openSession();
        StudentMapper mapper = sqlSession.getMapper(StudentMapper.class);
        Student student = new Student(5L,null,null,null,null, '女');
        mapper.updateBySet(student);
        sqlSession.commit();
        sqlSession.close();
    }

    @Test
    public void testStudent4() {
        SqlSession sqlSession = SqlSessionUtil.openSession();
        StudentMapper mapper = sqlSession.getMapper(StudentMapper.class);
        Student student = new Student(5L,null,null,null,null, '女');
        mapper.updateId(student);
        sqlSession.commit();
        sqlSession.close();
    }

    @Test
    public void testStudent3() {
        SqlSession sqlSession = SqlSessionUtil.openSession();
        StudentMapper mapper = sqlSession.getMapper(StudentMapper.class);
//        List<Student> stus = mapper.selectByMultipleConditionWithWhere("张", 10);
        List<Student> stus = mapper.selectByMultipleConditionWithTrim("张", null);
        stus.forEach(student -> System.out.println(student));
        sqlSession.close();
    }

    @Test
    public void testStudent2() {
        SqlSession sqlSession = SqlSessionUtil.openSession();
        StudentMapper mapper = sqlSession.getMapper(StudentMapper.class);
//        List<Student> stus = mapper.selectByMultipleConditionWithWhere("张", 10);
        List<Student> stus = mapper.selectByMultipleConditionWithWhere("", null);
        stus.forEach(student -> System.out.println(student));
        sqlSession.close();
    }
    @Test
    public void testStudent1() {
        SqlSession sqlSession = SqlSessionUtil.openSession();
        StudentMapper mapper = sqlSession.getMapper(StudentMapper.class);
        List<Student> stus = mapper.selectByMultipleCondition("张", 10);
        stus.forEach(student -> System.out.println(student));
        sqlSession.close();
    }
}
