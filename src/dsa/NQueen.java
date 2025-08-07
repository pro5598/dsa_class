
package dsa;

import java.util.ArrayList;
import java.util.List;

public class NQueen {
    
    boolean isSafe(char board[][],int row, int col){
        //horizontal case
        int r=row;
        for(int c=0;c<board[0].length;c++){
            if(board[r][c]=='Q'){
                return false;
            }
        }
        
        //vertical case
        int c=col;
        for(r=0;r<board.length;r++){
            if(board[r][c]=='Q'){
            return false;
            }
        }
        
        //dioganally left upward case
        r=row;
        for(c=col;r>=0&&c>=0;r--,c--){
            if(board[r][c]=='Q'){
                return false;
            }
        }
        
        //diagonally right downward
         r=row;
        for(c=col;r<board.length&&c<board.length;r++,c++){
            if(board[r][c]=='Q'){
                return false;
            }
        }
        
        //diagonally right upward
        
        r=row;
        for(c=col;r>=0&&c<board.length;r--,c++){
            if(board[r][c]=='Q'){
                return false;
            }
        }
        
        //diagonally downward left
        
        r=row;
        for(c=col;r<board.length&&c>=0;r++,c--){
            if(board[r][c]=='Q'){
                return false;
            }
        }
        
        
        return true;
    }
    
    
    void helper(char board[][], int col, List<List<String>> allboard){
        if(col==board.length){
         saveBoard(allboard);
        return;
        }
        
       for(int i=0;i<board.length;i++){
           if(isSafe(board, i, col)){
               board[i][col]='Q';
               helper(board,col+1,allboard);
               board[i][col]='.';
           }
       } 
    
    }
    
    void saveBoard(List<List<String>> allboard){
    
    }
    
    public static void main(String[] args) {
        NQueen n= new NQueen();
        List<List<String>> allboard=new ArrayList<>();
        n.helper(new char[4][4], 0, allboard);
    }
    
}
