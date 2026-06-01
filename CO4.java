import java.util.*;

public class CO4 {

    static class Edge {
        String to;
        int weight;

        Edge(String to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    static Map<String, List<Edge>> graph = new HashMap<>();

    static void addEdge(String u, String v, int w) {
        graph.putIfAbsent(u, new ArrayList<>());
        graph.putIfAbsent(v, new ArrayList<>());

        graph.get(u).add(new Edge(v, w));
        graph.get(v).add(new Edge(u, w));
    }

    public static void main(String[] args) {

        // Delhi NCR Road Network

        addEdge("CP", "KAR", 15);
        addEdge("CP", "SAK", 12);
        addEdge("CP", "DWA", 18);

        addEdge("KAR", "GZB", 22);

        addEdge("SAK", "NOI", 16);
        addEdge("SAK", "GUR", 20);

        addEdge("DWA", "GUR", 14);

        addEdge("GZB", "NOI", 10);
        addEdge("GZB", "GNW", 30);

        addEdge("NOI", "GNW", 13);

        addEdge("GUR", "GNW", 25);

        // Forward Search from CP
        Map<String, Integer> forwardDist = new HashMap<>();

        // Backward Search from GNW
        Map<String, Integer> backwardDist = new HashMap<>();

        for (String node : graph.keySet()) {
            forwardDist.put(node, Integer.MAX_VALUE);
            backwardDist.put(node, Integer.MAX_VALUE);
        }

        forwardDist.put("CP", 0);
        backwardDist.put("GNW", 0);

        PriorityQueue<String> forwardPQ =
                new PriorityQueue<>(Comparator.comparingInt(forwardDist::get));

        PriorityQueue<String> backwardPQ =
                new PriorityQueue<>(Comparator.comparingInt(backwardDist::get));

        forwardPQ.add("CP");
        backwardPQ.add("GNW");

        Set<String> forwardVisited = new HashSet<>();
        Set<String> backwardVisited = new HashSet<>();

        String meetingPoint = null;

        while (!forwardPQ.isEmpty() && !backwardPQ.isEmpty()) {

            // Forward Step
            String currentForward = forwardPQ.poll();
            forwardVisited.add(currentForward);

            if (backwardVisited.contains(currentForward)) {
                meetingPoint = currentForward;
                break;
            }

            for (Edge edge : graph.get(currentForward)) {

                int newDist =
                        forwardDist.get(currentForward) + edge.weight;

                if (newDist < forwardDist.get(edge.to)) {

                    forwardDist.put(edge.to, newDist);

                    forwardPQ.remove(edge.to);
                    forwardPQ.add(edge.to);
                }
            }

            // Backward Step
            String currentBackward = backwardPQ.poll();
            backwardVisited.add(currentBackward);

            if (forwardVisited.contains(currentBackward)) {
                meetingPoint = currentBackward;
                break;
            }

            for (Edge edge : graph.get(currentBackward)) {

                int newDist =
                        backwardDist.get(currentBackward) + edge.weight;

                if (newDist < backwardDist.get(edge.to)) {

                    backwardDist.put(edge.to, newDist);

                    backwardPQ.remove(edge.to);
                    backwardPQ.add(edge.to);
                }
            }
        }

        System.out.println("DELHI-NCR ROAD ROUTING");
        System.out.println("======================\n");

        System.out.println("Source      : CP");
        System.out.println("Destination : GNW");

        System.out.println("\nForward Search Started From CP");
        System.out.println("Backward Search Started From GNW");

        System.out.println("\nMeeting Point : " + meetingPoint);

        int shortestDistance =
                forwardDist.get(meetingPoint)
                        + backwardDist.get(meetingPoint);

        System.out.println("\nShortest Distance = "
                + shortestDistance + " Minutes");

        System.out.println("\nExpected Shortest Path:");
        System.out.println("CP -> SAK -> NOI -> GNW");

        System.out.println("\nAlgorithm Used : Bidirectional Dijkstra");

        System.out.println("\nTime Complexity:");
        System.out.println("O((V + E) log V)");
    }
}