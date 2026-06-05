package com.minishell.autocomplete;

import java.util.List;

public class AutoCompleteEngine {

    private final Trie trie =
            new Trie();

    public AutoCompleteEngine() {

        // BUILT-IN COMMANDS
        trie.insert("cd");
        trie.insert("pwd");
        trie.insert("clear");
        trie.insert("cls");
        trie.insert("history");
        trie.insert("help");
        trie.insert("mkdir");
        trie.insert("touch");
        trie.insert("echo");
        trie.insert("exit");
        trie.insert("jobs");

        // WINDOWS COMMANDS
        trie.insert("dir");
        trie.insert("ipconfig");
        trie.insert("tasklist");
        trie.insert("ping");
    }

    public void suggestCommands(
            String input
    ) {

        List<String> suggestions =
                trie.getSuggestions(input);

        if (suggestions.isEmpty()) {

            System.out.println(
                    "No suggestions found."
            );

            return;
        }

        System.out.println(
                "\nSuggestions:"
        );

        for (String suggestion : suggestions) {

            System.out.println(
                    "-> " + suggestion
            );
        }
    }
}