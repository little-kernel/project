package com.threads;

public class FileDownloader implements Runnable{
    @Override
    public void run() {
        Thread t = Thread.currentThread();
        System.out.println( t.getName() + " child thread started running");
    }
}
