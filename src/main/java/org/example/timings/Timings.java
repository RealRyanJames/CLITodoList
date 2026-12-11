package org.example.timings;

import org.example.Server.Server;

public class Timings {
    public void Sleep() throws InterruptedException {
        Thread.sleep(new Server().SECONDS);
    }
}