import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.StringTokenizer;

/**
 * <h2>DeclarationHashDemo.java - Puts the words of the Declaration of Independence into a hash table.</h2>
 *
 * <p><b>Problem Statement:</b> Load the words of the Declaration of Independence
 *    into a HashtableOpen. Each word is a key, and its value is the list of the
 *    line numbers on which the word appears.</p>
 *
 * <p><b>Algorithm:</b></p>
 * <ol>
 *   <li>Open Declaration_of_Independence.txt and create a HashtableOpen with
 *       Strings as keys and ArrayList&lt;Integer&gt; as values.</li>
 *   <li>Read the file one line at a time. Split each line into words, change each
 *       word to lowercase, and remove its punctuation.
 *     <ul>
 *       <li>If the word is already in the table, add the line number to its list.
 *           The same line number is added again if the word appears twice on a line.</li>
 *       <li>Otherwise put the word in the table with a new list holding the line number.</li>
 *     </ul>
 *   </li>
 *   <li>Using the table's set iterator, count the unique words and the total number
 *       of word/line combinations then display.</li>
 *   <li>Remove the words on, of, to, in, by, and, and the, then count and
 *       display everything again.</li>
 *   <li>Display the lists of lines for the words united, we, and the.</li>
 * </ol>
 *
 * @author Brian Nguyen
 * @version Module 12, Homework 1
 */
public class DeclarationHashDemo {

    public static void main(String[] args) {

        // File opener from previous hw
        Scanner file;
        try {
            file = new Scanner(new File("Declaration_of_Independence.txt"));
        } catch (FileNotFoundException e) {
            IO.println("Unable to open Declaration_of_Independence.txt: " + e.getMessage());
            return;
        }

        // Hash table with a word as the key and the list of its line numbers as the value
        HashtableOpen<String, ArrayList<Integer>> table = new HashtableOpen<>();

        // Put each word in the table one line at a time

        // start counting probes from 0
        table.resetProbes();
        int linesRead = 0;

        // words as the file shows them (separated by spaces)
        int wordsInFile = 0;

        // tokens which have nothing left once punctuation is gone
        String punctuationOnly = "";

        while (file.hasNextLine()) {

            String line = file.nextLine();
            linesRead++;

            // The StringTokenizer hasMoreTokens/nextToken loop
            StringTokenizer tokens = new StringTokenizer(line);
            while (tokens.hasMoreTokens()) {
                String token = tokens.nextToken();
                wordsInFile++;

                // Convert to lowercase and remove  punctuation
                String word = token.toLowerCase().replaceAll("\\p{Punct}", "");
                if (word.isEmpty()) {
                    
                    punctuationOnly = punctuationOnly + token + " ";
                    
                    continue;
                }

                // Get the word's list of line numbers, starting
                // a new list the first time the word is seen
                ArrayList<Integer> lineNumbers = table.get(word);

                if (lineNumbers == null) {

                    lineNumbers = new ArrayList<>();
                    table.put(word, lineNumbers);
                }

                // Duplicate line numbers are allowed, so this is added
                // even if the word already appeared on the same line
                lineNumbers.add(linesRead);
            }
        }

        file.close();

        // Count with iterator, then display
        int[] counts = countWords(table);

        report("In the file", table, counts, linesRead,
               "Total probes used for the table", table.getProbes());

        // Is the number of words in the file the same as the number of word/line combos?
        IO.println("Words in the file:   " + wordsInFile);
        IO.println("Word/line combos in the table:       " + counts[1]);
        if (wordsInFile == counts[1]) {
            IO.println("They are equal, because every word is added to its list, even when it repeats.");
        } else {
            IO.println("They are NOT equal. The difference is " + (wordsInFile - counts[1])
                       + ", because these tokens were nothing but punctuation, so no word was left to add: "
                       + punctuationOnly.trim());
        }
        IO.println();

        // Remove some common words. resetProbes lets us count just the probes used by the removals.
        String[] common = {"on", "of", "to", "in", "by", "and", "the"};
        table.resetProbes();
        IO.println("Removing the common words:");
        for (String word : common) {
            ArrayList<Integer> removed = table.remove(word);
            if (removed == null) {
                IO.println("   " + word + " was not in the table");
            } else {
                IO.println("   " + word + " (it had " + removed.size() + " word/line combos)");
            }
        }
        IO.println();

        // Count again
        counts = countWords(table);
        report("Common words removed:", table, counts, linesRead,
               "Probes used by the removals", table.getProbes());

        // Lists of lines for three words
        IO.println("The values for some of the words:");
        String[] lookups = {"united", "we", "the"};
        for (String word : lookups) {
            ArrayList<Integer> lineNumbers = table.get(word);
            IO.println("   " + word + " = " + (lineNumbers == null ? "null" : lineNumbers));
        }
    }

    // Uses the table's set iterator to count the unique words and the total
    // number of word/line combos.
    // Returns {unique words, word/line combos}.
    private static int[] countWords(HashtableOpen<String, ArrayList<Integer>> table) {

        int uniqueWords = 0;
        int combinations = 0;

        Set<Map.Entry<String, ArrayList<Integer>>> set = table.entrySet();
        Iterator<Map.Entry<String, ArrayList<Integer>>> iter = set.iterator();
        while (iter.hasNext()) {
            Map.Entry<String, ArrayList<Integer>> entry = iter.next();
            uniqueWords++;
            combinations += entry.getValue().size();
        }
        return new int[] {uniqueWords, combinations};
    }

    // Displays the counts for the table, plus one count of probes
    private static void report(String heading, HashtableOpen<String, ArrayList<Integer>> table,
                               int[] counts, int linesRead, String probeLabel, int probes) {
        IO.println(heading + ":");
        IO.println("   Unique words:       " + counts[0]);
        IO.println("   Word/line combos:      " + counts[1]);
        IO.println("   Words in the hash table (size()):               " + table.size());
        IO.println("   Lines read from the file:                       " + linesRead);
        IO.println("   " + probeLabel + ": " + probes);
        IO.println();
    }
}
