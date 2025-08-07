/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsa;

/**
 *
 * @author Nitro 5
 */



class MyThread extends Thread{
    String name;
    MyThread(String name){
        this.name = name;
    }
    
    public void run(){
        for(int i = 0; i<10; i++){
            System.out.println("downloading image =" + name + i + ".jpg");
        }
        
        try{
            Thread.sleep(1000);
        }
        
        catch(Exception ee){
            {ee.printStackTrace();}
        }
    }
    
    
}
public class ThreadExample {
    public static void main (String[] args){
        System.out.println("application started");//task 1
        for (int i = 0; i<10; i++){
            System.out.println("downloading image = image" + i + ".jpg");//task 2
        }
        System.out.println("application stop");//task 3
        
        MyThread t1 = new MyThread("dog");
        MyThread t2 = new MyThread("cat");
        t1.start();
        t2.start();
}
}
