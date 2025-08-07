
package dsa;

public class CheckParenthesis {
    boolean checkBraces(String exp){
        String openbraces="[{(";
        String closedbraces="]})";
        Stacks stk=new Stacks(exp.length());
        for(int i=0;i<exp.length();i++){
            char ch=exp.charAt(i);
            if(ch=='[' || ch=='{' || ch=='('){
                //opening bracket case
                stk.push(ch);
            }
            else{
                //closing bracket case
                int indx=closedbraces.indexOf(ch);
                char crossopenbraces=openbraces.charAt(indx);
                if(stk.isEmpty()){
                  return false;
                }
                if(stk.pop()!=crossopenbraces){
                    return false;
                }
            }
        }
        if(!stk.isEmpty()){
            return false;
        }
        return true;
    }
    
    public static void main(String[] args) {
        CheckParenthesis chk=new CheckParenthesis();
        System.out.println(chk.checkBraces("[{}]"));
        System.out.println(chk.checkBraces("[{)]"));
    }
    
}
