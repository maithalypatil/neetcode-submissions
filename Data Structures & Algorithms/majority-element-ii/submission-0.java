class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> list = new ArrayList<>();
        int ele1 = 0;
        int ele2 = 0;
        int count1 = 0;
        int count2 = 0;
        for(int num : nums){
            if(ele1==num){
              count1++;
            } else if(ele2==num){
               count2++;
            } else if(count1==0){
                ele1 = num;
                count1=1;
            } else if(count2==0){
                ele2 = num;
                count2=1;
            }else{
                count1--;
                count2--;
            }
        }
        int count3 = 0;
        int count4 = 0;
        for(int num : nums){
            if(ele1==num){
                count3++;
            }
            if(ele2==num){
                count4++;
            }   
        }
        if(count3>(nums.length/3)) list.add(ele1);
        if(count4>(nums.length/3)) list.add(ele2);
        return list;
    }
}