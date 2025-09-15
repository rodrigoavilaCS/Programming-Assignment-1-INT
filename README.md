# Java Client-Server Joke Application

## Overview
This is a simple Java client-server application that demonstrates **socket programming**.  
The server listens for client connections and responds to text-based commands.  
Clients can request joke files ("Joke 1", "Joke 2", "Joke 3"), which the server sends over the socket.  

- **Server**: Waits for client requests and sends joke files.  
- **Client**: Connects to the server, sends commands, and saves jokes locally.  

## Features
- TCP socket communication
- Client can request multiple jokes
- Jokes are sent as files and saved on the client machine
- Graceful disconnect with `bye`
