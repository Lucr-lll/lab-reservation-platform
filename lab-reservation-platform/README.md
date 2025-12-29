# 基于资源最优调配的实验室智能预约平台

## 项目简介

本项目是一个基于 Spring Boot + Vue.js 的实验室智能预约管理系统，旨在通过精确的资源状态管理和冲突检测算法，实现实验室、设备与时间的最优调配，最大化资源利用率。

## 技术栈

### 后端
- Spring Boot 2.7.14
- MyBatis Plus 3.5.3.1
- MySQL 8.0
- JWT 认证
- Spring Mail

### 前端
- Vue.js 3
- Element Plus
- Vue Router
- Pinia
- Axios
- ECharts

## 项目结构

```
lab-reservation-platform/
├── backend/                 # 后端项目
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/hbut/labreservation/
│   │   │   │       ├── controller/    # 控制器层
│   │   │   │       ├── service/       # 服务层
│   │   │   │       ├── mapper/        # 数据访问层
│   │   │   │       ├── entity/        # 实体类
│   │   │   │       ├── dto/           # 数据传输对象
│   │   │   │       ├── common/        # 通用类
│   │   │   │       ├── config/        # 配置类
│   │   │   │       └── util/          # 工具类
│   │   │   └── resources/
│   │   │       ├── mapper/            # MyBatis XML映射文件
│   │   │       ├── db/                # 数据库脚本
│   │   │       └── application.yml    # 配置文件
│   │   └── test/                      # 测试代码
│   └── pom.xml                        # Maven配置
├── frontend/              # 前端项目
│   ├── src/
│   │   ├── views/         # 视图组件
│   │   ├── components/    # 公共组件
│   │   ├── router/        # 路由配置
│   │   ├── stores/        # 状态管理
│   │   ├── utils/         # 工具函数
│   │   └── App.vue        # 根组件
│   ├── package.json       # NPM配置
│   └── vite.config.js     # Vite配置
└── docs/                  # 项目文档
```

## 功能特性

1. **用户管理**
   - 用户注册/登录
   - 三种角色：管理员、教师、学生
   - JWT Token 认证

2. **实验室管理**
   - 实验室信息管理
   - 实验室查询与筛选
   - 实验室开放时间设置

3. **设备管理**
   - 设备信息管理
   - 设备与实验室关联
   - 设备状态管理

4. **预约管理**（核心功能）
   - 实验室预约
   - 设备预约
   - 实时冲突检测
   - 预约审核
   - 预约取消

5. **冲突检测算法**
   - 时间冲突检测
   - 课程表冲突检测
   - 设备冲突检测

6. **通知功能**
   - 站内信通知
   - 预约状态变更通知

7. **统计分析**
   - 预约统计
   - 资源利用率统计
   - 数据可视化

## 快速开始

### 环境要求

- JDK 1.8+
- Maven 3.6+
- Node.js 16+
- MySQL 8.0+

### 数据库配置

1. 创建数据库：
```sql
CREATE DATABASE lab_reservation DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. 执行数据库脚本：
```bash
# 在 MySQL 中执行
source backend/src/main/resources/db/schema.sql
source backend/src/main/resources/db/data.sql
```

### 后端启动

1. 修改配置文件 `backend/src/main/resources/application.yml`：
   - 修改数据库连接信息
   - 修改邮件服务器配置（可选）

2. 启动后端服务：
```bash
cd backend
mvn clean install
mvn spring-boot:run
```

后端服务将运行在 `http://localhost:8080`

### 前端启动

1. 安装依赖：
```bash
cd frontend
npm install
```

2. 启动开发服务器：
```bash
npm run dev
```

前端服务将运行在 `http://localhost:3000`

### 测试账号

- 管理员：admin / admin123
- 教师：teacher1 / 123456
- 学生：student1 / 123456

## API 文档

### 认证相关

- `POST /api/auth/login` - 用户登录
- `POST /api/auth/register` - 用户注册

### 实验室相关

- `GET /api/laboratory/list` - 获取实验室列表（分页）
- `GET /api/laboratory/{id}` - 获取实验室详情

### 设备相关

- `GET /api/equipment/list` - 获取设备列表

### 预约相关

- `POST /api/reservation/create` - 创建预约
- `POST /api/reservation/check-conflict` - 检查冲突
- `GET /api/reservation/my` - 获取我的预约列表
- `POST /api/reservation/cancel/{id}` - 取消预约
- `POST /api/reservation/approve/{id}` - 审核预约（管理员）

## 核心算法

### 冲突检测算法

系统实现了多维度冲突检测：

1. **时间冲突检测**：检查同一实验室在同一时间段是否已有预约
2. **课程表冲突检测**：检查预约时间是否与课程表冲突
3. **设备冲突检测**：检查所选设备在同一时间段是否已被预约

算法通过 SQL 查询和时间段重叠判断实现，确保资源分配的准确性。

## 开发规范

1. **代码规范**
   - 遵循 Java 和 JavaScript 编码规范
   - 使用统一的代码格式化工具

2. **Git 规范**
   - 主分支：main
   - 开发分支：develop
   - 功能分支：feature/xxx
   - 提交信息格式：type(scope): description

3. **接口规范**
   - RESTful API 设计
   - 统一的响应格式
   - 完善的错误处理

## 部署说明

### 后端部署

1. 打包项目：
```bash
cd backend
mvn clean package -DskipTests
```

2. 运行 JAR 包：
```bash
java -jar target/lab-reservation-platform-1.0.0.jar
```

### 前端部署

1. 构建生产版本：
```bash
cd frontend
npm run build
```

2. 将 `dist` 目录部署到 Nginx 或其他 Web 服务器

## 项目文档

详细的项目文档位于 `docs/` 目录，包括：

- 需求规格说明书
- 设计规格说明书
- 系统实现及部署报告
- 系统测试报告
- 项目总结报告

## 许可证

本项目仅用于学习和教学目的。

## 联系方式

如有问题，请联系项目组。

