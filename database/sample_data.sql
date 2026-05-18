USE devstack_hub;

-- =========================================
-- INSERT INTO COMPANIES
-- =========================================

INSERT INTO companies (company_name, country)
VALUES
('Microsoft', 'USA'),
('JetBrains', 'Czech Republic'),
('Docker Inc.', 'USA'),
('Postman Inc.', 'USA'),
('Figma', 'USA'),
('Oracle', 'USA');


-- =========================================
-- INSERT INTO CATEGORIES
-- =========================================

INSERT INTO categories (category_name)
VALUES
('IDE'),
('DevOps'),
('API Testing'),
('Design'),
('Database');

-- =========================================
-- INSERT INTO SOFTWARE TOOLS
-- =========================================

INSERT INTO software_tools
(tool_name, company_id, category_id,
 license_type, rating, release_year,
 supported_platforms)
VALUES
('VS Code', 1, 1,
 'Free', 4.8, 2015,
 'Windows, Linux, Mac'),
('IntelliJ IDEA', 2, 1,
 'Freemium', 4.8, 2001,
 'Windows, Linux, Mac'),
('Docker', 3, 2,
 'Freemium', 4.7, 2013,
 'Windows, Linux, Mac'),
('Postman', 4, 3,
 'Freemium', 4.6, 2012,
 'Windows, Linux, Mac'),
('Figma', 5, 4,
 'Freemium', 4.9, 2016,
 'Web, Windows, Mac'),
('MySQL Workbench', 6, 5,
 'Free', 4.5, 2005,
 'Windows, Linux, Mac');


 -- =========================================
-- INSERT INTO USERS
-- =========================================

INSERT INTO users (username, email)
VALUES
('alex', 'alex@gmail.com'),
('john', 'john@gmail.com');

-- =========================================
-- INSERT INTO FAVORITES
-- =========================================

INSERT INTO favorites
(user_id, tool_id, added_date)

VALUES

(1, 1, '2026-01-15'),
(1, 3, '2026-01-16'),
(2, 2, '2026-01-18'),
(2, 5, '2026-01-20');


-- Testing.....
SELECT * FROM software_tools;