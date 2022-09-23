package be.labruyere.pathfinder;

public class Node {
    private int x;
    private int y;
    private int g;
    private int h;
    private boolean blocked;
    private Node connection;

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    int getG() {
        return g;
    }

    int getH() {
        return h;
    }

    int getF() {
        return g + h;
    }

    Node getConnection() {
        return connection;
    }

    public boolean isBlocked() {
        return blocked;
    }

    void setG(int g) {
        this.g = g;
    }

    void setH(int h) {
        this.h = h;
    }

    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }

    void setConnection(Node connection) {
        this.connection = connection;
    }

    public Node(int x, int y) {
        this.x = x;
        this.y = y;
    }
}
