package com.powernode.mybatis.mapper;

import com.powernode.mybatis.pojo.Clazz;

public interface ClazzMapper {

    Clazz selectByStep1(Integer cid);
    Clazz selectByCollection(Integer cid);
    Clazz selectByIdStep2(Integer cid);
}
