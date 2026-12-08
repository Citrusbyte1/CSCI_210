import java.util.StringTokenizer;

/**
 * <h2>PoemTree.java - Builds a BinaryTree from a poem's words.</h2>
 * <p><b>Description:</b></p>
 * <p style="margin-left: 30px;">
 *   Splits a short poem into words with  StringTokenizer, then adds
 *   each word to a BinaryTree of Strings, then displays the size, the
 *   height, and the contents of the tree.</p>
 * @author Brian Nguyen
 * @version Lab 8, Project 1
 */

public class PoemTree{

    public static void main(String[] args) {
        String poem = "Autumn leaves drift down while quiet rivers carry "
                    + "small golden boats toward distant misty harbors "
                    + "where lanterns glow";

        StringTokenizer tokenizer = new StringTokenizer(poem);

        // Make and empty tree of Strings
        BinaryTree<String> tree = new BinaryTree<>();

        while (tokenizer.hasMoreTokens()) {
           tree.add(tokenizer.nextToken());
        }

        IO.println("Number of nodes in the tree (size): " + tree.size());
        IO.println("Height of the tree:                 " + tree.height());
        IO.println();
        IO.println("Contents of the tree:");
        IO.println(tree.toString());
    }
}