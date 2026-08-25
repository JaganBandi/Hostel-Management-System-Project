# Hostel-Management-System-Project

# CampusStay - Student Hostel Management System CI/CD Project

CampusStay is a Student Hostel Management System developed using Java, JSP, Servlets, Maven, MySQL, and Apache Tomcat.

This project is implemented with an end-to-end DevOps CI/CD pipeline using Jenkins. The pipeline automates source code checkout, Maven build, SonarQube code quality analysis, Nexus artifact upload, MySQL database deployment, Docker image creation, application container deployment, container verification, and email notification.



## Tools and Technologies Used

| Category | Tool / Technology |
|---|---|
| Programming Language | Java 21 |
| Web Technologies | JSP, Servlets, HTML, CSS, JavaScript |
| Build Tool | Maven |
| Database | MySQL |
| Application Server | Apache Tomcat 10 |
| Version Control | Git |
| Source Code Repository | GitHub |
| CI/CD Tool | Jenkins |
| Code Quality Tool | SonarQube |
| Artifact Repository | Nexus Repository |
| Containerization Tool | Docker |
| Notification | Gmail Email Notification |
| Operating System | Linux |



## Project Objective

The objective of this project is to automate the complete build, test, code analysis, artifact storage, database deployment, containerization, and application deployment process of a Java web application.

This project demonstrates a real-time DevOps CI/CD workflow:

 text :

GitHub → Jenkins → Maven → SonarQube → Nexus → Docker → MySQL → Tomcat → Email Notification


## End-to-End CI/CD Flow :
----------------------

Developer pushes code to GitHub
        |
        v
Jenkins Pipeline starts
        |
        v
Git Checkout
        |
        v
Create Docker Network
        |
        v
Deploy MySQL Container
        |
        v
Import campusstay.sql Database
        |
        v
Maven Clean
        |
        v
Maven Compile
        |
        v
Maven Test
        |
        v
SonarQube Code Analysis
        |
        v
Maven Package
        |
        v
Upload WAR Artifact to Nexus
        |
        v
Create Dockerfile
        |
        v
Build Docker Image
        |
        v
Deploy CampusStay Application Container
        |
        v
Verify Running Containers
        |
        v
Send Email Notification


## Project Architecture :
------------------------

GitHub Repository
        |
        v
Jenkins Server
        |
        |-- Checkout source code from GitHub
        |-- Create Docker network
        |-- Deploy MySQL database container
        |-- Import database SQL script
        |-- Build Java application using Maven
        |-- Analyze code using SonarQube
        |-- Upload WAR artifact to Nexus
        |-- Create Dockerfile dynamically
        |-- Build Docker image
        |-- Deploy CampusStay application container
        |-- Verify running containers
        |-- Send email notification


## Docker Architecture :
-----------------------
Both MySQL and the CampusStay application are deployed as Docker containers through the Jenkins pipeline.

campusstay-network
|
|-- campusstay-mysql
|     |
|     |-- MySQL Database
|     |-- Database Name: campusstay
|     |-- Port: 3306
|
|-- campusstay-app
      |
      |-- Apache Tomcat 10
      |-- CampusStay WAR Application
      |-- Container Port: 8080
      |-- Host Port: 8082


--> The application container communicates with the MySQL container using the MySQL container name :

     campusstay-mysql

--> This works because both containers are connected to the same Docker network:

    campusstay-network

 
 ## Repository Structure :
 ------------------------
 
  Hostel-Management-System-Project
|
|-- campusstay-java-app
|   |
|   |-- pom.xml
|   |
|   |-- src
|       |
|       |-- main
|           |
|           |-- java
|           |   |
|           |   |-- com/campusstay
|           |       |
|           |       |-- db
|           |       |-- dao
|           |       |-- model
|           |       |-- servlet
|           |
|           |-- webapp
|
|-- database
|   |
|   |-- campusstay.sql
|
|-- static-version
|
|-- Projects-Screen-Shots
|
|-- README.md



## Database Configuration :
-------------------------
The project uses MySQL as the backend database, The database SQL file is stored inside the repository:

-- database/campusstay.sql

During Jenkins pipeline execution:

MySQL Docker container is created.
Database name campusstay is created.
Database user campususer is created.
The SQL file database/campusstay.sql is imported automatically.


## Database Details :
-------------------


 Property                    Value             
 --------------------  ----------------------- 
 Database Name          campusstay             
 Database User          campususer             
 Database Port          3306                   
 MySQL Container Name   campusstay-mysql       
 SQL File               database/campusstay.sql


## JDBC Connection :

The application connects to MySQL using JDBC.

Since MySQL is deployed as a Docker container, the application uses the MySQL container name instead of a fixed server IP address.

jdbc:mysql://campusstay-mysql:3306/campusstay


##Port Mapping

 Service                 Host Port    Container / Application Port 
 ----------------------  --------    --------------------------- 
 Jenkins                      8080                          8080 
 CampusStay Application       8082                          8080 
 MySQL Database               3306                          3306 
 SonarQube                    9000                          9000 
 Nexus Repository             8081                          8081 


Final URL's

