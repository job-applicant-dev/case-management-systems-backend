# case-management-systems
This is a backend API for case management systems where user 
can store the case details. This REST API is written in Java, 
Hibernate JPA and Spring Boot.

## Tech Stack
- Java: JDK version 21
- Spring Boot: version 4.0.0
- Spring Data JPA
- Lombok
- Maven: version 3.9.11
- Database: MySQL version 8.0
- Swagger / Open API documentation: http://localhost:8080/swagger-ui/index.html
- Junit test: Junit 6 and Mockito
- Integration test: MockMvc

## Getting Started

### Prerequisites
To run case management systems, you will be required Java version 21 
& version supported IDE, build tool Maven and MySQL database. Make 
sure that Lombok is enabled or supported by you IDE. To run Junit 
and Integration test cases, you will be required Junit6, Mockito, 
MockMvc. 

### Clone the repo
git clone https://github.com/job-applicant-dev/case-management-systems-backend.git

## Build and run
- mvn clean install 
- mvn spring-boot:run
- This application will start: http://localhost:8080

## Running Test cases and produce coverage

### To run the all test cases
- mvn test

### To produce the test coverage
- mvn clean verify
- After that, go to the target/site/jacoco/index.html → open this in a browser for 
test coverage report

## Database Setup

Run the following SQL to create the `case_details` table:

```sql
CREATE TABLE `case_details` (
  `case_id` bigint NOT NULL AUTO_INCREMENT,
  `description` varchar(255) DEFAULT NULL,
  `due_date_time` datetime(6) NOT NULL,
  `status` varchar(255) NOT NULL,
  `title` varchar(255) NOT NULL,
  PRIMARY KEY (`case_id`)
) ENGINE=InnoDB;
