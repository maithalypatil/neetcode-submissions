class Solution {
    public int[] topKFrequent(int[] nums, int k) {
       HashMap<Integer,Integer> map = new HashMap<>();
       for(int ele : nums){
        map.put(ele,map.getOrDefault(ele,0)+1);
       } 
       PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->map.get(a)-map.get(b));
       for(int ele : map.keySet()){
        pq.add(ele);
       }
       while(pq.size()>k){
       pq.remove();
       }  
       int[] ans = new int[k];
       for(int i=0; i<k; i++){
        ans[i] = pq.remove();
       }
       return ans;
        }
}
