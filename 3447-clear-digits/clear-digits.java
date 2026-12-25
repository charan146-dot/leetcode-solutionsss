class Solution {
    public String clearDigits(String s) {
        Stack<Character> ans=new Stack<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(Character.isDigit(c)){
                if(!ans.isEmpty()){
                    ans.pop();
                }
            }
            else{
                ans.push(c);
            
     }
        }
     StringBuilder fin=new StringBuilder();
     while(!ans.isEmpty()){
    fin.append(ans.pop());
     }

     return fin.reverse().toString();   
    
}
}