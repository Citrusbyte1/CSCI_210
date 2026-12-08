import java.util.ArrayList;
import java.util.Scanner;

/**
 * </h2>BinaryTree.java - Starting point for a Binary Tree class.</h2>
 * <p><b>Description:</b> Full description of BinaryTree class (from textbook) converted to
 *    a generic class.  (Note: excludes contains and remove)</p>
 * <p><b>Public Wrapper methods</b></p>
 * <ul>
 *   <li>constructor()</li>
 *   <li>boolean search(value)            - not a recursive version</li>
 *   <li>boolean add(value)               - calls recursive version</li>
 *   <li>E delete(value)                  - calls recursive version</li>
 *   <li>void showPreorder()              - calls recursive version</li>
 *   <li>void showInorder()               - calls recursive version</li>
 *   <li>void showPostorder()             - calls recursive version</li>
 *   <li>ArrayList<E> toList()            - cheap replacement for an iterator</li>
 *   <li>void showTree()                  - calls recursive version</li>
 *   <li>readBinaryTree(Scanner)          - load a Binary Tree from a list of nodes in preorder from a file
 *   <li>String decode(code)              - HOMEWORK 8: returns the letter for a string of dots and dashes</li>
 *   <li>String encode(message)           - HOMEWORK 8 (extra credit): returns the Morse code for a message</li>
 *   <li>int size()                       - LAB 8: returns the number of nodes in the tree</li>
 *   <li>int height()                     - LAB 8: returns the height of the tree, counted in edges</li>
 * </ul>
 * <p><b>Helper methods</b> (private unless otherwise specified)</p>
 * <ul>
 *   <li>add(Node *, value)               - recursive method to add a node</li>
 *   <li>delete(Node *, value)            - recursive method to remove a node</li>
 *   <li>searchNode(value)                - non-recursive method (public)</li>
 *   <li>displayPreorder(Node *)          - displays the subtree in preorder sequence</li>
 *   <li>displayInorder(Node *)           - displays the subtree in inorder sequence</li>
 *   <li>displayPostorder(Node *)         - displays the subtree in postorder sequence</li>
 *   <li>makeDisplayList(Node *)          - recursive method to build an ArrayList of Strings</li>
 *   <li>addVerticalBarsAndPrint</li>     - refines the output from makeDisplayList and prints</li>
 *   <li>toList()                         - builds an ArrayList of values in the tree</li>
 *   <li>findCode(Node *, letter, code)   - HOMEWORK 8 (extra credit): preorder search that builds the dots and dashes for a letter</li>
 *   <li>int size(Node *)                 - LAB 8: recursive helper for size(), starting at any node</li>
 *   <li>int height(Node *)               - LAB 8: recursive helper for height(), starting at any node</li>
 * </ul>
 * @author Chris Merrill, with changes by Brian Nguyen
 * @version Lab 8, Project 1 and Module 8, Homework 8
 */

public class BinaryTree<E extends Comparable<E>> {

    private TreeNode<E> root;          // The top node in the tree
    private boolean addResult;         // Return value from add method
    private E deleteReturn;            // Return value from public delete

    /**
     * Constructor just initializes root to null
     */
    public BinaryTree() {                         // Constructor
        root = null;
    }

    /**
     * Constructor which takes a data element and two subtrees for left and right
     */
    public BinaryTree(E data, BinaryTree<E> leftTree, BinaryTree<E> rightTree) {
        root = new TreeNode<>(data);
        root.left = (leftTree == null) ? null : leftTree.root;
        root.right = (rightTree == null) ? null : rightTree.root;
    }

    /** Wrapper method to add a node to this tree
     * @param item Adds the item to this tree maintaining search tree ability
     * @return true if item was inserted successfully
     */
    public boolean add(E item) {
        root = add(root, item);
        return addResult;
    }

    /** Recursive add method.
     * @param tree The local root of the subtree
     * @param toAdd The object to be inserted
     * @return The new local root that now contains the inserted item
     */
    private TreeNode<E> add(TreeNode<E> tree, E toAdd) {
        if (tree == null) {
            // item is not in the tree, make this the new root.
            addResult = true;
            return new TreeNode<>(toAdd);
        } else if (toAdd.compareTo(tree.data) == 0) {
            // item is already in the list, reject
            addResult = false;
            return tree;
        } else if (toAdd.compareTo(tree.data) < 0) {
            // item goes on left subtree
            tree.left = add(tree.left, toAdd);
            return tree;
        } else {
            // item goes on right subtree
            tree.right = add(tree.right, toAdd);
            return tree;
        }
    }

    /**
     * Wrapper class to display this tree in Inorder.
     */
    public void showInorder() {
        if (root == null) {
            IO.print("(none)");
        } else {
            displayInorder(root);
        }
        IO.println();
    }

