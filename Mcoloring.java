
import java.util.List;

public class Mcoloring {
    public static boolean isSafe(int node, int col, List<Integer>[] G, int[] color, int n){
        for(int it : G[node]){
            if(color[it] == col) return false;
        }
        return true;
    }
    public static boolean solve(int node, List<Integer>[] G, int[] color, int n,int m, int col){
        if(node == n) return true;

        for(int i=1;i<m;i++){
            if(isSafe(node, i, G, color, n)){
                color[node] = i;
                if(solve(node+1, G, color, n, m, col) == true) return true;
                color[node] = 0;
            }
        }
        return false;
    }
}
