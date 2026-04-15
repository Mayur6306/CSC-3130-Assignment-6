import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class EncodingSystem {

    private Huffman[] huffmanList;
    private String[] encodedTexts;

    public EncodingSystem(String[] texts) {

        this.encodedTexts = new String[texts.length];
        this.huffmanList = new Huffman[texts.length];

        for (int i = 0; i < texts.length; i++) {
            huffmanList[i] = new Huffman();
            encodedTexts[i] = huffmanList[i].encode(texts[i]);
        }
    }

    public String highestCode() {

        if (encodedTexts.length == 0) {
            return "";
        }

        String highest = encodedTexts[0];

        for (int i = 1; i < encodedTexts.length; i++) {
            if (encodedTexts[i].compareTo(highest) > 0) {
                highest = encodedTexts[i];
            }
        }

        return highest;
    }

    public String[] shuffleCodes() {

        ArrayList<String> list = new ArrayList<>(Arrays.asList(encodedTexts));
        Collections.shuffle(list);

        String[] shuffled = new String[list.size()];
        for (int i = 0; i < list.size(); i++) {
            shuffled[i] = list.get(i);
        }

        return shuffled;
    }

    public void printAllCodes() {

        for (String code : encodedTexts) {
            System.out.println(code);
        }
    }

    public void stats() {

        for (Huffman h : huffmanList) {
            h.printStats();
            System.out.println();
        }
    }

    public static void main(String[] args) {

        String[] texts = {"marcus fenix is a gear"};

        EncodingSystem system = new EncodingSystem(texts);

        System.out.println("Highest Code:");
        System.out.println(system.highestCode());

        System.out.println("Shuffled Codes:");
        System.out.println(Arrays.toString(system.shuffleCodes()));

        System.out.println("All Codes:");
        system.printAllCodes();

        System.out.println();
        system.stats();


    }
}
