# Write your MySQL query statement below
-- SELECT player_id FROM Activity WHERE (player_id , device_id ) NOT IN (SELECT player_id , device_id FROM Activity  WHERE event_date NOT IN ( SELECT MIN(event_date) FROM Activity GROUP BY player_id) group by player_id);

WITH withOne AS(
    SELECT COUNT( DISTINCT player_id ) AS CountRepeat
    FROM Activity
    WHERE (player_id, event_date) IN (
        SELECT player_id, MIN(event_date) + INTERVAL 1 DAY
        FROM Activity
        GROUP BY player_id
    )
), 
secondWith AS (
    SELECT  COUNT( DISTINCT player_id) as TotalCount FROM Activity
) 
SELECT ROUND(w1.CountRepeat / w2.TotalCount, 2) AS fraction FROM withOne w1 CROSS JOIN secondWith w2; 
