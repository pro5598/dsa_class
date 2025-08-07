
package dsa;

import java.util.Stack;

public class InfixToPostfix {
    
    int precedence(char ch){
        if(ch=='^'){
            return 3;
        }
        else if(ch=='*' || ch=='/'){
            return 2;
        }
        else if(ch=='+' || ch=='-'){
            return 1;
        }
        else{
            return -1;
        }
    
    }
    
    String convertToPostfix(String exp){
        Stacks stk=new Stacks(exp.length());
        String res="";
           for(int i=0;i<exp.length();i++){
               char ch=exp.charAt(i);
               if(precedence(ch)>0){
                   //operator
                   while(!stk.isEmpty() &&precedence(ch)<=precedence(stk.peek())){
                       res=res+stk.pop();
                   }
                   stk.push(ch);
                   
               }
               else{
               //opherend or bracket
                if(ch=='('){
                    stk.push(ch);
                }
                else if(ch==')'){
                    char popedchar=stk.pop();
                    while(popedchar!='('){
                        res=res+popedchar;
                        popedchar=stk.pop();
                    }
                }
                else{
                    res=res+ch;
                }
               }
               
           }
           
         while(!stk.isEmpty()){
          res=res+stk.pop();
          
         }  
        
        return res;
    }
    
    public static void main(String[] args) {
        InfixToPostfix i=new InfixToPostfix();
        System.out.println(i.convertToPostfix("5+(9-3)/2"));
    }
}
