package net.bodkasoft.client;

import net.bodkasoft.client.network.ConnectionManager;

public class ClientApp {

    private static final String HOST = "localhost";
    private static final int PORT = 8080;

    public static void main(String[] args) throws Exception {
        ConnectionManager connection = new ConnectionManager(HOST, PORT);
        connection.start();
    }
}