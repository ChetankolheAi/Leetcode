-- using subquery
-- SELECT name from SalesPerson WHERE sales_id NOT IN (
--     SELECT sales_id FROM Orders WHERE com_id = (
--         Select com_id FROM Company WHERE name = "RED"
--     )
-- );
-- using joins
SELECT name from SalesPerson WHERE sales_id NOT IN (
    SELECT o.sales_id
    FROM Orders o
    JOIN Company c ON o.com_id = c.com_id
    WHERE c.name = 'RED'
);