# High-Performance Java Web Server

A lightweight, custom implementation of an HTTP/1.1 web server built from scratch in Java. This project demonstrates core backend engineering concepts, specifically focusing on low-level network programming and concurrency optimization.

The project evolves through three distinct architectural patterns to demonstrate performance scaling:
1. **Single-Threaded** (Blocking I/O)
2. **Multi-Threaded** (Thread-per-request)
3. **Thread Pool Optimized** (Bounded concurrency with `ExecutorService`)

## 🚀 Key Features

* **Custom HTTP Protocol Handling**: Built directly on top of `java.net.ServerSocket` and `java.net.Socket`, bypassing high-level frameworks to demonstrate understanding of the TCP/IP stack.
* **Concurrency Management**:
    * **Single-Threaded**: Handles requests sequentially; useful for understanding blocking I/O limitations.
    * **Multi-Threaded**: Spawns a new thread for every incoming client connection, allowing parallel processing.
    * **Thread Pool Implementation**: Utilizes `java.util.concurrent.ExecutorService` and `FixedThreadPool` to efficiently manage system resources and prevent thread exhaustion under high load.
* **Client-Server Architecture**: Includes a custom Client implementation to simulate request traffic and test server responsiveness.
* **Robust I/O**: Uses `BufferedReader` and `PrintWriter` for efficient stream handling.

## 🛠️ Technical Implementation

### 1. Single-Threaded Core (`singleThreaded/Server.java`)
The initial implementation accepts connections in a blocking `while(true)` loop. It processes one request at a time, forcing subsequent clients to wait until the current operation completes.

### 2. Multi-Threaded Model (`MultiThreaded/Server.java`)
This version decouples connection acceptance from request processing. Upon `serverSocket.accept()`, a new `Thread` is instantiated to handle the client's lifecycle, allowing the main server thread to immediately listen for new connections.

### 3. Thread Pool Optimization (`ThreadPool/Server.java`)
To solve the overhead of unbounded thread creation, this implementation uses the **Executor Framework**.
* **Pool Size**: Configurable (e.g., `poolSize = 10`).
* **Mechanism**: Uses `Executors.newFixedThreadPool(poolSize)` to recycle threads. Tasks are submitted via `server.threadPool.execute()`, ensuring the server remains stable even during traffic spikes.

## 💻 Tech Stack

* **Language**: Java SE
* **Networking**: `java.net` (Sockets, ServerSockets)
* **Concurrency**: `java.util.concurrent` (ExecutorService, ThreadPools)
* **I/O**: `java.io` (Streams, Readers/Writers)

## 📂 Project Structure

```text
WEBSERVER/
├── singleThreaded/    # Blocking I/O implementation
├── MultiThreaded/     # Thread-per-request implementation
├── ThreadPool/        # ExecutorService optimization
└── Client.java        # Test client for sending requests