package com.demo.model; // 包名和你新建的一致

public class User {
    private String name;
    private int age;

    // 必须有无参构造（Jackson 序列化/反序列化需要）
    public User() {}

    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getter + Setter（Jackson 要读取/写入属性）
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
}