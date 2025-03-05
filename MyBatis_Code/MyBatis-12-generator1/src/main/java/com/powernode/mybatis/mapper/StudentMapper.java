package com.powernode.mybatis.mapper;

import com.powernode.mybatis.pojo.Student;
import java.util.List;

public interface StudentMapper {
    int deleteByPrimaryKey(Integer sid);

    int insert(Student row);

    Student selectByPrimaryKey(Integer sid);

    List<Student> selectAll();

    int updateByPrimaryKey(Student row);
}