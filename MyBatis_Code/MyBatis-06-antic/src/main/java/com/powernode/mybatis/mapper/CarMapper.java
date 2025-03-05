package com.powernode.mybatis.mapper;

import com.powernode.mybatis.pojo.Stu;

import java.util.List;

public interface CarMapper {
    /**
     * 插入学生信息，并使用生成的主键
     * @param stu
     * @return
     */
    int insertStuUseGeneratedKeys(Stu stu);

    /**
     * 根据用户姓名进行模糊查询
     * @param name
     * @return
     */
    List<Stu> selectByBrandLike(String name);
    /**
     * 根据姓名批量删除
     * @param ids
     * @return
     */
    int deleteBatchById(String ids);    /**
     * 查询所有学生，根据asc或desc按年龄排序
     * @param ascOrDesc
     * @return
     */
    List<Stu> selectAllByAscOrDesc(String ascOrDesc);

    /**
     * 根据姓名查询学生信息
     * @param name
     * @return
     */
    List<Stu> selectByStuName(String name);
}
