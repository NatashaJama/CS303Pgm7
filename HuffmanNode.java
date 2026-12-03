public class HuffmanNode implements Comparable<HuffmanNode> {

    public char character;
    public int frequency;
    public HuffmanNode left;
    public HuffmanNode right;
    public int smallestCharacter;

    // PRE: Receives a character and its frequency.
    // POST: Creates a new leaf node.
    public HuffmanNode(char character, int frequency) {
        this.character = character;
        this.frequency = frequency;
        this.left = null;
        this.right = null;
        this.smallestCharacter = character;
    }

    // PRE: Receives two Huffman nodes.
    // POST: Creates a parent node with both children.
    public HuffmanNode(HuffmanNode left, HuffmanNode right) {
        this.character = '\0';
        this.frequency = left.frequency + right.frequency;
        this.left = left;
        this.right = right;

        if (left.smallestCharacter < right.smallestCharacter) {
            smallestCharacter = left.smallestCharacter;
        } else {
            smallestCharacter = right.smallestCharacter;
        }
    }

    // PRE: Receives another Huffman node.
    // POST: Compares nodes by frequency.
    public int compareTo(HuffmanNode other) {
        if (frequency != other.frequency) {
            return frequency - other.frequency;
        }

        return smallestCharacter - other.smallestCharacter;
    }

    // PRE: None.
    // POST: Returns true if the node has no children.
    public boolean isLeaf() {
        return left == null && right == null;
    }
}