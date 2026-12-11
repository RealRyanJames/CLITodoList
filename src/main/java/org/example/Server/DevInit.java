package org.example.Server;

public class DevInit implements IServerConnected {

    @Override
    public String onConnection() {
        if (this.isConnectDB()) {
            return "jdbc:postgresql://localhost:5432/todos";
        }

        return "jdbc:postgresql://localhost:5432/todos";
    }

    @Override
    public boolean isConnectDB() {
        return true;
    }
}
