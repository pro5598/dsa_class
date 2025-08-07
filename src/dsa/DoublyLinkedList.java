
package dsa;

public class DoublyLinkedList {
    public static class Node{
        Node prev;
        Node next;
        int data;
        Node(int data){
            this.data=data;
            this.prev=next=null;
        }
    }
    
    Node dummyhead=new Node(-1);
    Node dummytail=new Node(-1);
    
    void addNode(int data){
        Node newnode=new Node(data);
        if(dummyhead.next==null){
            dummyhead.next=newnode;
            newnode.prev=dummyhead;
            newnode.next=dummytail;
            dummytail.prev=newnode;
        }
        else{
            dummytail.prev.next=newnode;
            newnode.prev=dummytail.prev;
            newnode.next=dummytail;
            dummytail.prev=newnode;
        
        }
        
    }
    
       void printList(){
        Node current=dummyhead.next
                ;
        while(current!=null){
            System.out.println(current.data);
            current=current.next;
        }
    }
    
    
}
