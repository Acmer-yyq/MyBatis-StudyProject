package com.powernode.mybatis.test;

import com.powernode.mybatis.mapper.StudentMapper;
import com.powernode.mybatis.pojo.Student;
import com.powernode.mybatis.utils.SqlSessionUtil;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.util.List;
import java.util.Map;

public class StudentMapperTest {
    @Test
    public void selectAllByResultMap(){
        SqlSession sqlSession = SqlSessionUtil.openSession();
        StudentMapper mapper = sqlSession.getMapper(StudentMapper.class);
        List<Student> student = mapper.selectAllByResultMap();
        student.forEach(stu -> {
            System.out.println(stu);
        });
        sqlSession.close();
    }
    @Test
    public void selectAllRetMap(){
        SqlSession sqlSession = SqlSessionUtil.openSession();
        StudentMapper mapper = sqlSession.getMapper(StudentMapper.class);
        Map<Long, Map<String, Object>> student = mapper.selectAllRetMap();
        System.out.println(student);
        sqlSession.close();
    }
    @Test
    public void selectAllRetListMap(){
        SqlSession sqlSession = SqlSessionUtil.openSession();
        StudentMapper mapper = sqlSession.getMapper(StudentMapper.class);
        List<Map<String, Object>> student = mapper.selectAllRetListMap();
        student.forEach(stu -> {
            System.out.println(stu);
        });
        sqlSession.close();
    }
    @Test
    public void selectByIdRetMap(){
        SqlSession sqlSession = SqlSessionUtil.openSession();
        StudentMapper mapper = sqlSession.getMapper(StudentMapper.class);
        Map<String, Object> students = mapper.selectByIdRetMap(1L);
        System.out.println(students);
        sqlSession.close();
    }
    @Test
    public void selectAll(){
        SqlSession sqlSession = SqlSessionUtil.openSession();
        StudentMapper mapper = sqlSession.getMapper(StudentMapper.class);
        List<Student> student = mapper.selectAll();
        student.forEach(stu -> {
            System.out.println(stu);
        });
        sqlSession.close();
    }
    @Test
    public void testSelectStudentById(){
        SqlSession sqlSession = SqlSessionUtil.openSession();
        StudentMapper mapper = sqlSession.getMapper(StudentMapper.class);
        Student student = mapper.selectById(1L);
        System.out.println(student);
        sqlSession.close();
    }
}
