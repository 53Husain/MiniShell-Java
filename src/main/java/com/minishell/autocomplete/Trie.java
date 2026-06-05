package com.minishell.autocomplete;

import java.util.ArrayList;
import java.util.List;

public class Trie {

    private final TrieNode root =
            new TrieNode();

    // INSERT WORD
    public void insert(String word) {

        TrieNode current = root;

        for (char ch : word.toCharArray()) {

            current.children.putIfAbsent(
                    ch,
                    new TrieNode()
            );

            current =
                    current.children.get(ch);
        }

        current.isEndOfWord = true;
    }

    // GET SUGGESTIONS
    public List<String> getSuggestions(
            String prefix
    ) {

        List<String> suggestions =
                new ArrayList<>();

        TrieNode current = root;

        for (char ch : prefix.toCharArray()) {

            if (!current.children.containsKey(ch)) {

                return suggestions;
            }

            current =
                    current.children.get(ch);
        }

        collectSuggestions(
                current,
                prefix,
                suggestions
        );

        return suggestions;
    }

    // DFS TRAVERSAL
    private void collectSuggestions(
            TrieNode node,
            String currentWord,
            List<String> suggestions
    ) {

        if (node.isEndOfWord) {

            suggestions.add(currentWord);
        }

        for (char ch : node.children.keySet()) {

            collectSuggestions(
                    node.children.get(ch),
                    currentWord + ch,
                    suggestions
            );
        }
    }
}