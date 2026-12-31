class TrieNode:
    def __init__(self):
        self.children = {}
        self.is_end = False

class Trie:
    def __init__(self):
        self.root = TrieNode()

    def insert(self,word):
        node = self.root
        for ch in word:
            if ch not in node.children:
                node.children[ch] = TrieNode()
            node = node.children[ch]
        node.is_end = True

    def search(self,word):
        node = self.root
        for ch in word:
            if ch not in node.children:
                return False
            node = node.children[ch]
        return True

class Solution:
    def countPrefixSuffixPairs(self, words: List[str]) -> int:
        count = 0
        n = len(words)

        for i in range(n):
            for j in range(i + 1, n):
                prefix_trie = Trie()
                suffix_trie = Trie()

                word_i = words[i]
                word_j = words[j]

                prefix_trie.insert(word_j)
                suffix_trie.insert(word_j[::-1])

                is_prefix = prefix_trie.search(word_i)
                is_suffix = suffix_trie.search(word_i[::-1])

                if is_prefix and is_suffix:
                    count += 1
        return count