Jenkins:
http://192.168.83.133:8080

CampusStay Application:
http://192.168.83.133:8082/CampusStay

SonarQube:
http://192.168.83.134:9000

Nexus:
http://192.168.83.134:8081


## Nexus Artifactory Repository :

Artifact path is :

com/campusstay/CampusStay/1.0/CampusStay-1.0.war

## Error Faced And Resloved :

1. Jenkins and Tomcat Port Conflict
    
    Problem : 

Jenkins was already running on host port 8080. Tomcat inside the CampusStay Docker container also runs on port 8080.

-p 8080:8080

Solution :

Mapped Tomcat container port 8080 to host port 8082.

-p 8082:8080

Result :

 Jenkins:
http://192.168.83.133:8080

CampusStay Application:
http://192.168.83.133:8082/CampusStay

2. Application Could Not Connect to MySQL

Problem :

Initially, the application used a fixed MySQL server IP address.

jdbc:mysql://192.168.106.131:3306/campusstay

This was not suitable when MySQL was deployed as a Docker container through Jenkins.

Solution

Updated the JDBC URL to use the MySQL container name.

jdbc:mysql://campusstay-mysql:3306/campusstay

Result :

The application container was able to connect to the MySQL container successfully.

3. SonarQube Maven Plugin Error

Problem :

The pipeline failed with:

No plugin found for prefix 'sonar'

This happened because Maven could not identify the shortcut command:

 Command : mvn sonar:sonar

Solution :

Used the full Sonar Maven plugin name with version.

mvn org.sonarsource.scanner.maven:sonar-maven-plugin:5.7.0.6970:sonar \
-Dsonar.projectKey=CampusStay \
-Dsonar.projectName=CampusStay \
-Dsonar.java.binaries=target/classes

Result :

SonarQube analysis completed successfully.

4. SonarQube Connection Timeout

Problem :

Jenkins failed to connect to SonarQube.

--> Failed to query server version
--> request timed out

Troubleshooting :

Checked network connectivity:
  
  Command : ping -c 4 192.168.83.134

Checked SonarQube port:

Command : curl -I http://192.168.83.134:9000

Checked running container:

 Command :docker ps

Checked port listening:

Command :ss -tulnp | grep 9000


Solution :

Opened port 9000 in firewall.

firewall-cmd --permanent --add-port=9000/tcp
firewall-cmd --reload
 
 Result :

Jenkins connected to SonarQube successfully.


5. Nexus Unauthorized Error

Problem :

Maven deploy failed with:

 --> 401 Unauthorized

This happened because repository IDs in pom.xml and Maven settings.xml were not matching.

Example mismatch:

<!-- pom.xml -->
<id>nexus-releases</id>
<!-- settings.xml -->
<id>campusstay-releases</id>

Maven uses the repository ID to find the correct credentials.

Solution :

Made the repository IDs match in both files.

In pom.xml:

<repository>
    <id>campusstay-releases</id>
    <url>http://192.168.134:8081/repository/campusstay-releases/</url>
</repository>

In settings.xml:

<server>
    <id>campusstay-releases</id>
    <username>admin</username>
    <password>your-nexus-password</password>
</server>


Result :

WAR artifact uploaded successfully to Nexus.


## Key Features of CampusStay Application :
-----------------------------------------
--> Student registration
--> Student login
--> Student profile management
--> Room booking
--> Fee details
--> Complaint registration
--> Leave request management
--> Notices
--> Mess menu
--> Emergency contacts
--> Admin dashboard
--> Admin student management
--> Admin room management
--> Admin complaint management
--> Admin fee management

## Key DevOps Implementation :
-----------------------------

- Source code managed using GitHub
- Jenkins used for CI/CD automation
- Maven used for Java application build
- SonarQube used for code quality analysis
- Nexus used for artifact storage
- Docker used for MySQL and application deployment
- Docker network used for container communication
- MySQL database imported automatically through Jenkins pipeline
- Email notification configured for pipeline success and failure
- Port conflict resolved using Docker port mapping

## Learning Outcomes

Through this project, I learned:

-- How to build a Java web application using Maven
-- How to configure a Jenkins CI/CD pipeline
-- How to integrate Jenkins with GitHub
-- How to integrate SonarQube with Jenkins
-- How to upload Maven artifacts to Nexus
-- How to deploy MySQL using Docker
-- How to import SQL database through Jenkins pipeline
-- How to build and deploy Tomcat application using Docker
-- How Docker container networking works
-- How to resolve port conflicts
-- How to configure Jenkins email notifications
-- How to troubleshoot real-time CI/CD errors


## Future Improvements

-- Use Jenkins credentials for database passwords
-- Add Docker Compose support
-- Push Docker images to Docker Hub
-- Add automated unit test coverage
-- Improve SonarQube quality ratings
-- Deploy the project on AWS EC2
-- Add monitoring using Prometheus and Grafana
-- Add backup automation for MySQL database

## Project Status :

GitHub → Jenkins → Maven → SonarQube → Nexus → Docker → MySQL → Tomcat → Email Notification


Bandi Jagan Kalyan
