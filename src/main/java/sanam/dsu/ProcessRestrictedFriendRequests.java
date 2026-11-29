package sanam.dsu;

import java.util.Arrays;

public class ProcessRestrictedFriendRequests {
    int[] rank;
    int[] parent;

    private int find(int x){
        if(x == parent[x]){
            return x;
        }
        return parent[x] = find(parent[x]);
    }

    private void Union(int a, int b){
        int parent_a = find(a);
        int parent_b = find(b);

        if(parent_a == parent_b){
            return;
        }

        if(rank[parent_a] > rank[parent_b]){
            parent[parent_b] = parent_a;
        }else if(rank[parent_a] < rank[parent_b]){
            parent[parent_a] = parent_b;
        }else{
            parent[parent_a] = parent_b;
            rank[parent_b]++;
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        rank = new int[n];
        parent = new int[n];
        int resultSize = requests.length;
        boolean[] result = new boolean[resultSize];
        int i = 0;

        for(int k=0;k<n;k++){
            parent[k] = k;
        }

        for(int [] request : requests){
            int u = request[0];
            int v = request[1];

            int rootU = find(u);
            int rootV = find(v);

            boolean canBeFriends = true;
            for(int [] restriction : restrictions){
                int x = restriction[0];
                int y = restriction[1];

                int rootX = find(x);
                int rootY = find(y);

                if( (rootX == rootU && rootY == rootV ) ||
                    (rootX == rootV && rootY == rootU) )
                    {
                        canBeFriends = false;
                        break;
                    }
            }

            if(canBeFriends){
                Union(u,v);
            }

            result[i++] = canBeFriends;
        }
        return result;
    }

    public static void main(String[] args) {
        ProcessRestrictedFriendRequests process = new ProcessRestrictedFriendRequests();
        int n = 3;
        int[][] restrictions = {{0,1}};
        int[][] requests = {{0,2},{2,1}};
        boolean[] result = process.friendRequests(n, restrictions, requests);
        System.out.println(Arrays.toString(result));
    }


}
