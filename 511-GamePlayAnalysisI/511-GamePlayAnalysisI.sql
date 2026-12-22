-- Last updated: 12/22/2026, 2:34:36 PM
# Write your MySQL query statement below
select player_id,min(event_date) as first_login
from Activity
group by player_id;