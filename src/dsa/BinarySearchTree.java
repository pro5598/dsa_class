/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsa;

/**
 *
 * @author Nitro 5
 */
public class BinarySearchTree {
    public static class Node{
        Node left;
        Node right;
        int data;
        Node (int data){
            this.data = data;
        }
        
    }
    
    Node root;
    
    void insertBst(int data){
        root = createBST(data,root);
    }
        
        Node createBST(int data,Node root){
            if (root == null){
                return new Node(data);
            }
            
            if(data<root.data){
                root.left = createBST(data,root.left);
            }
            
            if(data>root.data){
                root.right = createBST(data,root.right);
            }
            
            return root;
    }
        
           void inorder(Node root){
               if(root == null){
                   return;
           }
               inorder(root.left);
               System.out.println(root.data);
               inorder(root.right);

}

public static void main(String[] args){
    BinarySearchTree t = new BinarySearchTree();
    t.insertBst(50);
    t.insertBst(40);
    t.insertBst(45);
    t.insertBst(70); 
    t.insertBst(65);
    t.insertBst(85);
    t.insertBst(30);
     
    t.inorder(t.root);
    
}
}



