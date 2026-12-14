class Trie {
    private Trie[] child;
    private boolean isEndOfWord;

    public Trie() {
        this.child = new Trie[26];
    }
}

class PrefixTree {
    private Trie root;

    public PrefixTree() {
        root = new Trie();
    }

    public void insert(String word) {
        Trie current = this.root;
        
        for(char ch : word.toCharArray()) {    
            int index = ch - 'a';
            if(current.child[index] == null) 
                current.child[index] = new Trie();
            current = current.child[index];
        }

        current.isEndOfWord = true;
    }

    public boolean search(String word) {
        Trie current = this.root;
        for(char ch : word.toCharArray()) {
            int index = ch - 'a';
            if(current.child[index] == null) 
                return false;
            current = current.child[index];
        }
        return current.isEndOfWord;
    }

    public boolean startsWith(String prefix) {
        Trie current = this.root;
        for(char ch : prefix.toCharArray()) {
            int index = ch - 'a';
            if(current.child[index] == null) 
                return false;
            current = current.child[index];
        }
        return true;
    }
}
