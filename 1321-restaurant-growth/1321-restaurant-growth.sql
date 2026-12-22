WITH daily_totals AS (
    SELECT visited_on, SUM(amount) AS day_sum
    FROM Customer GROUP BY visited_on
), rolling AS (
    SELECT visited_on,
        SUM(day_sum) OVER (ORDER BY visited_on ROWS 6 PRECEDING) AS amount,
        ROW_NUMBER() OVER (ORDER BY visited_on) AS day_num
    FROM daily_totals
)
SELECT visited_on, amount, ROUND(amount / 7, 2) AS average_amount
FROM rolling WHERE day_num >= 7 ORDER BY visited_on;