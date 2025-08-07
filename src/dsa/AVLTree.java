/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsa;                          

/**
 *
 * @author Nitro 5
 */
public class AVLTree {
    public static class Node{
        Node left;
        Node right;
        int data;
        int height;
        Node (int data){
            this.data = data;
            this.height = 1;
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
            
            else{
                return root;
            }
           
            root.height = 1+Math.max(getHeight(root.left), getHeight( root.right));
            int balanceFactor = getBalanceFactor(root);
            if (balanceFactor>1 && data<root.left.data){
                //case left left(LL)
                return rightRotation(root);
                
            }
            
            if (balanceFactor>1 && data>root.left.data){
                //case left right(LR)
                root.left = leftRotation(root.left);
                return rightRotation(root);
                
            }
            
            if (balanceFactor>-1 && data>root.right.data){
                //case right right(RR)
                leftRotation(root);
                
            }
            
            if (balanceFactor<-1 && data<root.right.data){
                //case right left(RL)
                root.right = rightRotation(root.right);
                return leftRotation(root);
            }
            
            return root;
        }
        
        Node rightRotation(Node y){
            Node x = root.left;
            Node t2 = x.right;
            x.right = y;
            y.left = t2;
            y.height = 1 + Math.max(getHeight(y.left),getHeight(y.right));
            x.height = 1 + Math.max(getHeight(x.left),getHeight(x.right));
            return x;
        }
        
        Node leftRotation(Node x){
            Node y = x.right;
            Node t2 = y.left;
            y.left = x;
            x.right = t2;
            x.height = 1 + Math.max(getHeight(x.left),getHeight(x.right));
            y.height = 1 + Math.max(getHeight(y.left),getHeight(y.right));
            return y;
        }
        
        int getBalanceFactor(Node root){
            if(root == null){
                return 0;
            }
            return getHeight(root.left) - getHeight(root.right);
        }   
        
        int getHeight(Node root){
            if(root == null){
                return 0;
            }
            return root.height;
    }
}
