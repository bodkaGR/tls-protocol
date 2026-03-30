package net.bodkasoft.client;

import net.bodkasoft.client.network.ConnectionManager;

public class ClientApp {

    private static final String host = "localhost";
    private static final int port = 8080;

    public static void main(String[] args) throws Exception {
        ConnectionManager connection = new ConnectionManager(host, port);
        connection.start();
    }
}