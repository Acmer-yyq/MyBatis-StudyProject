package com.powernode.mybatis.mapper;

import com.powernode.mybatis.pojo.Student;
import org.apache.ibatis.annotations.MapKey;

import java.util.List;
import java.util.Map;

public interface StudentMapper {


    List<Student> selectAllByResultMap();

    /**
     * {
     * 1={sex=男, name=张三, birth=1980-10-11, id=1, age=20, height=1.81},
     * 2={sex=男, name=李四, birth=1988-10-11, id=2, age=18, height=1.83},
     * 3={sex=男, name=赵六, birth=2025-03-01, id=3, age=20, height=1.82}
     * }
     */
    /**
     * 获取所有的Car，返回一个Map集合。
     * Map集合的key是Car的id。
     * Map集合的value是对应Car。
     * @return
     */
    @MapKey("id")
    Map<Long,Map<String,Object>> selectAllRetMap();
    List<Map<String, Object>> selectAllRetListMap();
    Map<String, Object> selectByIdRetMap(Long id);
    List<Student> selectAll();
    Student selectById(Long id);
}
