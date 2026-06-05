package com.minishell.parser;

import java.util.ArrayList;
import java.util.List;

public class ParsedCommand {

    private List<String> arguments =
            new ArrayList<>();

    private boolean background;

    private String outputRedirectFile;

    private ParsedCommand nextPipe;

    public List<String> getArguments() {
        return arguments;
    }

    public void setArguments(List<String> arguments) {
        this.arguments = arguments;
    }

    public boolean isBackground() {
        return background;
    }

    public void setBackground(boolean background) {
        this.background = background;
    }

    public String getOutputRedirectFile() {
        return outputRedirectFile;
    }

    public void setOutputRedirectFile(String outputRedirectFile) {
        this.outputRedirectFile = outputRedirectFile;
    }

    public ParsedCommand getNextPipe() {
        return nextPipe;
    }

    public void setNextPipe(ParsedCommand nextPipe) {
        this.nextPipe = nextPipe;
    }
}