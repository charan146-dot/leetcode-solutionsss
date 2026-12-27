class Solution {
    public boolean isIsomorphic(String s, String t) {
        
    HashMap<Character,Character> st=new HashMap<>();
    for(int i=0;i<s.length();i++){
        char a=s.charAt(i);
        char b=t.charAt(i);
        if(st.containsKey(a)){
            if(st.get(a)!=b){
                return false;
            }


        }
        else{
            if(st.containsValue(b)){
                return false;
            }
            st.put(a,b);
            
        }
    }
    return true;
    }
}