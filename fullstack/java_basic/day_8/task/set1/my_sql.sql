create database college_db;
use college_db;
create table students (
    student_id	INT,
    student_name	VARCHAR(100),
    age	INT,
    department	VARCHAR(50),
    marks	DOUBLE
);
insert int students values(101,"dinesh",21,"cse-ai",99);

select * from students where marks>70;
update students set marks=100 where student_id=101;
