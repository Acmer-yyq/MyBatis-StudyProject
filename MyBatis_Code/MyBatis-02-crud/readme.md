# 使用mybatis完成CRUD

CRUD：增删改查

## 1、insert

```xml
<insert id="insertStu">
        insert into student(name,age,sex) values ("qaq", 20, '男')
</insert>
```

存在的问题是：SQL语句中的值不应该写死，值应该是⽤户提供的。之前的JDBC代码是这样写的：

```java
// JDBC中使⽤ ? 作为占位符。那么MyBatis中会使⽤什么作为占位符呢？
String sql = "insert into t_car(car_num,brand,guide_price,produce_time,car_
type) values(?,?,?,?,?)";
// ......
// 给 ? 传值。那么MyBatis中应该怎么传值呢？
ps.setString(1,"103");
ps.setString(2,"奔驰E300L");
ps.setDouble(3,50.3);
ps.setString(4,"2022-01-01");
ps.setString(5,"燃油⻋");
```

在MyBatis中可以这样做：

​	在Java程序中，将数据放到Map集合中

​	在sql语句中使⽤ #{map集合的key} 来完成传值，#{} 等同于JDBC中的 ? ，#{}就是占位符

Java程序这样写：

```java
public class StuMapperTest {
    @Test
    public void testInsetStu(){
        SqlSession sqlSession = SqlSessionUtil.openSession();
        // 先使用Map集合进行数据封装
        Map<String, Object> map = new HashMap<>();
        map.put("name", "qwq");
        map.put("age", "1");
        map.put("sex", "男");
        //第二个参数：封装数据的对象
        int cnt = sqlSession.insert("insertStu", map);
        System.out.println(cnt);
        sqlSession.commit();
        sqlSession.close();
    }
}
```

\#{} 的⾥⾯必须填写map集合的key，不能随便写。

```xml
<insert id="insertStu">
        insert into student(name,age,sex) values (#{name}, #{age}, #{sex})
</insert>
```

使⽤Map集合可以传参，那使⽤pojo（简单普通的java对象）可以完成传参吗？

第⼀步：定义⼀个pojo类Car，提供相关属性。

```java
package com.powernode.mybatis.pojo;

/**
 * 封装学生信息的普通java类
 */
public class Stu {
    // 数据库的字段和类属性一一对应
    private Long id;
    private String name;
    private Long age;
    private String sex;

    public Stu(Long id, String name, Long age, String sex) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.sex = sex;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getAge() {
        return age;
    }

    public void setAge(Long age) {
        this.age = age;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    @Override
    public String toString() {
        return "Stu{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", sex='" + sex + '\'' +
                '}';
    }
}

```

第⼆步：Java程序

```java
 public void testInsetStuPojo(){
        SqlSession sqlSession = SqlSessionUtil.openSession();
        // 数据封装
        Stu stu = new Stu(null, "QWQ",20L, "男");
        //第二个参数：封装数据的对象
        int cnt = sqlSession.insert("insertStu", stu);
        System.out.println(cnt);
        sqlSession.commit();
        sqlSession.close();
}
```

第三步：SQL语句

```xml
<insert id="insertStu">
        insert into student(id,name,age,sex) values (#{id}, #{name}, #{age}, #{sex})
    </insert>
```

