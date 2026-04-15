public class HuffmanNode {

    char c;
    int freq;
    HuffmanNode left;
    HuffmanNode right;

    public HuffmanNode(char c, int freq){
        this.c = c;
        this.freq = freq;
    }

    public HuffmanNode(int freq, HuffmanNode left, HuffmanNode right) {
        this.c = '\0';
        this.freq = freq;
        this.left = left;
        this.right = right;
    }

}
