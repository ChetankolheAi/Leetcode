# Write your MySQL query statement below
SELECT product_id , new_price AS price FROM Products WHERE (product_id , change_date) 
IN 
(
    SELECT product_id,MAX(change_date) FROM Products WHERE change_date <="2019-08-16" GROUP BY product_id
)
UNION
SELECT product_id , (CASE WHEN new_price > 10 THEN 10 ELSE 10 END) AS price FROM Products WHERE product_id NOT IN 
(
    SELECT product_id FROM Products WHERE change_date<="2019-08-16"
)