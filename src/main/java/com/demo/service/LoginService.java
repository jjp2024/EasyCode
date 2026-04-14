package com.demo.service;

public class LoginService {

    public String login(String username, String password) {
        //用户名为空，返回：用户名不能为空
        if (username == null || username.isEmpty()) {
            return "用户名不能为空";
        }
        //密码为空，返回：密码不能为空
        if (password == null || password.isEmpty()) {
            return "密码不能为空";
        }
        //用户名是 admin 且密码是 123456，返回：登录成功
        if (username.equals("admin") && password.equals("123456")) {
            return "登录成功";
        }
        //其他情况，返回：用户名或密码错误
        return "用户名或密码错误";

    }
}