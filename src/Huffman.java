import java.util.*;

public class Huffman {

    HashMap<Character, Integer> freqCount;
    HashMap<Character,String> codes;
    PriorityQueue<HuffmanNode> nodes;
    HuffmanNode root;
    String originalString;
    String encodedString;

    public Huffman(){
        freqCount = new HashMap<>();
        codes = new HashMap<>();
        nodes = new PriorityQueue<>((a,b) -> Integer.compare(a.freq,b.freq));
        root = null;
        originalString = "";
        encodedString = "";
    }

    public void frequencyCount(String k){

        freqCount.clear();
        nodes.clear();

        for (char c: k.toCharArray()){
            if (!freqCount.containsKey(c)){
                freqCount.put(c,1);
            }else {
                freqCount.put(c,freqCount.get(c)+1);
            }
        }

        for (char c : freqCount.keySet()) {
            nodes.add(new HuffmanNode(c, freqCount.get(c)));
        }
    }

    public void buildHuffman(){

        if (nodes.isEmpty()){
            return;
        }

        while(nodes.size() > 1){
            HuffmanNode left = nodes.poll();
            HuffmanNode right = nodes.poll();

            HuffmanNode parent = new HuffmanNode(left.freq + right.freq, left, right);
            nodes.add(parent);
        }

        root = nodes.poll();
    }

    public void genCodes(){

        codes.clear();

        if (root == null){
            return;
        }

        if (root.left == null && root.right == null) {
            codes.put(root.c, "0");
            return;
        }

        genCodes(root, "");
    }

    public void genCodes(HuffmanNode node, String code){

        if (node == null){
            return;
        }

        if (node.left == null && node.right == null) {
            codes.put(node.c, code);
            return;
        }

        genCodes(node.left, code + "0");
        genCodes(node.right, code + "1");
    }

    public String encode(String k){

        originalString = k;

        if (k == null || k.length() == 0){
            return "";
        }

        frequencyCount(k);
        buildHuffman();
        genCodes();

        String encoded = "";

        for (char ch: k.toCharArray()){
            encoded += codes.get(ch);
        }

        encodedString = encoded;
        return encodedString;
    }

    public void printStats(){

        System.out.println("Stats for \"" + originalString + "\"");

        System.out.println("Frequencies:");
        for (char c : freqCount.keySet()) {
            if (c == ' ') {
                System.out.println("(space) : " + freqCount.get(c));
            } else {
                System.out.println(c + ": " + freqCount.get(c));
            }
        }

        System.out.println("Huffman Codes:");
        for (char c : codes.keySet()) {
            if (c == ' ') {
                System.out.println("(space): " + codes.get(c));
            } else {
                System.out.println(c + ": " + codes.get(c));
            }
        }

        System.out.println("Encoded:");
        System.out.println(encodedString);
    }
}