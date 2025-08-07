/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsa;

/**
 *
 * @author Nitro 5
 */
public class LinearProbing {
    int key[];
    int value [];
    int hashtable [];
    int size ;//using division method with modulus 10


    LinearProbing(int size){
        this.size = size;
        key = new int[size];
        value = new int[size];
        hashtable = new int[size];
        for(int i = 0; i<size;i++){
            key[i] = value[i] = -1;
        }
    }
    
    void inesert(int k,int v){
        int location = hasFunction(k);
        int i = location;
        int cnt = 0;
        do{
            if(key[i] == 0){
                key[location] = k;
                value[location] = v;
            }
            if(key[i] == k){
                value[location] = v;
            }
             
            i = (i+cnt)%10;
            cnt++;
        }
        
        while(i!= location);
    }
    
    int get(int k){
        int location = hasFunction(k);
        int i = location;
        int cnt  = 0;
        do{
            if(key[location] == k){
                return value[location];
            }
            i = (i+cnt)%10;
            
            cnt++;
        }
        while(i!=location);
        
        return -1;
    }
    
    int hasFunction(int k){
        return (2*3+3)%10;
    }
    
}
  