package dsa;

public class Queues {
    int front=-1;
    int rear=-1;
    int size;
    int queue[];
    Queues(int size){
        this.size=size;
        queue=new int[size];
    }
    
    void enqueue(int data){
        if(isFull()){
            System.out.println("queue is full");
        }
        else{
            if(isEmpty()){
                front=rear=0;
                queue[rear]=data;
            }
            else{
                queue[++rear]=data;
            }
        }
    }
    
    int dequeue(){
        if(isEmpty()){
            System.out.println("queue is empty");
            return -1;
        }
        if(front==rear){
            int temp=front;
            front=rear=-1;
            return queue[temp];
        }
        return queue[front++];
    }
    
    boolean isFull(){
        return rear==size-1;
    }
    boolean isEmpty(){
        return  front==-1 && rear==-1;
    }
    
}
