# Write your MySQL query statement below
select player_id, first_login 
from(
    select player_id,min(event_date) as first_login
    from Activity 
    group by player_id
) as t