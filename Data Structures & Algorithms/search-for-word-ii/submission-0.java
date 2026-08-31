

class Solution {

    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word;
    }

    public List<String> findWords(char[][] board, String[] words) {

        List<String> result = new ArrayList<>();

        // Build Trie
        TrieNode root = new TrieNode();

        for (String word : words) {
            TrieNode current = root;

            for (char c : word.toCharArray()) {
                int index = c - 'a';

                if (current.children[index] == null) {
                    current.children[index] = new TrieNode();
                }

                current = current.children[index];
            }

            current.word = word;
        }

        int rows = board.length;
        int cols = board[0].length;

        // DFS from every cell
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                dfs(board, r, c, root, result);
            }
        }

        return result;
    }

    private void dfs(char[][] board, int r, int c,
                     TrieNode node, List<String> result) {

        // Out of bounds
        if (r < 0 || r >= board.length ||
            c < 0 || c >= board[0].length) {
            return;
        }

        char ch = board[r][c];

        // Already visited or no Trie path
        if (ch == '#' || node.children[ch - 'a'] == null) {
            return;
        }

        TrieNode next = node.children[ch - 'a'];

        // Found a complete word
        if (next.word != null) {
            result.add(next.word);

            // Prevent adding the same word again
            next.word = null;
        }

        // Mark current cell as visited
        board[r][c] = '#';

        // Explore 4 directions
        dfs(board, r + 1, c, next, result);
        dfs(board, r - 1, c, next, result);
        dfs(board, r, c + 1, next, result);
        dfs(board, r, c - 1, next, result);

        // Restore cell
        board[r][c] = ch;
    }
}