package com.minishell.parser;

import java.util.ArrayList;
import java.util.List;

public class CommandParser {

    public ParsedCommand parse(String input) {

        ParsedCommand command =
                new ParsedCommand();

        List<String> arguments =
                new ArrayList<>();

        String[] tokens =
                input.split("\\s+");

        for (int i = 0; i < tokens.length; i++) {

            String token = tokens[i];

            // BACKGROUND JOB
            if (token.equals("&")) {

                command.setBackground(true);
            }

            // OUTPUT REDIRECTION
            else if (token.equals(">")) {

                if (i + 1 < tokens.length) {

                    command.setOutputRedirectFile(
                            tokens[++i]
                    );
                }
            }

            // PIPE
            else if (token.equals("|")) {

                StringBuilder remaining =
                        new StringBuilder();

                for (int j = i + 1;
                     j < tokens.length;
                     j++) {

                    remaining.append(tokens[j])
                             .append(" ");
                }

                ParsedCommand next =
                        parse(
                                remaining.toString().trim()
                        );

                command.setNextPipe(next);

                break;
            }

            // NORMAL ARGUMENT
            else {

                arguments.add(token);
            }
        }

        command.setArguments(arguments);

        return command;
    }
}