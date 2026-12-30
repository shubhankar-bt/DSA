// => First prepare the edge list with source, dest, weight from the point table
// => sort
// => apply krushkal

class DSU {
    int parent[];
    int rank[];

    public DSU(int x) {
        parent = new int[x];
        rank = new int[x];

        for(int i = 0; i<x; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
    }

    public int find(int n) {
        if(parent[n] == n) {
            return n;
        }

        return parent[n] = find(parent[n]);
    }        

    public boolean union(int u, int v) {

        int pu = find(u);
        int pv = find(v);


        if(pu == pv) return false;

        if(rank[pu] == rank[pv]) {
           parent[pv] = pu;
           rank[pu]++; 
        } else if(rank[pu] > rank[pv]) {
            parent[pv] = pu;
        } else {
            parent[pu] = pv;
        }

        return true;
    } 
}


class Solution {
    
    public int minCostConnectPoints(int[][] points) {

        ArrayList<int[]> edges = new ArrayList<>();

        for(int i = 0; i < points.length; i++) {
            for(int j = i+1; j < points.length; j++) {
                int source = i;
                int dest = j;
                int weight = Math.abs(points[source][0] - points[dest][0]) +
                             Math.abs(points[source][1] - points[dest][1]);

                edges.add(new int[]{source, dest, weight});                            
            }
        }   

        Collections.sort(edges, (a,b) -> Integer.compare(a[2], b[2]));
        
        int total = 0;
        int count = 0;

        DSU dsu = new DSU(points.length);

        for(int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];
            int w = edge[2];


            if(dsu.union(u,v)) {
                total = total + w;
                count++;
            }

            if(count == points.length - 1) {
                return total;
            }
        }

        return total;       
    }
}
