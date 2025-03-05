package com.powernode.mybatis.mapper;

import com.powernode.mybatis.pojo.Stu;

import java.util.List;

public interface CarMapper {
    int insert(Stu stu);

    int deleteById(Long id);

    int update(Stu stu);

    Stu selectById(Long id);

    List<Stu> selectAll();
}

