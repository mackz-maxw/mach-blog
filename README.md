### 构建并运行项目全流程（win端）
1. 安装git, nodejs(推荐LTS, node包括npm, chocolatey等工具)，安装JDK8并设置java环境变量
2. 通过chocolatey安装maven和mysql,推荐通过powershell安装
```
choco install maven
choco install mysql
```
3. git 下载项目
```
git clone <仓库地址>
cd creative-project-vueblog-main
```
4. 数据库建表
```
mysql -u <用户名> -p <密码> 

CREATE DATABASE IF NOT EXISTS vueblog CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE vueblog;

CREATE TABLE m_user (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(100) NOT NULL,
  avatar VARCHAR(255),
  email VARCHAR(100) NOT NULL,
  password VARCHAR(255),
  status INT,
  created DATETIME,
  last_login DATETIME
);

CREATE TABLE m_blog (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  user_id BIGINT,
  title VARCHAR(255) NOT NULL,
  description VARCHAR(500) NOT NULL,
  content TEXT NOT NULL,
  created DATETIME,
  status INT
);

```
5. 构建并运行后端
```
cd vueblog-backend
mvn clean package       # 构建（会下载依赖）
mvn spring-boot:run     # 直接运行（需要本机有 Maven & JDK）
```
6. 构建并运行前端
```
cd vueblog-frontend
npm install
npm run serve
```
