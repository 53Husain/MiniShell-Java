package com.minishell.jobs;

public class Job {

    private int id;

    private Process process;

    private String command;

    public Job(
            int id,
            Process process,
            String command
    ) {

        this.id = id;
        this.process = process;
        this.command = command;
    }

    public int getId() {
        return id;
    }

    public Process getProcess() {
        return process;
    }

    public String getCommand() {
        return command;
    }

    public boolean isRunning() {

        return process.isAlive();
    }
}