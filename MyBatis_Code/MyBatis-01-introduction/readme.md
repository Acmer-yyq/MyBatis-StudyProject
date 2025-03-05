开发我的第一个MyBatis程序

1、resources目录：
    放在这个目录当中的，一般都是资源文件，配置文件。
    直接放到resours目录下的资源，等同于放到了类的根路径下

2、开发步骤

* 第一步：设置打包方式 <packaging>jar</packaging>
* 第二步：引入依赖
    - mybatis依赖
    - mysql驱动依赖
* 第三步：编写mybatis核心配置文件：mybatis-config.xml
    注意：
        第一：这个文件名不是唯一，一板叫mybatis-config.xml
        第二：文件位置也不是固定，一般放到类的根路径下
    mybatis-config.xml文件的配置信息不理解没关系，先把连接数据库的信息修改一下即可，其他不动
* 第四步：编写XxxxMapper.xml文件
    这个配置文件中编写SQL语句
    这个文件名也不是固定的，放的位置也不是固定的，我们这里给它起个名字，叫做：CarMapper.xml
    把它暂时放到类的根路径下
* 第五步：在mybatis-config.xml文件中指定XxxxMapper.xml文件的路径：
      <mapper resource="CarMapper.xml"/>
    注意：resource属性自动会从类的根路径下开始查找资源。

* 第六步：编写MyBatis程序。（使用mybatis的类库，编写mybatis程序，连接数据库，做增删改查就行）
    在mybatis中，负责执行SQL语句的那个对象叫啥？
        SqlSession
    SqlSession是专门用来执行SQL语句的，是一个Java程序和数据库之间的一次会话
    要想获取SqlSession对象，需要先获取SqlSessionFactory对象，通过SqlSessionFactory工厂来生产SQlSession对象
    怎么获取SqlSessionFactory对象？
        需要先获取SqlSessionFactoryBuilder对象
        通过SqlSessionFactoryBuilder对象的build方法，来获取一个SqlSessionFactory对象

    mybatis的核心对象包括：
         SqlSessionFactoryBuilder
         SqlSessionFactory
         SqlSession
* 

3、从 XML 中构建 SqlSessionFactory
    通过官方这句话，你能想到什么？
        第一：在MyBatis中一定是有个很重要的对象，这个对象是 SqlSessionFactory对象
        第二：SqlSessionFactory对象的创建需要XML
    XML是什么？
        它一定是一个配置文件

4、mybatis中有两个主要的配置文件：
    一个是：mybatis-config.xml，这是核心配置文件，主要配置连接数据库的信息等（一个）
    另一个是：XxxxMapper.xml，这个文件是专门用来编写SQL语句的配置文件（一个表一个）
        eg：t_user表，一般会对应一个UserMapper.xml

5、关于第一个程序的细节
    mybatis中sql语句的结尾";"可以省略
    Resources.getResourceAsStream
        小技巧，以后凡是遇到resource这个单词，大部分情况下 ，这种加载资源的方式是从类的根路径下开始加载（查找）
        优点：可移植性强，从windows移植到linux不需要修改代码
    InputStream is = new FileInputStream("D:/mybatis-config.xml"); 
        这种方式也行，但是有缺点，可移植性差（别的os下导致路径无效）
    经过测试说明：
        mybatis核⼼配置⽂件的名字是随意的，存放路径也是随意的。
        虽然mybatis核⼼配置⽂件的名字不是固定的，但通常该⽂件的名字叫做：mybatis-config.xml
        虽然mybatis核⼼配置⽂件的路径不是固定的，但通常该⽂件会存放到类路径当中，这样让项⽬的移植更 加健壮
    InputStream is = ClassLoader.getSystemClassLoader().getResourceAsStream("mybatis-config.xml");
        ClassLoader.getSystemClassLoader()获取系统的类加载器
        类加载器有个方法叫getResourceAsStream
        它就是从类路径加载资源的
        通过源代码分析发现：
            InputStream is = Resources.getResourceAsStream("mybatis-config.xml");
            底层代码实现其实就是
            InputStream is = ClassLoader.getSystemClassLoader().getResourceAsStream("mybatis-config.xml");

6、关于mybatis的事务管理机制。（深度剖析）
    在mybatis-config.xml中，可以通过以下的配置进行mybatis的事务管理
        <transactionManager type="JDBC"/>
    type属性的值包括两个（不区分大小写）：
        JDBC
        MANAGED
    在mybatis中提供了两种事务管理机制：
        第一种：JDBC：
            mybatis框架自己管理事务，自己采用原生的JDBC代码去管理事务：
                conn.setAutoCommit(false); 开启事务
                ...业务处理...
                conn.commit(); 手动提交事务
            底层创建的事务管理器对象：JdbcTransaction对象。
            如果编写的代码如下：（不建议）
                SqlSession sqlSession = sqlSessionFactory.openSession();
                表示没有开启事务。因为这种方式压根不会执行conn.setAutoCommit(false);
                在JDBC事务中，没有执行conn.setAutoCommit(false);那么autoCommit就是true
                如果autoCommit就是true，就表示没有开启事务。只要执行任意一条DML语句就提交一次。
        第二种：MANAGED：
            mybatis不再负责事务的管理了。事务管理交给其他容器来负责。例如：spring。
            对于当前只有mybatis的情况下，如果设为MANAGED，那么事务这块是没人管的，也就没开启事务。
            只要执行任意一条DML语句就提交一次。
    JDBC中的事务：
        如果没有在JDBC代码中执行：conn.setAutoCommit(false);的话，默认的autoCommit是true。
    重点：
        以后注意了，只要你的autoCommit是true，就表示没有开启事务；为false，就表示开启了事务。

7、关于mybatis集成日志组件。调试更加方便
    指定 MyBatis 所用日志的具体实现，未指定时将自动查找。
    只要开启即可。怎么开启？在mybatis-config.xml文件中使用settings标签进行配置开启
    <settings>
        <setting name="logImpl" value="STDOUT_LOGGING"/>
    </settings>
    这个标签编写的。
    集成logback日志框架。
        logback日志框架实现了slf4j标准（沙拉风：日志门面。日志标准。）
        第一步：引入logback的依赖。
            <!--logback依赖-->
            <dependency>
                <groupId>ch.qos.logback</groupId>
                <artifactId>logback-classic</artifactId>
                <version>1.2.3</version>
            </dependency>
        第二部：引入logback所必须的xml配置文件。
            这个配置文件的名字必须叫做：logback.xml或者logback-test.xml，不能是其他名字。
            这个配置文件必须放在类的根路径下，不能是其他位置。
        