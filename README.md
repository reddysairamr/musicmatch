## MusicMatch

MusicMatch is a website that allows you to connect with people who share similar music taste as you. 

App prototype is under active development.

## Tech Stack

Spring Boot backend connected with an H2-database for now.  Frontend written using HTML/CSS and JavaScript. 

## How to run locally? 

1. Clone this repo.
2. To start the frontend, cd into frontend/ directory and run `python -m http.server 3000` (assumes you have Python installed).
3. To start the backend Spring Boot tomcat server, cd into backend/ directory and run `.mvnw clean spring-boot:run` (assumes you have maven installed on your local machine.)
4. Access the frontend using `127.0.0.1:3000/` (do NOT use localhost:3000).
5. Start using the currently developed version of MusicMatch!



