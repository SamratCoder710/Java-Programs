package sanam.dsu;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class SmallestStringsWithSwaps {

    private int[] parent;
    private int[] rank;

    private int find(int x){
        if( x == parent[x]){
            return x;
        }
        return parent[x] = find(parent[x]);
    }

    private void Union(int x, int y){
        int parent_x = find(x);
        int parent_y = find(y);

        if(parent_x == parent_y){
            return;
        } 

        if(rank[parent_x] > rank[parent_y]){
            parent[parent_y] = parent_x;
        }else if(rank[parent_x] < rank[parent_y]){
            parent[parent_x] = parent_y;
        }else{
            parent[parent_x] = parent_y;
            rank[parent_y]++;
        }
    }
    
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        rank = new int[n];

        for(int i=0;i<n;i++){
            parent[i] = i;
        }

        for(List<Integer> pair : pairs){
            Union(pair.get(0), pair.get(1));
        }

        Map<Integer, PriorityQueue<Character>> componentMap = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = find(i);
            componentMap.computeIfAbsent(root, k -> new PriorityQueue<>()).offer(s.charAt(i));
        }

        // 3. Build result by polling the smallest available char for each index
        StringBuilder result = new StringBuilder(n);
        for (int i = 0; i < n; i++) {
            int root = find(i);
            result.append(componentMap.get(root).poll());
        }

        return result.toString();
    }

    
    public static void main(String[] args) {
        SmallestStringsWithSwaps solution = new SmallestStringsWithSwaps();
        String s = "dcab";
        List<List<Integer>> pairs = List.of(
            List.of(0, 3),
            List.of(1, 2)
        );
        String result = solution.smallestStringWithSwaps(s, pairs);
        System.out.println(result); // Output: "bacd"
    }
}
