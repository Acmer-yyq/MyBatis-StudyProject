package com.powernode.bank.service.impl;

import com.powernode.bank.dao.AccountDao;
import com.powernode.bank.dao.impl.AccountDaoImpl;
import com.powernode.bank.exceptions.MoneyNotEnoughException;
import com.powernode.bank.exceptions.TransferException;
import com.powernode.bank.pojo.Account;
import com.powernode.bank.service.AccountService;
import com.powernode.bank.utils.GenerateDaoProxy;
import com.powernode.bank.utils.SqlSessionUtil;
import org.apache.ibatis.session.SqlSession;

public class AccountServiceImpl implements AccountService {

//    private AccountDao accountDao = new AccountDaoImpl();
    //这是我们自己封装的
//    private AccountDao accountDao = (AccountDao)GenerateDaoProxy.generate(SqlSessionUtil.openSession(), AccountDao.class);
    // 好消息！！！其实以上所讲内容mybatis内部已经实现了。直接调用以下代码即可获取dao接口的代理类：
    // 在mybatis中实际上采用了代理模式。在内存中生成dao接口的代理类，然后创建代理类的实例
    private AccountDao accountDao = SqlSessionUtil.openSession().getMapper(AccountDao.class);
    // 使用以上代码的前提是：AccountMapper.xml文件中的namespace必须和dao接口的全限定名称一致，id必须和dao接口中方法名一致。
    @Override
    public void transfer(String fromActno, String toActno, double money) throws MoneyNotEnoughException, TransferException {
        // 添加事务控制代码
        SqlSession sqlSession = SqlSessionUtil.openSession();
        // 1、判断转出账户余额是否充足（select）
        Account fromAct = accountDao.selectByActno(fromActno);
        if (fromAct.getBalance() < money) {
            // 2、如果不足，提示用户
            throw new MoneyNotEnoughException("对不起，余额不足！");
        }
        // 3、充足，更新转出账户余额（update）
            //先更新内存中java对象account的余额
        Account toAct = accountDao.selectByActno(toActno);
        fromAct.setBalance(fromAct.getBalance() - money);
        toAct.setBalance(toAct.getBalance() + money);
        int cnt = accountDao.updateByActno(fromAct);


        //模拟异常
//        String s = null;
//        s.toString();

        // 4、更新转入账号余额（update）
        cnt += accountDao.updateByActno(toAct);
        if (cnt != 2) {
            throw new TransferException("转账异常，未知原因！");
        }

        // 提交事务
        sqlSession.commit();
        // 关闭事务
        SqlSessionUtil.close(sqlSession);
    }
}
