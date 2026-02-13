package org.example.springcore;

public class ConnectionSettings {
    private int timeOut;
    private String connectionName;
    private final String connectionUrl;

    public ConnectionSettings(int timeOut, String connectionName, String connectionUrl) {
        this.timeOut = timeOut;
        this.connectionName = connectionName;
        this.connectionUrl = connectionUrl;
    }

    public ConnectionSettings(String connectionUrl) {
        this.connectionUrl = connectionUrl;
    }

    public void setTimeOut(int timeOut) {
        this.timeOut = timeOut;
    }

    public void setConnectionName(String connectionName) {
        this.connectionName = connectionName;
    }

    public int getTimeOut() {
        return this.timeOut;
    }

    public String getConnectionName() {
        return this.connectionName;
    }

    public String getConnectionUrl() {
        return this.connectionUrl;
    }

    public void init() {
        System.out.println("Initializing...");
    }
}
