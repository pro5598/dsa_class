
package dsa;

public class FindPermutation { 
    public void findPermutation(String str, String perm){
        //bounding condition
        if(perm.length()!=0 && perm.charAt(0)!='B'){
        return;
        } 
        if(str.length()==0){
            
            System.out.println(perm);
            return;
        }
        for(int i=0;i<str.length();i++){
            char curr=str.charAt(i);
            String newstr=str.substring(0, i)+str.substring(i+1);
            findPermutation(newstr, perm+curr);   
        }
    }
    
    public static void main(String[] args) {
        FindPermutation f=new FindPermutation();
        String str="ABC";
        f.findPermutation(str, "");  
    }
}
