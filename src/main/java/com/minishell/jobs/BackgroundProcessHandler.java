package com.minishell.jobs;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class BackgroundProcessHandler {

    private final JobManager jobManager =
            new JobManager();

    public void executeBackgroundProcess(
            String command
    ) {

        try {

            ProcessBuilder processBuilder =
                    new ProcessBuilder(
                            "cmd",
                            "/c",
                            command
                    );

            processBuilder.redirectErrorStream(true);

            Process process =
                    processBuilder.start();

            // ADD JOB
            jobManager.addJob(
                    process,
                    command
            );

            // THREAD FOR OUTPUT
            new Thread(() -> {

                try {

                    BufferedReader reader =
                            new BufferedReader(
                                    new InputStreamReader(
                                            process.getInputStream()
                                    )
                            );

                    String line;

                    while ((line =
                            reader.readLine()) != null) {

                        System.out.println(line);
                    }

                } catch (Exception e) {

                    System.out.println(
                            "Background process failed."
                    );
                }

            }).start();

        } catch (Exception e) {

            System.out.println(
                    "Failed to start background process: "
                    + e.getMessage()
            );
        }
    }

    public void showJobs() {

        jobManager.showJobs();
    }
}