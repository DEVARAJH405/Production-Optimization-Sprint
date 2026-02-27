import java.util.*;

/**
 * Global Autocomplete System using Trie
 *
 * Features:
 * - Stores large number of strings
 * - Returns top 5 frequent suggestions for a prefix
 * - Prefix search runs in O(L)
 */
public class GlobalAutocompleteSystem {

    // Trie Node Definition
    static class TrieNode {
        Map<Character, TrieNode> children;
        List<String> top5;   // Stores top 5 suggestions for this prefix

        TrieNode() {
            children = new HashMap<>();
            top5 = new ArrayList<>();
        }
    }

    private final TrieNode root;
    private final Map<String, Integer> frequency;

    public GlobalAutocompleteSystem() {
        root = new TrieNode();
        frequency = new HashMap<>();
    }

    /**
     * Insert a word into the system
     */
    public void insert(String word) {
        frequency.put(word, frequency.getOrDefault(word, 0) + 1);

        TrieNode node = root;

        for (char c : word.toCharArray()) {
            node.children.putIfAbsent(c, new TrieNode());
            node = node.children.get(c);
            updateTop5(node, word);
        }
    }

    /**
     * Maintain top 5 frequent words at each node
     */
    private void updateTop5(TrieNode node, String word) {

        if (!node.top5.contains(word)) {
            node.top5.add(word);
        }

        // Sort by frequency descending, lexicographically ascending if tie
        node.top5.sort((a, b) -> {
            int freqCompare = frequency.get(b) - frequency.get(a);
            if (freqCompare == 0)
                return a.compareTo(b);
            return freqCompare;
        });

        // Keep only top 5
        if (node.top5.size() > 5) {
            node.top5.remove(5);
        }
    }

    /**
     * Search top 5 suggestions for a prefix
     * Time Complexity: O(L)
     */
    public List<String> search(String prefix) {
        TrieNode node = root;

        for (char c : prefix.toCharArray()) {
            if (!node.children.containsKey(c)) {
                return new ArrayList<>();
            }
            node = node.children.get(c);
        }

        return node.top5;
    }

    /**
     * Example Usage
     */
    public static void main(String[] args) {

        GlobalAutocompleteSystem system = new GlobalAutocompleteSystem();

        // Insert sample data
        system.insert("apple");
        system.insert("app");
        system.insert("application");
        system.insert("apply");
        system.insert("appetite");
        system.insert("app");
        system.insert("apple");
        system.insert("apple");
        system.insert("app");
        system.insert("apex");

        // Search prefix
        System.out.println("Suggestions for 'app':");
        List<String> suggestions = system.search("app");

        for (String word : suggestions) {
            System.out.println(word);
        }
    }
}