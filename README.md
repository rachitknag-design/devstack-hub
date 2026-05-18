# DevStack Hub 🚀

DevStack Hub is a full-stack, cloud-edge web application designed to catalog, filter, and track software development tools. The application features a dynamic frontend interface hosted globally on Vercel, securely connected to a local Java backend container and MySQL relational database via an encrypted public network tunnel.

## 🌐 Live Demo
* **Frontend UI (Hosted on Vercel):** [https://devstackhub.vercel.app](https://devstackhub.vercel.app)
* **Backend Stack:** Hybrid Local Hosting (Java HTTP Server + MySQL DB via secure Ngrok tunnel)

---

## 🛠️ Tech Stack & Architecture

### Frontend (Client-Side)
* **Languages:** HTML5, CSS3 (Modern dark-theme layout), Vanilla JavaScript (ES6+)
* **Features:** Dynamic DOM population, asynchronous cross-origin API routing, URL state parameter tracking.
* **Hosting:** Vercel Edge Network.

### Backend (Server-Side)
* **Language:** Java Core SE
* **Server Framework:** `com.sun.net.httpserver.HttpServer`
* **Database Driver:** MySQL Connector/J (`mysql-connector-j-9.7.0.jar`)
* **Tunneling Framework:** Ngrok Secure HTTP Tunneling

### Database Layer
* **Engine:** MySQL Relational Database
* **Schema Management:** Schema relational mappings tracking tool parameters (ID, Name, Company, Category, Description, License, Release Year, Platforms, Favorite Status).

---

## 🚀 Key Features

* **Dynamic Catalog Routing:** Clicking a software tool card captures its unique state ID via a URL query parameter (`details.html?id=X`) and compiles full entity specifications dynamically without reloading pages.
* **Persistent Favorites Pipeline:** Users can save or unsave specific tools directly from any device. The toggle request executes database writes synchronously across the internet.
* **Global Custom Insertion:** Includes a fully validated management form (`add-tool.html`) allowing users to insert new developer tools directly into the live SQL cluster remotely.
* **CORS Safety Integration:** Backend router uses engineered Cross-Origin Resource Sharing (CORS) headers to support pre-flight `OPTIONS` verifications across varying network zones.

---

## 💻 Local Workspace Installation & Execution

Follow these steps to synchronize the repository and spin up the full-stack pipeline on your local environment:

### Prerequisite Checklist
* Ensure [Node.js](https://nodejs.org/) (v18+) is installed on your machine.
* Ensure a running [MySQL Server](https://dv.mysql.com/) database instance.
* Ensure the [Ngrok CLI](https://ngrok.com/) binary toolkit is accessible.

### 1. Database Implementation
Execute the schema setup scripts within your MySQL Workbench or command line console:
```sql
CREATE DATABASE devstack_hub;
USE devstack_hub;

CREATE TABLE software_tools (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    company VARCHAR(255),
    category VARCHAR(100),
    description TEXT,
    license VARCHAR(50),
    release_year INT,
    platforms VARCHAR(255),
    is_favorite BOOLEAN DEFAULT FALSE
);
```



2. Compile and Start the Java Backend Engine
Navigate to your project root folder and execute the compilation routine, pointing the class paths to your local database connector driver jar:


# Compile all Java source tracks
```javac -cp "backend/lib/mysql-connector-j-9.7.0.jar" backend/src/*.java```

# Boot the HTTP Server container
```java -cp "backend/src;backend/lib/mysql-connector-j-9.7.0.jar" ToolServer```


3. Expose the Data Layer Tunnel
Open an independent terminal panel and route a secure network bridge over port 8080:

Bash
```ngrok http 8080```

4. Code Synchronization & Client Update
i. Open your code files (js/script.js, js/add-tool.js, and the script tag in details.html).

ii. Update the `BACKEND_URL` global constant variable with your new active Ngrok link:
`JS
const BACKEND_URL = "[https://your-active-subdomain.ngrok-free.dev](https://your-active-subdomain.ngrok-free.dev)";
`
iii. Push your client files instantly to production by invoking the Vercel compiler:
`vercel --prod`

## API Endpoint Architecture Reference
The Java backend engine exposes the following clean web endpoints to parse incoming JSON payloads:

### HTTP Method->Endpoint Path->URL Parameter->Description
1. GET ->/getTools->None->Fetches the array list of all catalog tools inside the database.
2. GET->/getSingleTool->?id=X->Executes an isolated key search and matches structural technical specs.
3. GET->/getFavorites->None->Pulls entries where is_favorite = true.
4. POST->/toggleFavorite->None->Receives target ID objects and toggles boolean column states.
5. POST->/addTool->None->Parses raw form data strings and appends new records into SQL layout.


## Developed with ❤️ by Rachit Nag.
