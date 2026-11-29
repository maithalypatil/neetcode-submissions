class Solution {
    public int majorityElement(int[] nums) {
        int ele = 0;
        int count = 0;
        for(int num : nums){
            if(count==0){
                ele = num;
                count = 1;
            } else if(num==ele){
                count++;
            } else {
                count--;
            }
        }
        int count1 = 0;
        for(int i=0; i<nums.length; i++){
            if(nums[i]==ele){
                count1++;
            }
        }
        if(count1>(nums.length/2)) return ele;
        else return -1;
    }
}