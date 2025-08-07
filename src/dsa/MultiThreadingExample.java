/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsa;

/**
 *
 * @author LENOVO
 */


class Printer {
//    String doc;
//    int size;
//    Printer(String doc, int size) {
//        this.doc = doc;
//        this.size =  size;
//    }
    void print(String doc, int size) {  
    for (int i = 0; i < 10; i++) {
            System.out.println("printing document " + doc + i + " ");
}
}
}


class MyThread extends Thread {
    Printer pref;
    MyThread(Printer pref) {
        this.pref = pref;
        
    }
    public void run () {
        pref.print("Algorithm", 10);
    }
}

class YourThread extends Thread {
    Printer pref;
    YourThread(Printer pref) {
        this.pref = pref;
        
    }
    public void run () {
        pref.print("Java", 10);
    }
}

public class MultiThreadingExample {
    public static void main(String[] args) {
        Printer pref = new Printer();
        MyThread t1 = new MyThread(pref);
        YourThread t2 = new YourThread(pref);
        t1.start();
//        try {
//            t1.join();
//        }
//        catch(Exception e) {
//              e.printStackTrace();  
//        }
        t2.start();
    }
    
}