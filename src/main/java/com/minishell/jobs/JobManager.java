package com.minishell.jobs;

import java.util.ArrayList;
import java.util.List;

public class JobManager {

    private final List<Job> jobs =
            new ArrayList<>();

    private int nextJobId = 1;

    // ADD JOB
    public void addJob(
            Process process,
            String command
    ) {

        Job job =
                new Job(
                        nextJobId++,
                        process,
                        command
                );

        jobs.add(job);

        System.out.println(
                "[JOB "
                + job.getId()
                + "] Started: "
                + command
        );
    }

    // SHOW ALL JOBS
    public void showJobs() {

        if (jobs.isEmpty()) {

            System.out.println(
                    "No background jobs."
            );

            return;
        }

        System.out.println(
                "\nBACKGROUND JOBS\n"
        );

        for (Job job : jobs) {

            System.out.println(
                    "[" + job.getId() + "] "
                    + job.getCommand()
                    + " | Running: "
                    + job.isRunning()
            );
        }
    }
}