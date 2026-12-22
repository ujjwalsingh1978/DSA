# Write your MySQL query statement below
select e.name
from Employee as e
join Employee as em 
on e.id = em.managerId
group by em.managerId
having count(*) >=5;