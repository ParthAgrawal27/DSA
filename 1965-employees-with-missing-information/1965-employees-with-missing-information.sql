Select employee_id from employees where employee_id not in (Select employee_id from salaries) 
union 
Select employee_id from salaries where employee_id Not in (Select employee_id from employees)
Order by employee_id;