package com.powernode.mybatis.mapper;

import com.powernode.mybatis.pojo.Student;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface StudentMapper {

    List<Student>  selectAll();
    List<Student> selectByPage(@Param("startIndex") int startIndex, @Param("pageSize") int pageSize);
}
