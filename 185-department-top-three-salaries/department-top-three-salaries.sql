# Write your MySQL query statement below
select Department,Employee,Salary from(
    select d.name as Department,e.name as Employee ,e.salary as Salary,
    Dense_rank() over(partition by d.name order by e.salary desc) as ranks
    from Employee e
    inner join Department d
    on e.departmentId=d.id
) as t
where ranks<=3;