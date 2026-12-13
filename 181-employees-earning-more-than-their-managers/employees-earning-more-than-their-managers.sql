# Write your MySQL query statement below
select e.name as Employee
from Employee as e 
join Employee as em 
on em.id = e.managerId
where e.salary > em.salary;