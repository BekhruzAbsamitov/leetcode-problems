package graphs;

import java.util.*;

public class PathWithMaximumProbability {

    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
        List<List<State>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];
            double p = succProb[i];

            adj.get(v).add(new State(u, p));
            adj.get(u).add(new State(v, p));
        }

        double[] best = new double[n];
        best[start_node] = 1.0;

        PriorityQueue<State> pq = new PriorityQueue<>((a, b) -> Double.compare(b.prob, a.prob));
        pq.offer(new State(start_node, 1.0));

        while (!pq.isEmpty()) {
            State curr = pq.poll();
            int node = curr.node;
            double prob = curr.prob;

            if (prob < best[node])
                continue;

            if (node == end_node) {
                return prob;
            }

            for (State edge : adj.get(node)) {
                int next = edge.node;
                double nextProb = edge.prob * prob;

                if (nextProb > best[next]) {
                    best[next] = nextProb;
                    pq.offer(new State(next, nextProb));
                }
            }
        }
        return 0.0;
    }

    class State {
        int node;
        double prob;

        State(int node, double prob) {
            this.node = node;
            this.prob = prob;
        }
    }
}
