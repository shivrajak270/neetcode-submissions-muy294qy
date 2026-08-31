class WordDictionary {

    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isWord;
    }

    private TrieNode root;

    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode current = root;

        for (char c : word.toCharArray()) {
            int index = c - 'a';

            if (current.children[index] == null) {
                current.children[index] = new TrieNode();
            }

            current = current.children[index];
        }

        current.isWord = true;
    }

    public boolean search(String word) {
        return dfs(root, word, 0);
    }

    private boolean dfs(TrieNode node, String word, int index) {


        if (index == word.length()) {
            return node.isWord;
        }

        char c = word.charAt(index);


        if (c != '.') {

            int childIndex = c - 'a';

            if (node.children[childIndex] == null) {
                return false;
            }

            return dfs(node.children[childIndex], word, index + 1);
        }

        for (TrieNode child : node.children) {

            if (child != null) {

                if (dfs(child, word, index + 1)) {
                    return true;
                }
            }
        }

        return false;
    }
}