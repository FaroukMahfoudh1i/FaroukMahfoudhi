public class Node implements Comparable<Node> {

    String name;
    int g;      // coût réel depuis la source
    int h;      // heuristique
    int f;      // f = g + h
    Node parent;

    public Node(String name) {
        this.name   = name;
        this.g      = Integer.MAX_VALUE;
        this.h      = 0;
        this.f      = Integer.MAX_VALUE;
        this.parent = null;
    }

    public void setH(int h) {
        this.h = h;
        this.f = (this.g == Integer.MAX_VALUE) ? Integer.MAX_VALUE : this.g + this.h;
    }

    public void setG(int g) {
        this.g = g;
        this.f = this.g + this.h;
    }

    @Override
    public int compareTo(Node other) {
        return Integer.compare(this.f, other.f);
    }

    @Override
    public String toString() {
        return name + "(f=" + f + ")";
    }
}