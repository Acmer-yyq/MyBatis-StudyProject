package com.powernode.bank.dao;

import com.powernode.bank.pojo.Account;

/**
 * 账户的DAO对象。负责t_act表的CRUD
 * 没有任何业务逻辑
 */
public interface AccountDao {
    /**
     * 根据账号查询账户信息
     * @param arg0 账 账户信息号
     * @return
     */
    Account selectByActno(String arg0);

    /**
     * 更新账户信息
     * @param arg0 被更新的账户对象
     * @return 1表示成功，其他失败
     */
    int updateByActno(Account arg0);
}
