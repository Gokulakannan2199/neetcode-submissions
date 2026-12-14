class Trie {
    private Trie[] child;
    private boolean isEndOfWord;

    public Trie() {
        this.child = new Trie[26];
    }
}

class WordDictionary {
    private Trie root;

    public WordDictionary() {
        this.root = new Trie();
    }

    public void addWord(String word) {
        Trie current = this.root;
        for(char ch : word.toCharArray()) {
            int index = ch - 'a';
            if(current.child[index] == null) current.child[index] = new Trie();
            current = current.child[index];
        } 
        current.isEndOfWord = true;
    }

    public boolean search(String word) {
        return dfs(word, 0, root);
    }

    public boolean dfs(String word, int j, Trie curr) {
        for(int i = j; i < word.length(); i++) {
            char c = word.charAt(i);
            if(c == '.') {
                for(Trie child : curr.child) {
                    if(child != null && dfs(word, i + 1, child)) return true;
                }
                return false;
            }
            else {
                if(curr.child[c - 'a'] == null) return false;
            }
            curr = curr.child[c - 'a'];
        }
        return curr.isEndOfWord;
    }
}
