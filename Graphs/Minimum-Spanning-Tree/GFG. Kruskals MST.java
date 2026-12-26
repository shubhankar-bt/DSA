import java.util.Arrays;

class DSU {
  int parent[];
  int rank[];

  public DSU(int n) {
    parent = new int[n];
    rank = new int[n];

    for (int i = 0; i < n; i++) {
      parent[i] = i;
      rank[i] = 0;
    }
  }

  public int find(int n) {
    if (parent[n] == n) {
      return n;
    }

    return parent[n] = find(parent[n]);
  }

  public boolean unionSet(int u, int v) {

    int pu = find(u);
    int pv = find(v);

    if (pu == pv)
      return false;

    if (rank[pu] > rank[pv]) {
      parent[pv] = pu;
    } else if (rank[pu] < rank[pv]) {
      parent[pu] = pv;
    } else if (rank[pu] == rank[pv]) {
      parent[pv] = pu;
      rank[pu]++;
    }

    return true;
  }
}

class Solution {
  static int kruskalsMST(int V, int[][] edges) {
    // code here
    DSU dsu = new DSU(V);
    Arrays.sort(edges, (a, b) -> Integer.compare(a[2], b[2]));

    int ans = 0;
    int count = 0;

    for (int[] edge : edges) {

      int u = edge[0];
      int v = edge[1];
      int weight = edge[2];

      if(!dsu.unionSet(u, v)) {
          continue;
      }

      ans = weight + ans;
      count++;

      if(count == V-1) break;
    }

    return ans;
  }
}
