package org.example.Server;

interface IServerConnected {
    String onConnection();

    boolean isConnectDB();
}

public class DevInit implements IServerConnected {

    @Override
    public String onConnection() {
        if (this.isConnectDB()) {
            return "jdbc:postgresql://localhost:5432/todos";
        }
    }

    @Override
    public boolean isConnectDB() {
        return true;
    }
}

class ServerUI {

    final int SECONDS = 10000 - 5000;
}


public class Server extends ServerUI {
    public final int SECONDS = new ServerUI().SECONDS;
}
