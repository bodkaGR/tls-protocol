package net.bodkasoft.client.network;

import net.bodkasoft.client.handshake.ClientHandshakeService;
import net.bodkasoft.client.service.MessageQueue;
import net.bodkasoft.client.service.MessageService;
import net.bodkasoft.common.model.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class ConnectionManager {

    private static final Logger logger = LoggerFactory.getLogger(ConnectionManager.class);

    private final String host;
    private final int port;

    public ConnectionManager(String host, int port) {
        this.host = host;
        this.port = port;
    }

    public void start() throws Exception {
        logger.info("Connected to {}:{}", host, port);

        try(Socket socket = new Socket(host, port)) {
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            out.flush();
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

            ClientHandshakeService handshake = new ClientHandshakeService();
            Session session = handshake.handle(in, out);
            logger.info("Handshake complete. Session: {}", session.getSessionId());

            try(MessageService messageService = new MessageService(out, session)) {
                new MessageQueue()
                        .ready("READY")
                        .data("Hello from client!")
                        .data("TLS handshake works perfectly.")
                        .flushTo(messageService);
            }
        }

        logger.info("Disconnected from {}:{}", host, port);
    }
}
