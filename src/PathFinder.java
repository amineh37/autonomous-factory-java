import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.jgrapht.Graph;
import org.jgrapht.GraphPath;
import org.jgrapht.alg.shortestpath.DijkstraShortestPath;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.graph.SimpleGraph;

public class PathFinder implements FactoryPathFinder, Serializable {

    private static final long serialVersionUID = 202405261212L;

    private Graph<Position, DefaultEdge> graph;
    private Map<String, Position> positionsMap;
    private Factory factory;

    private static int POINTSTEP = 20;

    public PathFinder(Factory factory) {
        this.factory = factory;
        this.graph = new SimpleGraph<>(DefaultEdge.class);

        int width = factory.getWidth();
        int height = factory.getHeight();

        for (int x = 0; x < width; x += POINTSTEP) {
            for (int y = 0; y < height; y += POINTSTEP) {
                Position current = new Position(x, y);

                // Skip if blocked
                if (factory.isBlocked(current)) continue;

                graph.addVertex(current);

                for (Position neighbor : getAdjacentPositions(current)) {
                    if (factory.isBlocked(neighbor)) continue;

                    graph.addVertex(neighbor);
                    graph.addEdge(current, neighbor);
                }
            }
        }
    }
    
    private List<Position> getAdjacentPositions(Position pos) {
        List<Position> neighbors = new ArrayList<>();
        int x = pos.getX();
        int y = pos.getY();

        neighbors.add(new Position(x + POINTSTEP, y));
        neighbors.add(new Position(x - POINTSTEP, y));
        neighbors.add(new Position(x, y + POINTSTEP));
        neighbors.add(new Position(x, y - POINTSTEP));

        return neighbors;
    }


    
    private double distance(Position p1, Position p2) {
        int dx = p1.getX() - p2.getX();
        int dy = p1.getY() - p2.getY();
        return Math.sqrt(dx*dx + dy*dy);
    }
    
    public void addTemporaryStartVertex(Position startPos) {
        if (!graph.containsVertex(startPos)) {
            graph.addVertex(startPos);
            // Connect startPos to nearby vertices in the graph (e.g., within some threshold distance)
            for (Position vertex : graph.vertexSet()) {
                if (!vertex.equals(startPos)) {
                    double dist = distance(startPos, vertex);
                    if (dist <= 50) { // Example threshold; tweak as needed
                        graph.addEdge(startPos, vertex);
                        graph.addEdge(vertex, startPos);  // if graph is undirected
                    }
                }
            }
        }
    }

    public void removeTemporaryVertex(Position pos) {
        if (graph.containsVertex(pos)) {
            graph.removeVertex(pos);
        }
    }


    @Override
    public ArrayList<Position> findPath(Component source, Component target) {
    	Position start = source.getPosition();
    	Position goal = target.getPosition();
        if (!graph.containsVertex(start)) {
            throw new IllegalArgumentException("No such vertex in graph: " + start);
        }
        if (!graph.containsVertex(goal)) {
            throw new IllegalArgumentException("No such vertex in graph: " + goal);
        }

        DijkstraShortestPath<Position, DefaultEdge> dijkstra = new DijkstraShortestPath<>(graph);
        GraphPath<Position, DefaultEdge> path = dijkstra.getPath(start, goal);

        if (path == null) return new ArrayList<>();
        return new ArrayList<>(path.getVertexList());
    }
    
    public Position getClosestVertex(Position position) {
        Position closest = null;
        double minDistance = Double.MAX_VALUE;

        for (Position vertex : graph.vertexSet()) {
            double dx = vertex.getX() - position.getX();
            double dy = vertex.getY() - position.getY();
            double distance = Math.sqrt(dx * dx + dy * dy);

            if (distance < minDistance) {
                minDistance = distance;
                closest = vertex;
            }
        }

        return closest;
    }

}