    //***************************************************
    // Displays the values sorted in inorder sequence.  *
    //***************************************************
    private void displayInorder(TreeNode<E> tree) {
        if (tree != null)    {
            displayInorder(tree.left);
            IO.print(tree.data + " ");
            displayInorder(tree.right);
        }
    }

    /*
     * Wrapper class to display this tree in Preorder
     */
    public void showPreorder() {
        if (root == null) {
            IO.print("(none");
        } else {
            displayPreorder(root);
        }
        IO.println();
    }

    //****************************************************
    // Displays the values sorted in preorder sequence.  *
    //****************************************************
    private void displayPreorder(TreeNode<E> tree) {
        if (tree != null) {
            IO.print(tree.data + " ");
            displayPreorder(tree.left);
            displayPreorder(tree.right);
        }
    }

    /*
     * Wrapper class to display this tree in Postorder
     */
    public void showPostorder() {
        if (root == null) {
            IO.print("(none)");
        } else {
            displayPostorder(root);
        }
        IO.println();
    }

    //****************************************************
    // Displays the values sorted in postorder sequence. *
    //****************************************************
    private void displayPostorder(TreeNode<E> tree) {
        if (tree != null) {
            displayPostorder(tree.left);
            displayPostorder(tree.right);
            IO.print(tree.data + " ");
        }
    }

    /**
     * Wrapper class to tell if an items is in the tree or not
     * @return true if the item is in the tree (must implement Comparable<E>
     */

    public boolean search(E dataToFind) {
        return searchNode(dataToFind);
    }

    //***************************************************
    // search determines if a value is present in       *
    // the tree. If so, the method returns true.      *
    // Otherwise, it returns false.                     *
    //                                                  *
    // Recursion is NOT used in this method, since    *
    // it just traverses the appropriate subtrees (not  *
    // the entire tree) and stops once value is found   *
    //***************************************************
    private boolean searchNode(E toFind) {

        TreeNode<E> tree = root;                // start at the top

        while (tree != null) {
            if (tree.data.equals(toFind)) {
                return true;
            } else if (toFind.compareTo(tree.data) < 0) {      // look only at appropriate subtree
                tree = tree.left;
            } else {
                tree = tree.right;
            }
        }
        return false;
    }
    /**
     * Wrapper method delete.
     * @param target The object to be deleted
     * @return The object deleted from the tree
     *         or null if the object was not in the tree
     */
    public E delete(E target) {
        root = delete(root, target);
        return deleteReturn;
    }

    /**
     * <p>Recursive delete method.</p>
     * <p>Postcondition: The item is not in the tree;
     *       deleteReturn is equal to the deleted item
     *       as it was stored in the tree or null
     *       if the item was not found.</p>
     * @param localRoot The root of the current subtree
     * @param item The item to be deleted
     * @return The modified local root that does not contain
     *         the item
     */
    private TreeNode<E> delete(TreeNode<E> localRoot, E item) {
        if (localRoot == null) {
            // item is not in the tree.
            deleteReturn = null;
            return null;
        }

        // Search for item to delete.
        int compResult = item.compareTo(localRoot.data);
        if (compResult < 0) {
            // item is smaller than localRoot.data.
            localRoot.left = delete(localRoot.left, item);
            return localRoot;
        } else if (compResult > 0) {
            // item is larger than localRoot.data.
            localRoot.right = delete(localRoot.right, item);
            return localRoot;
        } else {
            // item is at local root.
            deleteReturn = localRoot.data;
            if (localRoot.left == null) {
                // If there is no left child, return right child
                // which can also be null.
                return localRoot.right;
            } else if (localRoot.right == null) {
                // If there is no right child, return left child.
                return localRoot.left;
            } else {
                // Node being deleted has 2 children, replace the data
                // with inorder predecessor.
                if (localRoot.left.right == null) {
                    // The left child has no right child.
                    // Replace the data with the data in the
                    // left child.
                    localRoot.data = localRoot.left.data;
                    // Replace the left child with its left child.
                    localRoot.left = localRoot.left.left;
                } else {
                    // Search for the inorder predecessor (ip) and
                    // replace deleted node's data with ip.
                    localRoot.data = findLargestChild(localRoot.left);
                }
                return localRoot;
            }
        }
    }

    /**
     * <p>Find the node that is the inorder predecessor and replace it
     * with its left child (if any).</p>
     * <p>Postcondition: The inorder predecessor is removed from the tree.</p>
     * @param parent The parent of possible inorder predecessor (ip)
     * @return The data in the ip
     */
    private E findLargestChild(TreeNode<E> parent) {
        // If the right child has no right child, it is
        // the inorder predecessor.
        if (parent.right.right == null) {
            E returnValue = parent.right.data;
            parent.right = parent.right.left;
            return returnValue;
        } else {
            return findLargestChild(parent.right);
        }
    }

