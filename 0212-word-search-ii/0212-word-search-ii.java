
import java.util.*;

class Solution {

    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word;
    }

    private TrieNode root;
    private List<String> result;

    public List<String> findWords(char[][] board, String[] words) {
        root = new TrieNode();
        result = new ArrayList<>();

        // Build Trie
        for (String word : words) {
            TrieNode node = root;

            for (char ch : word.toCharArray()) {
                int index = ch - 'a';

                if (node.children[index] == null) {
                    node.children[index] = new TrieNode();
                }

                node = node.children[index];
            }

            node.word = word;
        }

        int m = board.length;
        int n = board[0].length;

        // Start DFS from every cell
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dfs(board, i, j, root);
            }
        }

        return result;
    }

    private void dfs(char[][] board, int row, int col, TrieNode node) {

        char ch = board[row][col];

        if (ch == '#') {
            return;
        }

        TrieNode next = node.children[ch - 'a'];

        if (next == null) {
            return;
        }

        // Word found
        if (next.word != null) {
            result.add(next.word);
            next.word = null; // Avoid duplicates
        }

        // Mark current cell as visited
        board[row][col] = '#';

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        for (int k = 0; k < 4; k++) {
            int nr = row + dr[k];
            int nc = col + dc[k];

            if (nr >= 0 && nr < board.length &&
                nc >= 0 && nc < board[0].length) {

                dfs(board, nr, nc, next);
            }
        }

        // Restore original character
        board[row][col] = ch;

        // Trie pruning: remove exhausted branches
        boolean empty = next.word == null;

        for (TrieNode child : next.children) {
            if (child != null) {
                empty = false;
                break;
            }
        }

        if (empty) {
            node.children[ch - 'a'] = null;
        }
    }
}
