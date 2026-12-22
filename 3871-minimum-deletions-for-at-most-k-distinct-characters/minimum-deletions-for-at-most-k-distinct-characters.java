class Solution {
    public int minDeletion(String s, int k) {

        ArrayList<Integer> ans=new ArrayList<>();
        int[] fre =new int[26];
        for(int i=0;i<s.length();i++){
            fre[s.charAt(i)-'a']++;

            }
            for(int i=0;i<fre.length;i++){
                if(fre[i]>0){
                    ans.add(fre[i]);
                }
            }
        Collections.sort(ans);
        int fin=0;
        for(int i=0;i<ans.size()-k;i++){
            fin+=ans.get(i);
        }    


        return fin;
       
    }
}