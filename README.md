# **language school**

This project is a Spring Boot REST API for managing a language school system.  
It supports CRUD operations for students and course enrollments.  
The application  uses PostgreSQL as a database.

Technologies used: java 17, spring Data JDBC, postgreSQL, postman


**GET:** /students - get all students
**GET:**/students/id - get student id
**POST:** /students - create student
**PUT:** /students/id - update student
**DELETE:** /students/id - delete student

## **Database**
students: id(PK), name, email, level
courses: id(PK), name, price
enrollments: id(PK), student_id(FK), course_id(FK), enrolled_at

During this project, i learned how to create a REST API using Spring Boot.
I spent more time understanding the correctness of the queries, 
and a lot of time figuring out the errors in postman.

![CREATE](docs/screenshots/CREATE.png)

![READ](docs/screenshots/READ.png)

![UPDATE](docs/screenshots/UPDATE.png)

![DELETE](docs/screenshots/DELETE.png)