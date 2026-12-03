class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String,List<String>> map=new  HashMap<>();

       for(String str:strs){

        //sort each string
        char arr[]=str.toCharArray();
        Arrays.sort(arr);

        //sorted string becomes the key
         String key = new String(arr);

        //create a list if the string doesn't exist
         map.putIfAbsent(key,new ArrayList<>());

        // Add original string
        map.get(key).add(str);

       }

       return new ArrayList<>(map.values());
    }
}
