class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        HashMap<Integer,Integer> map=new  HashMap<>();
        List<Integer> list=new ArrayList<>();

        for(int i=0;i<nums.length;i++){
            int n=nums[i];
            map.put(n,map.getOrDefault(n,0)+1);
        }
        for(int n:map.keySet()){
            if(map.get(n)>1){
                list.add(n);
            }
        }
        return list;
    }

}
