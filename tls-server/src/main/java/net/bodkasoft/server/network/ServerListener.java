package net.bodkasoft.server.network;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ServerListener {

    private static final Logger logger = LoggerFactory.getLogger(ServerListener.class);

    private final int port;
    private final ExecutorService pool = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());

    public ServerListener(int port) {
        this.port = port;
    }

    public void start() throws Exception {
        ServerSocket serverSocket = new ServerSocket(port);
        logger.info("Server started on port {}", port);

        while (true) {
            Socket socket = serverSocket.accept();
            logger.info("Client connected: {}", socket.getInetAddress());

            pool.submit(new ClientHandler(socket));
        }
    }
}
