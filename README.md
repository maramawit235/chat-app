# Java Chat Application

A simple **Java socket-based chat application** that demonstrates client–server communication using TCP and multithreading. The project allows a client to connect to a server and exchange messages in real time via the command line.

This project was built to practice **Java networking concepts**, **sockets**, and **multithreading**, and it runs entirely on a local machine.

---

## 🚀 Features

* Client–Server architecture using TCP sockets
* Real-time message exchange
* Multithreaded server (each client handled in a separate thread)
* Console-based interface (simple and lightweight)
* Runs on `localhost` using a fixed port

---

## 🛠 Technologies Used

* Java (OpenJDK / Temurin)
* Java Sockets (`java.net`)
* Multithreading (`Thread`)
* I/O Streams (`BufferedReader`, `PrintWriter`)

---

## 📂 Project Structure

```
java-chat-Application-main/
├── ChatServer.java
├── ChatClient.java
├── README.md

>

---

## ▶️ How to Run the Project

### 1️⃣ Prerequisites

* Java JDK 17 or higher
* Command Prompt / Terminal

Verify installation:

```bash
java -version
javac -version
```

---

### 2️⃣ Compile the Source Files

Navigate to the project directory:

```bash
cd java-chat-Application-main
```

Compile:

```bash
javac ChatServer.java
javac ChatClient.java
```

---

### 3️⃣ Run the Server

Open a terminal and run:

```bash
java ChatServer
```

Expected output:

```
Chat Server is running on port 8000
```

---

### 4️⃣ Run the Client

Open **another terminal window** and run:

```bash
java ChatClient
```

Expected output:

```
Connected to server at localhost:8000
```

You can now type messages and see them echoed back by the server.

---

## 💡 How It Works (Brief Explanation)

* The **server** opens a `ServerSocket` on port `8000` and waits for incoming connections.
* Each connected client is handled in a **separate thread** to allow concurrent communication.
* The **client** connects to the server using a `Socket` and sends messages via standard input.
* Messages are sent using `PrintWriter` and received using `BufferedReader`.

---

## 📌 Learning Outcomes

* Understanding TCP client–server communication
* Working with Java sockets
* Handling multiple clients using threads
* Managing input/output streams

---

## 🔮 Possible Improvements

* Support for multiple clients chatting together
* Add usernames for clients
* Add a GUI using JavaFX or Swing
* Improve error handling and connection cleanup

---

## 👤 Author

* **Maramawit Esualegn**
* GitHub: [https://github.com/maramawit235]

---

## 📄 License

This project is for educational purposes.
