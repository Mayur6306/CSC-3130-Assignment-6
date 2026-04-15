import java.util.*;

public class BRTree {

    // true = Black
    // false = Red

    BRNode root;

    public BRTree() {
        root = null;
    }

    public BRNode getGrandparent(BRNode node) {
        if (node != null && node.parent != null) {
            return node.parent.parent;
        }
        return null;
    }

    public BRNode getUncle(BRNode node) {
        BRNode grandparent = getGrandparent(node);

        if (grandparent == null) {
            return null;
        }

        if (node.parent == grandparent.left) {
            return grandparent.right;
        } else {
            return grandparent.left;
        }
    }

    public void rotateLeft(BRNode node) {
        BRNode rightLeftChild = node.right.left;

        if (node.parent != null) {
            replaceChild(node.parent, node, node.right);
        } else {
            root = node.right;
            root.parent = null;
        }

        setChild(node.right, "left", node);
        setChild(node, "right", rightLeftChild);
    }

    public void rotateRight(BRNode node) {
        BRNode leftRightChild = node.left.right;

        if (node.parent != null) {
            replaceChild(node.parent, node, node.left);
        } else {
            root = node.left;
            root.parent = null;
        }

        setChild(node.left, "right", node);
        setChild(node, "left", leftRightChild);
    }

    public void setChild(BRNode parent, String whichChild, BRNode child) {
        if (whichChild.equals("left")) {
            parent.left = child;
        } else if (whichChild.equals("right")) {
            parent.right = child;
        }

        if (child != null) {
            child.parent = parent;
        }
    }

    public void replaceChild(BRNode parent, BRNode currentChild, BRNode newChild) {
        if (parent.left == currentChild) {
            setChild(parent, "left", newChild);
        } else if (parent.right == currentChild) {
            setChild(parent, "right", newChild);
        }
    }

    public void balance(BRNode node) {
        if (node.parent == null) {
            node.color = true; // black
            return;
        }

        if (node.parent.color == true) { // parent is black
            return;
        }

        BRNode parent = node.parent;
        BRNode grandparent = getGrandparent(node);
        BRNode uncle = getUncle(node);

        if (grandparent == null) {
            return;
        }

        if (uncle != null && uncle.color == false) { // uncle is red
            parent.color = true;       // black
            uncle.color = true;        // black
            grandparent.color = false; // red
            balance(grandparent);
            return;
        }

        if (node == parent.right && parent == grandparent.left) {
            rotateLeft(parent);
            node = parent;
            parent = node.parent;
        } else if (node == parent.left && parent == grandparent.right) {
            rotateRight(parent);
            node = parent;
            parent = node.parent;
        }

        parent.color = true;        // black
        grandparent.color = false;  // red

        if (node == parent.left) {
            rotateRight(grandparent);
        } else {
            rotateLeft(grandparent);
        }
    }

    public void add(int value) {
        BRNode node = new BRNode(value);

        if (root == null) {
            root = node;
            root.color = true; // black
            return;
        }

        BRNode current = root;
        while (current != null) {
            if (value < current.val) {
                if (current.left == null) {
                    setChild(current, "left", node);
                    break;
                }
                current = current.left;
            } else if (value > current.val) {
                if (current.right == null) {
                    setChild(current, "right", node);
                    break;
                }
                current = current.right;
            } else {
                return;
            }
        }

        balance(node);
    }

    public void inRange(int a, int b) {
        ArrayList<Integer> keep = new ArrayList<>();
        outsideRange(root, a, b, keep);

        root = null;

        for (int value : keep) {
            add(value);
        }
    }

    private void outsideRange(BRNode node, int a, int b, ArrayList<Integer> keep) {
        if (node == null) {
            return;
        }

        outsideRange(node.left, a, b, keep);

        if (node.val < a || node.val > b) {
            keep.add(node.val);
        }

        outsideRange(node.right, a, b, keep);
    }

    public void printInOrder() {
        ArrayList<Integer> result = new ArrayList<>();
        inOrder(root, result);
        System.out.println(result);
    }

    private void inOrder(BRNode node, ArrayList<Integer> result) {
        if (node == null) {
            return;
        }

        inOrder(node.left, result);
        result.add(node.val);
        inOrder(node.right, result);
    }

    public static void main(String[] args) {
        BRTree tree = new BRTree();

        int[] values = {10, 19, 20, 30, 42, 55, 77};
        for (int value : values) {
            tree.add(value);
        }

        tree.inRange(15, 20);
        tree.printInOrder();
    }
}