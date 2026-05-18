USE devstack_hub;

SELECT *
FROM software_tools;


-- INNER JOIN Query - Shows relationships between tables.
SELECT
    s.tool_name,
    c.company_name,
    cat.category_name,
    s.rating

FROM software_tools s

JOIN companies c
ON s.company_id = c.company_id

JOIN categories cat
ON s.category_id = cat.category_id;

-- Filter Tools By Category
SELECT
    tool_name,
    rating

FROM software_tools

WHERE category_id =
(
    SELECT category_id
    FROM categories
    WHERE category_name = 'IDE'
);

-- Top Rated Tools
SELECT
    tool_name,
    rating

FROM software_tools

ORDER BY rating DESC;

-- Subquery — Above Average Rating - Very important interview query.
SELECT
    tool_name,
    rating

FROM software_tools

WHERE rating >
(
    SELECT AVG(rating)
    FROM software_tools
);

-- GROUP BY Query(Freemium/??)
SELECT
    license_type,
    COUNT(*) AS total_tools

FROM software_tools

GROUP BY license_type;


-- User Favorites Query - Multi-table join.
SELECT
    u.username,
    s.tool_name,
    f.added_date

FROM favorites f

JOIN users u
ON f.user_id = u.user_id

JOIN software_tools s
ON f.tool_id = s.tool_id;

-- Window Function - This is advanced SQL.
SELECT
    tool_name,
    rating,

    RANK() OVER
    (
        ORDER BY rating DESC
    ) AS tool_rank

FROM software_tools;

-- Create View
CREATE VIEW top_tools AS

SELECT
    tool_name,
    rating

FROM software_tools

WHERE rating >= 4.7;

-- Use View
select *
from top_tools;

-- Create Index
CREATE INDEX idx_tool_name

ON software_tools(tool_name);

-- HAVING Clause - Good interview topic.
SELECT
    category_id,
    COUNT(*) AS total_tools

FROM software_tools

GROUP BY category_id

HAVING COUNT(*) >1;





select * from software_tools;
select * from favorites;

select tool_name, rating 
from software_tools
order by rating desc;


ALTER TABLE favorites
ADD CONSTRAINT unique_favorite
UNIQUE(user_id, tool_id);


select * from favorites;

truncate table favorites;

select * from software_tools;