public class BRNode {

    // true = Black
    // false = Red

    int val;
    BRNode right;
    BRNode left;
    BRNode parent;
    boolean color;

    public BRNode(int val) {
        this.val = val;
        color = false;
        right = null;
        left = null;
        parent = null;
    }
}