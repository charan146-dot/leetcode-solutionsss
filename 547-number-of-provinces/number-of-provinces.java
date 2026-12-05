class Solution {
    public int findCircleNum(int[][] isConnected) {

        int n=isConnected.length;
        boolean vis[] =new boolean[n];
        int count=0;
        for(int i=0;i<n;i++){

            if(!vis[i]){
                count+=1;
            
             Queue<Integer> q=new LinkedList<>();
             q.add(i);

             while(!q.isEmpty()){
                int curr=q.poll();


                for(int j=0;j<n;j++){

                    if(isConnected[curr][j]==1 && !vis[j]){
                        vis[j]=true;
                        q.add(j);
                    }
                }
             }
            }




        }

        return count;
        

    }
}