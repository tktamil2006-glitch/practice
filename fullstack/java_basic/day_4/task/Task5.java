import java.util.LinkedList;
public class Task5 {
    public static void main(String[] args) {
        LinkedList<String> history = new LinkedList<>();
        history.add("https://www.google.com");
        history.add("https://www.github.com");
        history.add("https://www.stackoverflow.com");
        history.add("https://www.leetcode.com");
        System.out.println("Browsing History: " + history);
        String removed = history.removeLast();
        System.out.println("Removed most recent website: " + removed);
        System.out.println("Updated History: " + history);
        System.out.println("First visited website: " + history.getFirst());
        System.out.println("Last visited website: " + history.getLast());
        String searchUrl = "https://www.github.com";
        System.out.println("Visited " + searchUrl + "? " + history.contains(searchUrl));
        history.clear();
        System.out.println("Browsing history cleared. Current history: " + history);
    }
}