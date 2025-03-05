package com.powernode.mybatis.mapper;

import com.powernode.mybatis.pojo.Student;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface StudentMapper {

    int insertBatch(@Param("students") List<Student> students);
    int deleteByIds(@Param("ids") Long[] ids);
    List<Student> selectByChoose(@Param("name") String name, @Param("age") Integer age);
    int updateBySet(Student student);
    int updateId(Student student);

    List<Student> selectByMultipleConditionWithTrim(@Param("name") String name, @Param("age") Integer age);
    List<Student> selectByMultipleConditionWithWhere(@Param("name") String name, @Param("age") Integer age);

    List<Student> selectByMultipleCondition(@Param("name") String name, @Param("age") Integer age);

}
