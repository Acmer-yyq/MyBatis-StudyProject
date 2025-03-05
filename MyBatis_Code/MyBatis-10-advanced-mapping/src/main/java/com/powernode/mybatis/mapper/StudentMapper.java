package com.powernode.mybatis.mapper;

import com.powernode.mybatis.pojo.Student;

import java.util.List;

public interface StudentMapper {

    List<Student> selectByCidStep2(Integer cid);

    Student selectByIdStep1(Integer id);

    Student selectByIdAss(Integer id);

    Student selectById(Integer id);
}
