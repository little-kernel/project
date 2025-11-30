package com.threads;

public class DataSharing {
    public static void main(String[] args) throws InterruptedException {
        Data d=new Data();

        Thread t1 = new Thread(d);
        Thread t2 = new Thread(d);
        Thread t3 = new Thread(d);

        t1.start();
        t2.start();
        t3.start();

        t1.join(); //Waits for this thread to terminate for up to the given waiting duration.
        t2.join();  //This method does not wait if the duration to wait is less than or equal to zero.
        t3.join();   // In this case, the method just tests if the thread has terminated.
        System.out.println(d.getVal());

    }
}
class Data implements Runnable{

    int c=0;
    @Override
    public void run() {
        synchronized (this){  //syncronize all the variable data
        for(int i=1;i<=10000;c++,i++){
        }
        }
    }
    int getVal(){
        return c;
    }
}
