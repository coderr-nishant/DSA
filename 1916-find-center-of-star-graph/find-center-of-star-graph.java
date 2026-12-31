class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<edges.length;i++){
            map.put(edges[i][0],map.getOrDefault(edges[i][0],0)+1);
            map.put(edges[i][1],map.getOrDefault(edges[i][1],0)+1);
        }
        int node=0;
        for(int i=0;i<edges.length;i++){
            if(map.get(edges[i][0])==edges.length){
                node=edges[i][0];
                break;
            }
            else if(map.get(edges[i][1])==edges.length){
                node=edges[i][1];
                break;
            }
        }
        return node;
    }
}