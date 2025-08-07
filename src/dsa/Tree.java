/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsa;

/**
 *
 * @author Nitro 5
 */
public class Tree {
    public static class Node{
        Node left;
        Node right;
        int data;
        Node(int data){
            this.data = data;
            this.left = this.right = null;
        }
    }
    
    void preorder(Node root){
        if (root == null){
            return;
        }
       preorder(root.left);
        System.out.println(root.data);
       preorder(root.right);
    }

    void inorder(Node root){
        if (root == null){
            return;
        }
       inorder(root.left);
        System.out.println(root.data);
       inorder(root.right);
    }


     void postorder(Node root){
         if (root == null){
            return;
        }
        postorder(root.left);
        System.out.println(root.data);
        postorder(root.right);
    }
     
    public static void main(String[] args){
        Tree t = new Tree();
        Node root = new Node (10);
        root.left = new Node(20);
        root.right = new Node(30);
        root.left.left=new Node(40);
        root.left.right = new Node(50);
        root.right.left = new Node(60);
        t.preorder(root);
    }
}
