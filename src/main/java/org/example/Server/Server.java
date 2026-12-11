package org.example.Server;

interface IServerConnected {
    String onConnection();

    boolean isConnectDB();
}

class ServerUI {

    final int SECONDS = 10000 - 5000;
}


public class Server extends ServerUI {
    public final int SECONDS = new ServerUI().SECONDS;
}
