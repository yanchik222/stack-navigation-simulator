package portfolio.stacks;

/** Manages the current link plus back/forward stacks. */
public class Navigator {
    private String currentLink;
    private final StackList<String> backLinks;
    private final StackList<String> forwardLinks;

    public Navigator() {
        this.currentLink = "";
        this.backLinks = new StackList<>("BackLinks");
        this.forwardLinks = new StackList<>("ForwardLinks");
    }

    /** Sets a new current link: push old current to back stack and clear forward stack. */
    public void setCurrentLink(String link) {
        if (currentLink != null && !currentLink.isEmpty()) {
            backLinks.push(currentLink);
            forwardLinks.clear();
        }
        currentLink = link == null ? "" : link;
    }

    /** Go back if possible (move current to forward, pop from back). */
    public void goBack() {
        if (!backLinks.isEmpty()) {
            forwardLinks.push(currentLink);
            currentLink = backLinks.pop();
        }
    }

    /** Go forward if possible (move current to back, pop from forward). */
    public void goForward() {
        if (!forwardLinks.isEmpty()) {
            backLinks.push(currentLink);
            currentLink = forwardLinks.pop();
        }
    }

    public String getCurrentLink() { return currentLink; }
    public StackList<String> getBackLinks() { return backLinks; }
    public StackList<String> getForwardLinks() { return forwardLinks; }
}