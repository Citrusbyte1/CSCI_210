/**
 * <h2>FullTree.java - Shows how insertion order shapes a BinaryTree.</h2>
 * <p><b>Description:</b></p>
 * <p style="margin-left: 30px;">
 *   Adds the same seven names to a BinaryTree in: alphabetical
 *   order, reverse alphabetical order, and in an order to make
 *   the tree "full". The height, size and contents of each tree
 *   are displayed.</p>
 * @author Brian Nguyen
 * @version Lab 8, Project 2
 */
public class FullTree {

    public static void main(String[] args) {

        // The names in order
        String[] names = {"Alex", "Benny", "Carlos", "Danny", "Erica", "Francois", "Gina"};

        // alphabetical order
        BinaryTree<String> tree = new BinaryTree<>();
        for (int i = 0; i < names.length; i++) {
            tree.add(names[i]);
        }
        show("Names entered in alphabetical order", tree);

        // reverse alphabetical order
        tree = new BinaryTree<>();
        for (int i = names.length - 1; i >= 0; i--) {
            tree.add(names[i]);
        }
        show("Names entered in reverse alphabetical order", tree);

        /* full order 
        Each new name is added at the bottom of the tree. The middle
        name has to be the root, so it's first. Then enter the middle
        name of each half, then the four remaining names.
        */

        String[] fullOrder = {"Danny",                      // the root
                              "Benny", "Francois",          // the middle of each half
                              "Alex", "Carlos", "Erica", "Gina"};

        // empty the tree and enter the names in order
        tree = new BinaryTree<>();
        for (int i = 0; i < fullOrder.length; i++) {
            tree.add(fullOrder[i]);
        }
        show("Names entered in the order Danny, Benny, Francois, Alex, Carlos, Erica, Gina", tree);
    }

    // Displays a heading, the height and size of a tree, and the tree itself
    private static void show(String heading, BinaryTree<String> tree) {
        IO.println(heading + ":");
        IO.println("   Height: " + tree.height());
        IO.println("   Size:   " + tree.size());
        IO.println("   Tree (one node per line, indented by level; null is an empty spot):");
        IO.println(tree.toString());
        IO.println();
    }
}
