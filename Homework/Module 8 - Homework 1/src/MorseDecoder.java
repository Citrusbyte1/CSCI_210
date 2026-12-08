import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.StringTokenizer;

/**
 * <h2>MorseDecoder.java - Decodes and encodes Morse code using a BinaryTree.</h2>
 *
 * <p><b>Problem Statement:</b> Morse code stores each letter as a series of
 *    dots and dashes. Build a BinaryTree of the letters from a file, where a
 *    dot means "go left" and a dash means "go right", then use the tree to
 *    decode a message written in Morse code. For extra credit, use the tree
 *    to encode the message as well.</p>
 *
 * <p><b>Algorithm:</b></p>
 * <ol>
 *   <li>Read MorseCode.txt into a <code>BinaryTree&lt;String&gt;</code> with the
 *       tree's <code>readBinaryTree</code> method.</li>
 *   <li>Decode the message "The quick brown fox jumps over the lazy dog",
 *       which was written out by hand in Morse code. In the coded message, a
 *       space separates the letters of a word, and a slash (with a space on
 *       each side) separates the words.
 *     <ul>
 *       <li>Take the coded message one token at a time.</li>
 *       <li>A slash is the end of a word, so add a space to the decoded message.</li>
 *       <li>Anything else is the code for one letter. Ask the tree for that
 *           letter with its <code>decode</code> method, which starts at the root
 *           and moves left for each dot and right for each dash, and add the
 *           letter to the decoded message.</li>
 *     </ul>
 *   </li>
 *   <li>Extra credit: have the tree encode the original message with its
 *       <code>encode</code> method (which searches the tree for each letter
 *       with a preorder traversal, building the dots and dashes on the way
 *       down), then decode the result back into the original message.</li>
 * </ol>
 *
 * @author Brian Nguyen
 * @version Module 8, Homework 8
 */
public class MorseDecoder {

    public static void main(String[] args) {

        // Build the Morse code tree from the file. (When using IntelliJ, the
        // file goes in the project's top folder, not in the src folder.)
        BinaryTree<String> morseTree;
        // ADAPTED from Project2.java (the soccer lab): the same pattern of opening a
        // file with a Scanner inside a try/catch of FileNotFoundException that prints
        // a message and stops
        try {
            Scanner file = new Scanner(new File("MorseCode.txt"));
            morseTree = BinaryTree.readBinaryTree(file);    // <-- if your BinaryTree's readBinaryTree is called differently, change this line
            file.close();
        } catch (FileNotFoundException e) {
            IO.println("Unable to open MorseCode.txt: " + e.getMessage());
            return;
        }

        // The message, and the same message written out by hand in Morse code
        // (a space between letters, and a slash between words)
        String original = "The quick brown fox jumps over the lazy dog";
        String handEncoded = "- .... . / --.- ..- .. -.-. -.- / -... .-. --- .-- -. / "
                           + "..-. --- -..- / .--- ..- -- .--. ... / --- ...- . .-. / "
                           + "- .... . / .-.. .- --.. -.-- / -.. --- --.";

        // Decode the hand-encoded message using the tree
        IO.println("Original message:    " + original);
        IO.println("Hand-encoded:        " + handEncoded);
        IO.println("Decoded by the tree: " + decodeMessage(morseTree, handEncoded));
        IO.println();

        // Extra credit: encode the original message using the tree, then decode it again
        String encoded = morseTree.encode(original);
        IO.println("Encoded by the tree: " + encoded);
        IO.println("Decoded again:       " + decodeMessage(morseTree, encoded));
    }

    // Decodes a message written in Morse code (letters separated by spaces,
    // words separated by slashes) into ordinary text
    private static String decodeMessage(BinaryTree<String> tree, String coded) {

        String message = "";

        // A StringTokenizer splits on spaces by default, so each token is
        // either the code for one letter, or a slash between two words
        // ADAPTED from PoemTree.java (Lab 8): the same hasMoreTokens/nextToken loop
        StringTokenizer tokens = new StringTokenizer(coded);
        while (tokens.hasMoreTokens()) {
            String token = tokens.nextToken();

            if (token.equals("/")) {
                message = message + " ";                    // end of a word
            } else {
                String letter = tree.decode(token);         // walk the tree: dot = left, dash = right
                message = message + (letter == null ? "?" : letter);   // "?" if the tree has no such code
            }
        }

        return message;
    }
}
