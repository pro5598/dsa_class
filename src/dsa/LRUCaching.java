package dsa;

//Implementation of LRU caching

import java.util.HashMap;

public class LRUCaching {
    public static class Node{
        int k; int v; Node next; Node prev;
        Node(int k, int v){
            this.k = k;
            this.v = v;
            this.next = this.prev = null;
            
        }
    }
    
    int capacity;
    HashMap<Integer,Node>map;
    LRUCaching(int capacity){
        this.capacity = capacity;
        map = new HashMap<>();
    }
    
    void put(int key, int value){
        if(map.containsKey(key)){
            //update value
            remove(map.get(key));
            
        }

        else if(map.size() == capacity){
            //full
            //remove tail()
            remove(dummytail.prev);
        }
        Node newnode = new Node(key,value);
        insert(newnode);
    }
    
    int get(int key){
        Node node = map.get(key);
        
        if(node == null){
            return -1;
        }
        remove(node);
        insert(node);
        return node.v;
    }
        
        
    
    Node dummyhead = new Node(-1,-1);
    Node dummytail = new Node(-1,-1);
    
    void insert(Node node){
        map.put(node.k, node);
        
        if(dummyhead.next == null){
            dummyhead.next = node;
            node.prev = dummyhead;
            node.next = dummytail;
            dummytail.prev = node; 
        }
        
        else{
            node.next = dummyhead.next;
            node.prev = dummyhead;
            dummyhead.next.prev = node;
            dummyhead.next = node;
        }
        
    }
    
    void remove(Node node){
        //remove node from linked list and hashmap
        map.remove(node.k);
        node.prev.next = node.next;
        node.next.prev = node.prev;
        node.next = node.prev = null;
    }
}
