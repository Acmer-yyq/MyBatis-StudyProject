package com.powernode.junit.service;

import org.junit.Assert;
import org.junit.Test;

/**
 * 单元测试类
 * @author yyq"
 */
public class MathServiceTest { //名字规范：类名+Test
    //测试方法规范：public void testXxx(){}
    @Test
    public void testSum() {
        //两个重要概念：一个是实际值，一个是期望值
        MathService mathService = new MathService();
        int ans = mathService.sum(1, 2);
        int expected = 3;
        //加断言进行测试
        Assert.assertEquals(expected, ans);
    }

}
