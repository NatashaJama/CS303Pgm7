public class HuffmanTree {

    private HuffmanNode root;
    private int[] frequencies;
    private String[] codes;

    // PRE: Receives the original text.
    // POST: Builds the Huffman tree and assigns codes.
    public HuffmanTree(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null.");
        }

        frequencies = new int[256];
        codes = new String[256];

        countCharacters(text);
        buildTree();
        assignCode(root, "");
    }

    // PRE: Receives a string.
    // POST: Counts how many times each character appears.
    private void countCharacters(String text) {

        for (int i = 0; i < text.length(); i++) {

            char character = text.charAt(i);

            if (character >= 256) {
                throw new IllegalArgumentException(
                    "Only ASCII characters are supported.");
            }

            frequencies[character]++;
        }
    }

    // PRE: Character frequencies have been counted.
    // POST: Builds the Huffman tree using a minimum priority queue.
    private void buildTree() {

        MyPriorityQueue<HuffmanNode> queue =
            new MyPriorityQueue<HuffmanNode>();

        for (int i = 0; i < frequencies.length; i++) {

            if (frequencies[i] > 0) {

                HuffmanNode node =
                    new HuffmanNode((char) i, frequencies[i]);

                queue.enqueue(node);
            }
        }

        if (queue.isEmpty()) {
            root = null;
            return;
        }

        while (!queue.isEmpty()) {

            HuffmanNode first = queue.dequeue();

            if (queue.isEmpty()) {
                root = first;
                break;
            }

            HuffmanNode second = queue.dequeue();

            HuffmanNode parent =
                new HuffmanNode(first, second);

            queue.enqueue(parent);
        }
    }

    // PRE: Receives a tree node and its current binary code.
    // POST: Assigns a binary code to every character.
    private void assignCode(HuffmanNode node, String code) {

        if (node == null) {
            return;
        }

        if (node.isLeaf()) {

            if (code.length() == 0) {
                codes[node.character] = "0";
            } else {
                codes[node.character] = code;
            }

            return;
        }

        assignCode(node.left, code + "0");

        assignCode(node.right, code + "1");
    }

    // PRE: Receives text containing characters in the tree.
    // POST: Returns the encoded binary string.
    public String encode(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null.");
        }

        String result = "";

        for (int i = 0; i < text.length(); i++) {

            char character = text.charAt(i);

            if (character >= 256 || codes[character] == null) {
                throw new IllegalArgumentException(
                    "Character not found in Huffman tree.");
            }

            result = result + codes[character];
        }

        return result;
    }

    // PRE: Receives a binary string containing 0s and 1s.
    // POST: Returns the original decoded text.
    public String decode(String binary) {
        if (binary == null) {
            throw new IllegalArgumentException("Binary string cannot be null.");
        }

        if (root == null) {

            if (binary.length() == 0) {
                return "";
            }

            throw new IllegalArgumentException("Tree is empty.");
        }

        String result = "";

        HuffmanNode current = root;

        // Handles a tree containing only one character.
        if (root.isLeaf()) {

            for (int i = 0; i < binary.length(); i++) {

                if (binary.charAt(i) != '0') {
                    throw new IllegalArgumentException("Invalid code.");
                }

                result = result + root.character;
            }

            return result;
        }

        // Read each bit and move through the tree.
        for (int i = 0; i < binary.length(); i++) {

            char bit = binary.charAt(i);

            if (bit == '0') {
                current = current.left;
            } else if (bit == '1') {
                current = current.right;
            } else {
                throw new IllegalArgumentException(
                    "Binary string must contain only 0 and 1.");
            }

            if (current == null) {
                throw new IllegalArgumentException("Invalid binary code.");
            }

            // When we reach a leaf, we found one character.
            if (current.isLeaf()) {

                result = result + current.character;

                // Start again at the root for the next character.
                current = root;
            }
        }

        if (current != root) {
            throw new IllegalArgumentException(
                "Incomplete binary character code.");
        }

        return result;
    }

    // PRE: Tree has been built and codes assigned.
    // POST: Prints the frequency table.
    public void printFrequencyTable() {

        System.out.printf("%-12s %-12s %-12s %-12s%n",
            "ASCII Code", "Character", "Frequency", "Code");

        for (int i = 0; i < frequencies.length; i++) {

            if (frequencies[i] > 0) {

                String character;

                if (i == ' ') {
                    character = "[space]";
                } else {
                    character = Character.toString((char) i);
                }

                System.out.printf("%-12d %-12s %-12d %-12s%n",
                    i, character, frequencies[i], codes[i]);
            }
        }
    }
}