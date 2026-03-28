package net.bodkasoft.client;

import net.bodkasoft.client.network.ConnectionManager;

public class ClientApp {
    public static void main(String[] args) throws Exception {
        ConnectionManager connection = new ConnectionManager("localhost", 8080);
        connection.start();
    }
}