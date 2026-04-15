public class Encrypted {

    public static boolean findElement(int[] bt, int t) {

        if (bt == null || bt.length == 0) {
            return false;
        }

        return findElement(bt, 0, 1, t);
    }

    public static boolean findElement(int[] bt, int index, int currentValue, int t) {

        if (index >= bt.length) {
            return false;
        } else if (bt[index] == -1) {
            return false;
        } else if (currentValue == t) {
            return true;
        }

        return findElement(bt, 2 * index + 1, 3 * currentValue + 1, t) || findElement(bt, 2 * index + 2, 2 * currentValue + 5, t);
    }

    public static void main(String[] args) {

        int[] bt = {-2, -2, -1, -2, -1};

        System.out.println(findElement(bt, 1)); // true
        System.out.println(findElement(bt, 4)); // true
        System.out.println(findElement(bt, 13)); // true
        System.out.println(findElement(bt, 7)); // false
    }
}
