# .gitignore 文件说明

## 推荐使用的模板

本项目已经配置了适合 **Spring Boot + Vue.js** 项目的 `.gitignore` 模板。

## 模板分类说明

### 1. Java / Maven / Spring Boot
- `target/` - Maven 编译输出目录
- `*.class` - 编译后的 Java 类文件
- `*.jar`, `*.war` - 打包文件
- `*.log` - 日志文件

### 2. Node.js / Vue.js / Vite
- `node_modules/` - npm 依赖包
- `dist/` - 构建输出目录
- `.vite/` - Vite 缓存目录
- `*.log` - npm 日志文件

### 3. IDE 配置
- **IntelliJ IDEA**: `.idea/`, `*.iml`, `*.ipr`
- **Eclipse**: `.classpath`, `.project`, `.settings/`
- **VS Code**: `.vscode/`（但保留部分配置文件）

### 4. 操作系统文件
- **macOS**: `.DS_Store`
- **Windows**: `Thumbs.db`, `Desktop.ini`
- **Linux**: `*~`, `.directory`

### 5. 环境配置文件
- `.env*` - 环境变量文件（包含敏感信息）
- `application-*.yml` - 本地配置文件（如果包含敏感信息）

## 重要提示

### ⚠️ 敏感信息不要提交

以下文件通常包含敏感信息，**不应该**提交到 Git：

1. **数据库密码** - `application.yml` 中的数据库连接信息
2. **JWT密钥** - `application.yml` 中的 `jwt.secret`
3. **邮件服务器密码** - `application.yml` 中的邮件配置
4. **API密钥** - 任何第三方服务的密钥

### ✅ 建议做法

1. **创建配置模板文件**：
   ```yaml
   # application.yml.template
   spring:
     datasource:
       username: ${DB_USERNAME:root}
       password: ${DB_PASSWORD:your_password}
   ```

2. **使用环境变量**：
   ```yaml
   # application.yml
   spring:
     datasource:
       username: ${DB_USERNAME}
       password: ${DB_PASSWORD}
   ```

3. **本地配置文件**：
   - 创建 `application-local.yml`（已添加到 .gitignore）
   - 在本地配置文件中填写敏感信息
   - 主配置文件使用占位符或默认值

## 其他常用模板

如果你需要其他语言的模板，可以参考：

### GitHub 官方模板
访问：https://github.com/github/gitignore

常用模板：
- `Java.gitignore` - Java 项目
- `Maven.gitignore` - Maven 项目
- `Node.gitignore` - Node.js 项目
- `VisualStudioCode.gitignore` - VS Code
- `IntelliJ.gitignore` - IntelliJ IDEA
- `Eclipse.gitignore` - Eclipse

### 组合使用

对于多语言项目，可以组合多个模板：

```bash
# 下载多个模板并合并
curl -o .gitignore https://raw.githubusercontent.com/github/gitignore/main/Java.gitignore
curl -o .gitignore https://raw.githubusercontent.com/github/gitignore/main/Node.gitignore >> .gitignore
curl -o .gitignore https://raw.githubusercontent.com/github/gitignore/main/IntelliJ.gitignore >> .gitignore
```

## 验证 .gitignore

### 检查哪些文件会被忽略

```bash
# 查看会被忽略的文件
git status --ignored

# 检查特定文件是否被忽略
git check-ignore -v <文件路径>
```

### 如果文件已经被跟踪

如果文件已经被 Git 跟踪，需要先移除：

```bash
# 从 Git 中移除但保留本地文件
git rm --cached <文件路径>

# 从 Git 中移除并删除本地文件
git rm <文件路径>
```

## 项目特定配置

根据项目需要，你可能还需要添加：

```gitignore
# 上传的文件
uploads/
files/

# 备份文件
*.bak
*.backup

# 临时文件
tmp/
temp/
*.tmp
```

## 总结

当前项目的 `.gitignore` 已经包含了：
- ✅ Java/Maven 相关
- ✅ Node.js/Vue.js 相关
- ✅ 主流 IDE 配置
- ✅ 操作系统文件
- ✅ 环境配置文件
- ✅ 构建产物和日志

**建议**：直接使用当前配置的 `.gitignore`，它已经覆盖了本项目所需的所有场景。

