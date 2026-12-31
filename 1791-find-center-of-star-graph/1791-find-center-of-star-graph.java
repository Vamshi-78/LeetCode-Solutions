class Solution {
    public int findCenter(int[][] edges) {
        // HashMap<Integer,Integer> map=new HashMap<>();
        // for(int[] edge:edges){
        //     int u=edge[0];
        //     int v=edge[1];
        //     map.put(u,map.getOrDefault(u,0)+1);
        //     map.put(v,map.getOrDefault(v,0)+1);
        // }
        // int max=0;
        // int center=0;
        // for(Map.Entry<Integer,Integer> entry:map.entrySet()){
        //     int node=entry.getKey();
        //     int freq=entry.getValue();
        //     if(freq>max){
        //         max=freq;
        //         center=node;
        //     }
        // }
        // return center;

        int a=edges[0][0];
        int b=edges[0][1];
        int c=edges[1][0];
        int d=edges[1][1];
        if(a==c||a==d)
        return a;
        else
        return b;
    }
}