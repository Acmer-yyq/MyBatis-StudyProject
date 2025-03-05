package com.powernode.mybatis.mapper;

import com.powernode.mybatis.pojo.Student;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface StudentMapper {

    @Insert("insert into t_stu values(#{sid}, #{sname}, null)")
    int insert(Student student);
}
