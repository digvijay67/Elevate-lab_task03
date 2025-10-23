create database if not exists Elevate_labTask_03;
 use Elevate_labTask_03;
 
 create table Employee(
 emp_id int primary key ,
 emp_name text , 
 emp_department text ,
 emp_salary int ,
 emmhire_date date,
 emp_city text
 );
 
 select * from Employee;