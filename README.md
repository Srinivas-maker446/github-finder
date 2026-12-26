GitHub Finder – Backend 🚀

A Java Spring Boot backend application that integrates with the GitHub REST API to retrieve GitHub user profile information using a username.

✨ Features

- Search GitHub users by username.
- Retrieve GitHub profile information.
- Display public repository, follower and following counts.
- Fetch additional profile details.
- Integrate with the GitHub REST API.
- Handle API communication using Spring RestClient.


🛠️ Technologies Used

- Java
- Spring Boot
- Spring Web
- Spring RestClient
- GitHub REST API
- Maven
- Docker


⚙️ Backend Architecture

The backend follows a simple service-based structure:

1. GitController: Receives username search requests.
2. GitService: Communicates with the GitHub API using RestClient.
3. GitRes: Maps the GitHub API response into a Java object.


🔗 API Endpoint

Get GitHub User Details

GET /getPro/{username}

Example:

GET /getPro/torvalds

Replace "torvalds" with the GitHub username you want to search for.


💻 Run Locally

1. Clone the repository:

git clone https://github.com/Srinivas-maker446/github-finder.git

2. Open the project in IntelliJ IDEA.

3. Make sure Java and Maven are configured.

4. Configure any required GitHub API authentication settings.

5. Run the Spring Boot application.

6. Test the API using Postman or a browser-compatible API client.



🌐 Frontend

The backend is connected to a separate frontend application developed using HTML, CSS and JavaScript.

Live Demo:
https://github-finder-frontend.netlify.app


👨‍💻 Developer

Srinivas-maker446

Built to strengthen practical knowledge of Java backend development, Spring Boot, REST API integration and full-stack application connectivity.
