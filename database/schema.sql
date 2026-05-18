CREATE DATABASE IF NOT EXISTS devstack_hub;


USE devstack_hub;


CREATE TABLE test_table (
    id INT PRIMARY KEY
);


DROP TABLE test_table;
-- =========================================
-- DATABASE : DevStack Hub
-- Software Tools Directory & Tracker
-- =========================================


-- =========================================
-- DROP TABLES (optional for reset)
-- =========================================

DROP TABLE IF EXISTS favorites;
DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS software_tools;
DROP TABLE IF EXISTS categories;
DROP TABLE IF EXISTS companies;


-- =========================================
-- COMPANIES TABLE
-- =========================================

 CREATE TABLE companies (
 company_id INT PRIMARY KEY AUTO_INCREMENT,
 company_name VARCHAR(100) NOT NULL,
 country VARCHAR(50)
);


-- =========================================
-- CATEGORIES TABLE
-- =========================================

CREATE TABLE categories (
    category_id INT PRIMARY KEY AUTO_INCREMENT,
    category_name VARCHAR(50) NOT NULL
);


-- =========================================
-- SOFTWARE TOOLS TABLE
-- =========================================

CREATE TABLE software_tools (
    tool_id INT PRIMARY KEY AUTO_INCREMENT,
    tool_name VARCHAR(100) NOT NULL,
    company_id INT,
    category_id INT,
    license_type VARCHAR(30),
    rating DECIMAL(2,1),
    release_year INT,
    supported_platforms VARCHAR(100),
    FOREIGN KEY (company_id)
    REFERENCES companies(company_id),
    FOREIGN KEY (category_id)
    REFERENCES categories(category_id)
);


-- =========================================
-- USERS TABLE
-- =========================================

CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE
);


-- =========================================
-- FAVORITES TABLE
-- =========================================

CREATE TABLE favorites (
    favorite_id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    tool_id INT,
    added_date DATE,
    FOREIGN KEY (user_id)
    REFERENCES users(user_id),
    FOREIGN KEY (tool_id)
    REFERENCES software_tools(tool_id)
);

show tables;



ALTER TABLE software_tools ADD COLUMN image_url VARCHAR(255);
ALTER TABLE software_tools ADD COLUMN details_url VARCHAR(255);

UPDATE software_tools 
SET image_url = '../assets/logo/vscode.png', details_url = '../details/vscode-details.html' 
WHERE tool_name = 'VS Code';


select * from software_tools;

UPDATE software_tools 
SET image_url = '../assets/logo/MySQL.png', details_url = '../details/mysql-details.html' 
WHERE tool_name = 'MySQL Workbench';

UPDATE software_tools SET image_url = 'assets/logo/vscode.png', details_url = 'details/vscode-details.html' WHERE tool_name = 'VS Code';
UPDATE software_tools SET image_url = 'assets/logo/docker.png', details_url = 'details/docker-details.html' WHERE tool_name = 'Docker';
UPDATE software_tools SET image_url = 'assets/logo/figma.png', details_url = 'details/figma-details.html' WHERE tool_name = 'Figma';
UPDATE software_tools SET image_url = 'assets/logo/IntelliJ.png', details_url = 'details/intellij-details.html' WHERE tool_name = 'IntelliJ IDEA';
UPDATE software_tools SET image_url = 'assets/logo/MySQL.png', details_url = 'details/mysql-details.html' WHERE tool_name = 'MySQL';
UPDATE software_tools SET image_url = 'assets/logo/postman.png', details_url = 'details/postman-details.html' WHERE tool_name = 'Postman';


USE devstack_hub;

-- Add the missing category column to your tools table
ALTER TABLE software_tools 
ADD COLUMN category VARCHAR(100) DEFAULT 'IDE';

-- Optional: Update your rows so they aren't all set to 'IDE'
UPDATE software_tools SET category = 'IDE' WHERE tool_name IN ('VS Code', 'IntelliJ IDEA');
UPDATE software_tools SET category = 'DevOps' WHERE tool_name = 'Docker';
UPDATE software_tools SET category = 'API Testing' WHERE tool_name = 'Postman';
UPDATE software_tools SET category = 'Design' WHERE tool_name = 'Figma';
UPDATE software_tools SET category = 'Database' WHERE tool_name = 'MySQL Workbench';

ALTER TABLE software_tools 
ADD COLUMN company VARCHAR(100) DEFAULT 'Unknown',
ADD COLUMN description TEXT,
ADD COLUMN license VARCHAR(50) DEFAULT 'Free',
ADD COLUMN release_year INT DEFAULT 2026,
ADD COLUMN platforms VARCHAR(255) DEFAULT 'Windows, Mac, Linux';


ALTER TABLE software_tools 
DROP COLUMN release_year;