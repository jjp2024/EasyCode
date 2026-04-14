# EasyCode 项目

## 📌 项目简介
EasyCode 是一个基于 **Java 17** + **Maven** 的示例项目，用于演示 Java 单元测试、日志记录、配置管理等基础功能。

## 🛠️ 技术栈
- **JDK**: 17 或更高版本（当前环境兼容 JDK 23）
- **构建工具**: Maven
- **测试框架**: JUnit 5
- **日志框架**: SLF4J + Logback
- **JSON 处理**: Jackson

## 📁 项目结构
```
EasyCode/
├── src/
│   ├── main/java/com/demo/       # 主代码
│   │   ├── service/              # 服务层
│   │   │   └── LoginService.java # 登录服务
│   │   ├── model/                # 数据模型
│   │   ├── Calculator.java       # 计算器示例
│   │   └── User.java             # 用户模型
│   └── test/java/com/demo/       # 测试代码
│       └── testcase/             # 测试用例
│           ├── LoginServiceTest.java  # 登录测试
│           └── ...
├── logs/                        # 日志目录
├── pom.xml                      # Maven 配置
└── README.md                    # 项目文档
```

## 🚀 快速开始

### 环境要求
- JDK 17 或更高版本
- Maven 3.6+

### 构建项目
```bash
mvn clean install
```

### 运行测试
```bash
mvn test
```

## 📝 核心功能

### 1. 登录服务 (LoginService)
提供用户登录验证功能，支持以下场景：
- ✅ 登录成功（用户名=admin, 密码=123456）
- ❌ 用户名为空
- ❌ 密码为空
- ❌ 用户名或密码错误

### 2. 测试用例 (LoginServiceTest)
完整的单元测试覆盖 4 个测试场景：
- `testLoginSuccess()` - 登录成功测试
- `testUsernameIsEmpty()` - 用户名为空测试
- `testPasswordIsEmpty()` - 密码为空测试
- `testUsernameOrPasswordError()` - 用户名或密码错误测试

### 3. 配置管理
使用 `ConfigUtil` 从配置文件读取配置信息：
- 用户名配置
- 密码配置

### 4. 日志记录
使用 SLF4J + Logback 记录：
- 测试执行过程
- 测试结果
- 调试信息

## 📋 测试报告
所有测试用例均通过验证：
- ✅ 登录成功
- ✅ 用户名为空
- ✅ 密码为空
- ✅ 用户名或密码错误
- ✅ 使用 JUnit 5 编写测试
- ✅ 使用 Assertions 进行断言
- ✅ 包含完整日志输出

## 🔧 开发说明

### 添加新的测试用例
1. 在 `src/test/java/com/demo/testcase/` 创建测试类
2. 使用 `@Test` 注解标记测试方法
3. 使用 `Assertions` 进行断言
4. 添加日志记录测试过程

### 查看日志
日志文件位于 `logs/` 目录下，可通过 Logback 配置调整日志级别和输出格式。

## 📄 License
MIT License
