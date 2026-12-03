import java.util.*;
class Solution {
    public ArrayList<Integer> dijkstra(ArrayList<ArrayList<ArrayList<Integer>>> adj,
                                       int src) {

        int V = adj.size();

   ArrayList<Integer> dist = new ArrayList<>(
         Collections.nCopies(V, Integer.MAX_VALUE)
     );

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[1], b[1])
        );

        dist.set(src, 0);
        pq.add(new int[]{src, 0});

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();

            int node = curr[0];
            int distance = curr[1];

            if (distance >dist.get(node)) {
                continue;
            }

            for (ArrayList<Integer> neighbor : adj.get(node)) {

                int adjNode = neighbor.get(0);
                int weight = neighbor.get(1);

                if (distance + weight < dist.get(adjNode)) {

                     dist.set(adjNode, distance + weight);

                    pq.add(new int[]{adjNode, dist.get(adjNode)});
                }
            }
        }


        return dist;
    }
}