    /**
     * Wrapper method to returns an ArrayList of values in the binary tree
     * using inorder sequence.
     * @return an ArrayList containing the element in the tree in inorder sequence.
     */
    public ArrayList<E> toList() {
        ArrayList<E> list = new ArrayList<>();
        toList(list, root);
        return list;
    }

    /*
     * Helper method to create an ArrayList of items in the binary tree
     */
    private void toList(ArrayList<E> list, TreeNode<E> tree) {

        if (tree != null) {
            toList(list, tree.left);
            list.add(tree.data);
            toList(list, tree.right);
        }
    }

    /**
     * Use pre-order to create a sequence of strings indented by level
     */
    public String toString() {
        StringBuilder sb = new StringBuilder();
        preOrderTraverse(root, 1, sb);
        return sb.toString();
    }

    /**
     * Perform a preorder traversal.
     * @param node The local root
     * @param depth The depth
     * @param sb The string buffer to save the output
     */
    private void preOrderTraverse(TreeNode<E> node, int depth, StringBuilder sb) {
        sb.append("  ".repeat(Math.max(0, depth - 1)));
        if (node == null) {
            sb.append("null\n");
        } else {
            sb.append(node.data);
            sb.append("\n");
            preOrderTraverse(node.left, depth + 1, sb);
            preOrderTraverse(node.right, depth + 1, sb);
        }
    }

    /**
     * Method to read a binary tree in preorder sequence.
     * @param reader The input file
     * @return The binary tree
     */
    public static BinaryTree<String> readBinaryTree(Scanner reader) {
        // Read a line and trim leading and trailing spaces.
        String data = reader.nextLine().trim();
        if (data.equals("null")) {
            return null;
        } else {
            BinaryTree<String> leftTree = readBinaryTree(reader);
            BinaryTree<String> rightTree = readBinaryTree(reader);
            return new BinaryTree<>(data, leftTree, rightTree);
        }
    }

    
    /**
     * Decodes the Morse code for one letter  using this tree. Starting at the
     * root, each dot moves to the left child and each dash moves
     * to the right child.
     * @param code the Morse code for one letter, made up of dots and dashes
     * @return the letter at the end of that path, or null if the code is
     *         empty, has anything besides dots and dashes in it, or leads to
     *         no letter
     */
    public String decode(String code) {

        TreeNode<E> node = root;

        // dot goes left, a dash goes right
        for (int i = 0; i < code.length() && node != null; i++) {
            char symbol = code.charAt(i);
            if (symbol == '.') {
                node = node.left;
            } else if (symbol == '-') {
                node = node.right;
            } else {
                return null;                            // niether dot or dash
            }
        }

        // Falling off the tree, or never leaving the root means there is no letter
        if (node == null || node == root) {
            return null;
        }

        // Each node holds a line from the file so the letter is the first character
        return String.valueOf(node.data.toString().charAt(0));
    }

    // ************************ SIZE AND HEIGHT METHODS (Lab 8) ************************

    /**
     * Counts the nodes in this tree.
     * @return the number of nodes in the tree (0 if the tree is empty)
     */
    public int size() {
        return size(root);
    }

    // Recursive helper, counts the nodes in the subtree headed by node
    private int size(TreeNode<E> node) {

        // Base case: no node, so nothing to count
        if (node == null) {
            return 0;
        }

        // Recursive case: this node, plus the nodes in its left and right subtrees
        return 1 + size(node.left) + size(node.right);
    }

    /**
     * Finds the height of this tree. The height counts edges,
     * not nodes.
     * @return the height of the tree (-1 if the tree is empty)
     */
    public int height() {
        return height(root);
    }

    // Recursive helper: finds the height of the subtree headed by node
    private int height(TreeNode<E> node) {

        // Base case: an empty subtree is one level shorter than a leaf,
        // so it has a height of -1
        if (node == null) {
            return -1;
        }

        // Recursive case: this node is one level above the taller of its two subtrees
        return 1 + Math.max(height(node.left), height(node.right));
    }

    /**
     * Public starter method to print the tree sideways inorder
     */
    public void showTree(boolean showNulls) {

        // Create an ArrayList of Strings to print a tree in order using
        // a recursive method (makeDisplayList)
        ArrayList<String> lines = new ArrayList<>();
        makeDisplayList(root, 1, 1, lines, showNulls);

        // Fill in the missing vertical bars between the up/down characters
        // and the parent node, then print the Strings in the ArrayList
        addVerticalBarsAndPrint(lines);
    }

