class Solution {
    public int sumOfUnique(int[] nums) {
        HashMap<Integer , Integer> map = new HashMap<>();
        for(int ele : nums){
            if(!map.containsKey(ele)) map.put(ele, 1);
            else{
                int freq =map.get(ele);
                map.put(ele, freq+1);
            }
        }
        int sum =0;
        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            if(entry.getValue() == 1){
                sum = sum + entry.getKey();
            }
            
        }
        return sum;

    }
}