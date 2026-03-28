package net.bodkasoft.server;

import net.bodkasoft.server.network.ServerListener;

public class ServerApp {
    public static void main(String[] args) throws Exception {
        ServerListener server = new ServerListener(8080);
        server.start();
    }
}