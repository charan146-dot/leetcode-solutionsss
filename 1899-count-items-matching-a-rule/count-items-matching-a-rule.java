class Solution {
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int a=0;
        for(int i=0;i<items.size();i++){
                if(ruleKey.equals("type")){
                    if(items.get(i).get(0).equals(ruleValue)){
                        a++;
                    }

                }
                else if(ruleKey.equals("color")){
                     if(items.get(i).get(1).equals(ruleValue)){
                        a++;
                    }

                }
                else{
                     if(items.get(i).get(2).equals(ruleValue)){
                        a++;
                    }

                
            }
        }
        return a;
        
    }
}