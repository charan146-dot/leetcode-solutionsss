class Solution {
    public long subArrayRanges(int[] nums) {
        

     long ans=0;
    for(int i=0;i<nums.length;i++){
    int  max=nums[i];
     int  min=nums[i];
        for(int j=i;j<nums.length;j++){
            if(nums[j]<min){
                min=nums[j];

            }
            if(nums[j]>max){
                max=nums[j];
            }
         ans+=max-min;



        }



    }
    return ans;

        
    }
}