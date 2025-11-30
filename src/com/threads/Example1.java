package com.threads;

public class Example1 {
    public static void main(String[] args) {
        Thread t = Thread.currentThread();
        System.out.println("\n" + t.getName() + " is the current running thread");
        FileDownloader downloader = new FileDownloader();
        Thread thread = new Thread(downloader);
        thread.start(); //runnable state (can't predict)
//        thread.run();
        hello();
        System.out.println("Main ends");

    }

    static void hello() {
        Thread t = Thread.currentThread();
        System.out.println(t.getName() + " is the current running thread");
    }
}
