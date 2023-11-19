package be.labruyere.pathfinder;

import java.util.ArrayList;

public class PathFinder {
    private static int distance(Node node1, Node node2) {
        float x = node1.getX() - node2.getX();
        float y = node1.getY() - node2.getY();

        return (int)Math.sqrt((x * x) + (y * y));
    }

    private static Node[] getNeighbours(Grid grid, Node node) {
        Node[] result = new Node[4];
        result[0] = grid.getNode(node.getX(), node.getY() - 1);
        result[1] = grid.getNode(node.getX() + 1, node.getY());
        result[2] = grid.getNode(node.getX(), node.getY() + 1);
        result[3] = grid.getNode(node.getX() - 1, node.getY());

        return result;
    }

    public static Node[] findPath(Grid grid, int x1, int y1, int x2, int y2) {
        var nodeStart = grid.getNode(x1, y1);
        var nodeEnd = grid.getNode(x2, y2);

        if (nodeStart == null || nodeEnd == null) {
            return null;
        }

        return findPath(grid, nodeStart, nodeEnd);
    }

    public static Node[] findPath(Grid grid, Node startNode, Node endNode) {
        ArrayList<Node> toSearch = new ArrayList<>();
        ArrayList<Node> processed = new ArrayList<>();

        toSearch.add(startNode);

        while (!toSearch.isEmpty()) {
            Node current = toSearch.get(0);

            for (Node other : toSearch) {
                if (other.getF() < current.getF() || other.getF() == current.getF() && other.getH() < current.getH()) {
                    current = other;
                }
            }

            processed.add(current);
            toSearch.remove(current);

            if (current == endNode) {
                ArrayList<Node> path = new ArrayList<>();
                Node pathNode = endNode;

                while (pathNode != startNode && pathNode != null) {
                    path.add(pathNode);
                    pathNode = pathNode.getConnection();
                }

                ArrayList<Node> result = new ArrayList<>();
                result.add(startNode);

                for (int i=path.size() - 1; i>0; i--) {
                    result.add(path.get(i));
                }

                // Add the end node as well
                result.add(endNode);

                return result.toArray(Node[]::new);
            }

            for (Node neighbor : getNeighbours(grid, current)) {
                boolean isInSearch = toSearch.contains(neighbor);

                if (neighbor == null || neighbor.isBlocked() || processed.contains(neighbor)) {
                    continue;
                }

                int costToNeighbor = current.getG() + distance(current, neighbor);

                if (!isInSearch || costToNeighbor < neighbor.getG()) {
                    neighbor.setG(costToNeighbor);
                    neighbor.setConnection(current);

                    if (!isInSearch) {
                        neighbor.setH(distance(neighbor, endNode));
                        toSearch.add(neighbor);
                    }
                }
            }
        }

        return null;
    }
}
