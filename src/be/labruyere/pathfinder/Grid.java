package be.labruyere.pathfinder;

import java.util.ArrayList;
import java.util.Random;

public class Grid {
    private int width;
    private int height;
    private ArrayList<Node> nodes;

    public ArrayList<Node> getNodes() {
        return nodes;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Node getNode(int x, int y) {
        if (x < 0 || y < 0 || x >= width || y >= height) {
            return null;
        }

        return nodes.get((x * height) + y);
    }

    public void setNode(int x, int y, Node node) {
        if (x < 0 || y < 0 || x >= width || y >= height) {
            return;
        }

        nodes.set((x * height) + y, node);
    }

    public Grid(int width, int height) {
        final Random random = new Random();

        this.width = width;
        this.height = height;
        this.nodes = new ArrayList<>();

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                nodes.add(new Node(x, y));
            }
        }
    }
}
