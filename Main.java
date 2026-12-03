public class Main {

    public static void main(String[] args) {
        System.out.println("WELCOME TO HUFFMAN TREE TESTING\n");

        String[] encodeStrings = new String[]{
            "this is it",
            "happy hip hop",
            "this is an example for huffman encoding"
        };

        for (int i = 0; i < encodeStrings.length; i++) {

            System.out.println("------------------------------------");
            System.out.println("TEST " + (i + 1));

            String text = encodeStrings[i];

            HuffmanTree tree = new HuffmanTree(text);

            System.out.println("Original String: " + text);

            String encoded = tree.encode(text);
            System.out.println("Encoded String: " + encoded);

            try {
                String decoded = tree.decode(encoded);
                System.out.println("Decoded String: " + decoded);
            } catch (IllegalArgumentException e) {
                System.out.println("Decode Error: " + e.getMessage());
            }

            System.out.println("\nFrequency Table:");
            tree.printFrequencyTable();

            System.out.println();
        }
    }
}