package net.bodkasoft.server.network;

import net.bodkasoft.common.model.Session;
import net.bodkasoft.common.registry.MessageHandlerRegistry;
import net.bodkasoft.server.handshake.ServerHandshakeService;
import net.bodkasoft.server.service.MessageService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class ClientHandler implements Runnable {

    private static final Logger logger = LoggerFactory.getLogger(ClientHandler.class);

    private final Socket socket;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (socket) {
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            out.flush();
            ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

            logger.info("Starting handshake with client...");
            ServerHandshakeService handshake = new ServerHandshakeService();
            Session session = handshake.handle(in, out);
            logger.info("Handshake completed");

            logger.info("Waiting for client message...");
            MessageHandlerRegistry registry = MessageHandlerRegistry.withDefaultHandlers();
            MessageService messageService = new MessageService(session, registry);
            messageService.receive(in);

        } catch (Exception e) {
            logger.error("Error handling client", e);
        }

        logger.info("Connection closed");
    }
}
