class Solution {

  //In dfs mark src vis and add to res then check it adj if not vist call dfs for their adj node .
    
    private void dfs(int i , boolean[] vis ,ArrayList<ArrayList<Integer>> adj, ArrayList<Integer> res){
        vis[i] = true ;
        res.add(i);
        
        for(Integer x : adj.get(i)){
            if(vis[x] == false){
                dfs(x,vis,adj,res);
            }
        }
    }
    
    public ArrayList<Integer> dfs(ArrayList<ArrayList<Integer>> adj) {
        
        ArrayList<Integer> res = new ArrayList<>();
        int v = adj.size();
        boolean vis[] = new boolean[v];
        
        dfs(0,vis,adj,res);
        return res;
    }
    
    
}