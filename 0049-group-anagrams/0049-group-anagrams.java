class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // HashMap<String, List<String>> ans=new HashMap<>();
        // for(String s:strs){
        //     char[] charArray=s.toCharArray();
        //     Arrays.sort(charArray);
        //     String sortedStr=new String(charArray);
        //     ans.putIfAbsent(sortedStr,new ArrayList<>());
        //     ans.get(sortedStr).add(s);
        // }
        // return new ArrayList<>(ans.values());


        HashMap<String,List<String>> map=new HashMap<>();
        for(String s:strs){
            char[] c=s.toCharArray();
            Arrays.sort(c);
            String key=new String(c);
            if(map.containsKey(key)){
                map.get(key).add(s);
            }
            else{
                List<String> list=new ArrayList<>();
                list.add(s);
                map.put(key,list);
            }
        }
        return new ArrayList<>(map.values());
    }
}