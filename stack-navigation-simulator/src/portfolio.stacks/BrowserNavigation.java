package portfolio.stacks;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Iterator;
import java.util.Scanner;

/**
 * Simulates browser back/forward navigation using two stacks.
 * Author: Yana Loviagina
 */
public class BrowserNavigation {
    public static final boolean SHOW_DETAILS = true;

    private StackList<String> backLinks;
    private StackList<String> forwardLinks;
    private String currentLink;
    private Navigator navigationFeature;

    public BrowserNavigation() {
        navigationFeature = new Navigator();
        this.currentLink = navigationFeature.getCurrentLink();
        this.backLinks = navigationFeature.getBackLinks();
        this.forwardLinks = navigationFeature.getForwardLinks();
    }

    protected Navigator getNavigationFeature() { return navigationFeature; }

    /** Search current, back, and forward stacks for a substring match. */
    public boolean search(String linkName) {
        if (currentLink != null && currentLink.contains(linkName)) return true;

        Iterator<String> it = backLinks.iterator();
        while (it.hasNext()) {
            String s = it.next();
            if (s != null && s.contains(linkName)) return true;
        }

        it = forwardLinks.iterator();
        while (it.hasNext()) {
            String s = it.next();
            if (s != null && s.contains(linkName)) return true;
        }
        return false;
    }

    public void printLinks(String message) {
        System.out.println("\n\n" + message);
        this.currentLink = navigationFeature.getCurrentLink();
        System.out.println("Current Link: " + currentLink);
        System.out.println("\n" + backLinks);
        System.out.println("\n" + forwardLinks);
    }

    /** Reads simple commands from a file: `link X`, `back`, `forward`, `contains X`. */
    public static void main(String[] args) {
        final String FILENAME = "resources/inputFile03.txt";

        BrowserNavigation bn = new BrowserNavigation();
        Navigator navigator = bn.getNavigationFeature();

        try (Scanner input = new Scanner(new File(FILENAME))) {
            String line;
            int lineNum = 0;
            while (input.hasNextLine()) {
                line = input.nextLine();
                lineNum++;
                String[] tokens = line.split(" ");

                if (line.startsWith("link")) {
                    String linkName = tokens.length > 1 ? tokens[1] : "";
                    navigator.setCurrentLink(linkName);
                    if (SHOW_DETAILS) bn.printLinks("At line #" + lineNum + ": " + line);
                    continue;
                }

                if (line.startsWith("back")) {
                    navigator.goBack();
                    if (SHOW_DETAILS) bn.printLinks("At line #" + lineNum + ": " + line);
                    continue;
                }

                if (line.startsWith("forward")) {
                    navigator.goForward();
                    if (SHOW_DETAILS) bn.printLinks("At line #" + lineNum + ": " + line);
                    continue;
                }

                if (line.startsWith("contains")) {
                    String linkName = tokens.length > 1 ? tokens[1] : "";
                    boolean found = bn.search(linkName);
                    System.out.printf("\nLink %s %sfound\n", linkName, found ? "" : "NOT ");
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("Could not open: " + FILENAME);
        }

        bn.printLinks("\nAt the end of test file " + FILENAME);
        System.err.flush();
        System.out.println("\nDone with BrowserNavigation.");
    }
}