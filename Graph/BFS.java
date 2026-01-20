package Graph;
import java.util.* ;
//The question is given on GFG

// solution 
//take 1 queue and 1 vis[] put the src and mark it visted and put in queue , run while until q is not empty . remove element from q and put in res . Now check its adj wheather they are visted or not . if not mark visted and add to q . 
public class BFS {
  public ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj , int src){
    ArrayList<Integer> res = new ArrayList<>() ;
    Queue<Integer> q = new LinkedList<>() ;
    int V = adj.size();
    boolean vis[] = new boolean[V];

    q.add(src) ;
    vis[src] = true ;

    while(!q.isEmpty()){
      Integer cur = q.poll();
      res.add(cur) ;

      for(Integer i : adj.get(cur)){
        if(!vis[i]){
          vis[i] = true ;
          q.add(i);
        }
      }
    }
    return res ;
  }
}
