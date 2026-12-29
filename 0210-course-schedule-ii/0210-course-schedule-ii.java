class Solution {
    public int[] findOrder(int V, int[][] prerequisites) {
         List<List<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) adj.add(new ArrayList<>());

        for (int[] pre : prerequisites)
            adj.get(pre[1]).add(pre[0]);
        int[] in = new int[V];
        for(int i = 0; i<V ; i++){
            for(int j : adj.get(i)){
                in[j]++;
            }}

            Queue<Integer> q = new LinkedList<>();
            for(int i = 0; i<V ; i++){
                if(in[i] == 0) q.offer(i);
            }
            List<Integer> topo = new ArrayList<>();
            while(!q.isEmpty()){
                int node = q.poll();
                topo.add(node);

                for(int next : adj.get(node)){
                    in[next]--;
                    if(in[next] == 0) q.offer(next);
                }
            }
        

    if(topo.size() != V) return new int[0];
    int[] to = new int[V];
    for(int i=0;i<V;i++){
        to[i] = topo.get(i);
    }
    
    return to;
    }
}