    /**
     * Recursive method using an inorder traversal to create an ArrayList of
     * Strings with a binary tree printed on its side and indented by level
     *
     * @param node      the local node to print its data value and its subtree
     * @param depth     level of this node (root = depth 1)
     * @param leftRight 1 if a left child, 0 if a right child
     * @param lines     ArrayList of Strings to eventually print
     * @param showNulls true if "null" child nodes should be included in the tree
     */
    private void makeDisplayList(TreeNode<E> node, int depth, int leftRight,
                                 ArrayList<String> lines, boolean showNulls) {

        // Graphics characters to draw the tree
        String rightTree = "\u250c", leftTree = "\u2514", horizontal = "\u2500";

        // Don't add this node to the ArrayList when ignoring nulls
        if (node == null && !showNulls) {
            return;
        }

        // Recursively add the right subtree to the ArrayList
        if (node != null) {
            makeDisplayList(node.right, depth + 1, 0, lines, showNulls);
        }

        // Create the data for this node (or "(null)" if it's a null).  Indent 5
        // spaces for each level, and identify if this is the root of the tree (level 1)
        StringBuilder outputLine = new StringBuilder();
        if (depth == 1) {
            outputLine.append(" root: ");
        } else {
            outputLine.append("   ");
            outputLine.append(" ".repeat((depth -1) * 5));
            outputLine.append(leftRight == 1 ? leftTree : rightTree);
            outputLine.append(horizontal.repeat(3));
        }
        outputLine.append(String.format("%2s", (node == null ? "(null)" : node.data)));
        lines.add(outputLine.toString());

        // Recursively add the left subtree to the ArrayList
        if (node != null) {
            makeDisplayList(node.left, depth + 1, 1, lines, showNulls);
        }
    }

    // Make each String in the ArrayList the same length (to avoid issues
    // when adding vertical lines below), then add the vertical lines connecting
    // each node to its parent, and finally print the Strings in the ArrayList
    private void addVerticalBarsAndPrint(ArrayList<String> lines) {

        char rightTree = '\u250c', leftTree = '\u2514', vertical = '\u2502';

        // Find the longest String's length in the ArrayList
        int maxLength = 0;
        for (String line : lines) {
            maxLength = Math.max(maxLength, line.length());
        }

        // Make all Strings the same length
        for (int row = 0; row < lines.size(); row++) {
            String line = lines.get(row);
            int currentLength = line.length();
            if (currentLength < maxLength) {
                line += " ".repeat(maxLength - currentLength);
                lines.set(row, line);
            }
        }

        // For each line with a down-right character, replace blanks in lower lines
        // with a vertical character until hitting a non-blank character
        for (int column = 0; column < maxLength; column++) {
            boolean addVertical = false;
            for (int row = 0; row < lines.size(); row++) {
                String line = lines.get(row);
                char thisChar = line.charAt(column);
                if (thisChar == rightTree) {
                    addVertical = true;          // start adding vertical chars down
                } else if (addVertical && (thisChar == ' ') && (line.charAt(column - 1) == ' ')) {
                    line = line.substring(0, column) + vertical + line.substring(column + 1);
                    lines.set(row, line);
                } else {
                    addVertical = false;         // stop adding vertical chars
                }
            }
        }

        // Do the reverse going up the ArrayList, for each line with an up-right char
        // replace all upper-lines with a vertical character until hitting a non-blank
        for (int column = 0; column < maxLength; column++) {
            boolean addVertical = false;
            for (int row = lines.size() - 1; row >= 0; row--) {
                String line = lines.get(row);
                char thisChar = line.charAt(column);
                if (thisChar == leftTree) {
                    addVertical = true;          // start adding vertical chars up
                } else if (addVertical && (thisChar == ' ') && (line.charAt(column - 1) == ' ')) {
                    line = line.substring(0, column) + vertical + line.substring(column + 1);
                    lines.set(row, line);
                } else {
                    addVertical = false;         // stop adding vertical chars
                }
            }
        }

        // Print the lines in the ArrayList
        for (String line : lines) {
            IO.println(line);
        }
    }

    // Inner Node class with two references to other nodes (a left and a right)
    private static class TreeNode<E> {

        // The TreeNode class is used to build the tree.  It is internal to the BinaryTree
        // class and therefore does not need to be specified as <E>
        E data;
        TreeNode<E> left;
        TreeNode<E> right;

        // For creating leaves
        TreeNode(E dataElement) {
            this(dataElement, null, null);
        }

        // Full constructor
        TreeNode(E dataElement, TreeNode<E> leftTree, TreeNode<E> rightTree) {
            data = dataElement;
            left = leftTree;
            right = rightTree;
        }
    }
}

