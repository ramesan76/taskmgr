# Standalone JAX-RS REST API with Jersey and SQLite for Task Management

This project demonstrates how to setup and run the standalone RESTful API using JAX-RS (Java API for RESTful Web Services), Jersey (the reference implementation of JAX-RS), and SQLite for data persistence, running with an embedded Jersey server.

## Features

*   **JAX-RS & Jersey:** Develop RESTful endpoints with standard JAX-RS annotations and Jersey's powerful implementation.
*   **Standalone Server:** Run the application as a self-contained Java process using Jersey's built-in HTTP server (Grizzly).
*   **SQLite Database:** Utilize a lightweight, file-based SQLite database for data storage.
*   **Maven Project:** Easy dependency management and build process using Maven.

## Prerequisites

*   Java Development Kit (JDK) 8 or higher (Preferred 21+)
*   Maven 3.x

## Project Setup

1.  **Clone the Repository:**
        git clone https://github.com/ramesan76/taskmgr.git

2.  **Setup the application in IDE Eclipse/STS**
	Open the IDE and import the project from the directory where the repository is cloned
	
3. **Resolve Dependencies**
	The pom.xml contains the dependency packages required for build, test and run the application. If IDE shows any error with respect to the dependency based on the java or maven version you are using, fix them by updating correct supported version of the plugins. If no dependency error, the IDE builds the application. Check the 'Problems' window to make sure there is no other compilation error.
	
## Run Application

1. **Run application from IDE**
	Right click on the project folder and click **Run As -> Java Application**. Server will be started in port 8080 by default. If you want to change the port configure the java system property with -Dserver.port=<<port_numer>>. The SQLite database will be created in the name taskmgr.db on the root folder of the project. If you want to point to different db file, set the java property as -Ddb.file=<filename>
	
2. **Run application from Jar**
	Create the jar file by right clicking the project and **Run As -> Maven Build...**. Specify the value "package" against the field "Goals" and click 'Run' button. The jar file **taskmgr-0.0.1-SNAPSHOT.jar** will be created in the target folder. Open the command prompt(Windows) or terminal window(linux). Navigate the the target folder and run ```java -jar taskmgr-0.0.1-SNAPSHOT.jar```
	
To change the port and database file, you can give ```java -Dserver.port=8090 -Ddb.file=newdb.db -jar taskmgr-0.0.1-SNAPSHOT.jar```
	
Once the server is started successfully, you will see the message ```Started server at: http://localhost:8080/api/Press Ctrl+C to stop the server...```
	
##Test application

**Test the application APIs with postman or curl**
* To get list of tasks  - GET http://localhost:8080/api/tasks/
* To create new task - 	POST http://localhost:8080/api/tasks with JSON data in body {
    "title": "Task-1",
    "description": "Task-1-DESC"
}
* To get particular task with id - GET http://localhost:8080/api/tasks/1/
* To update a particular task with id and data in body as JSON - PUT http://localhost:8080/api/tasks/1/ {
    "title": "Task-1",
    "description": "Task-1-DESC", "status": "completed" }
* To delete a task - DELETE http://localhost:8080/api/tasks/1/

**Run Unit Test**
	
At present only one unit test is created for the 'create task' API end point. Further and more cases can be added similarly for other API end points. Also negative cases can be included for all the API tests. To run the unit test, right click on the project and select **Run As -> Maven Test**
	
If all tests are passed, 'Build Success' message will be displayed

**END**
