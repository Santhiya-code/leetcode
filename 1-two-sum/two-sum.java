class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] res=new int[2];
        int k=0;
        for(int i=0;i<nums.length-1;i++){
            for(int j=i+1;j<nums.length;j++){
                if((nums[i]+nums[j])==target){
                res[k]=i;
                res[k+1]=j;
            }
            }
        }
        // if(res[0]==0 && res[1]==0 && nums[0]+nums[nums.length-1]==target){
        //    res[j]=0;
        //    res[j+1]=nums.length-1;
        // }
        return res;
    }
}