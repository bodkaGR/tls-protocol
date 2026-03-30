package net.bodkasoft.client.network;

import net.bodkasoft.client.handshake.ClientHandshakeService;
import net.bodkasoft.client.service.MessageService;
import net.bodkasoft.common.model.MessageType;
import net.bodkasoft.common.model.Session;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class ConnectionManager {

    private final String host;
    private final int port;

    public ConnectionManager(String host, int port) {
        this.host = host;
        this.port = port;
    }

    public void start() throws Exception {
        Socket socket = new Socket(host, port);

        ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
        out.flush();
        ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

        ClientHandshakeService handshake = new ClientHandshakeService();
        Session session = handshake.handle(in, out);

        MessageService messageService = new MessageService(session);
        messageService.send(out, MessageType.READY, "READY");
        messageService.send(out, MessageType.DATA,"Hello from client!");
        messageService.send(out, MessageType.EXIT, "");

        out.flush();

        socket.close();
    }
}
