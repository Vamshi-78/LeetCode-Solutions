class Solution {
    public int findCenter(int[][] edges) {
        int n=edges.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int[] edge:edges){
            int u=edge[0];
            int v=edge[1];
            map.put(u,map.getOrDefault(u,0)+1);
            map.put(v,map.getOrDefault(v,0)+1);
        }
        int max=0;
        int center=0;
        for(Map.Entry<Integer,Integer> entry:map.entrySet()){
            int node=entry.getKey();
            int freq=entry.getValue();
            if(freq>max){
                max=freq;
                center=node;
            }
        }
        return center;
    }
}