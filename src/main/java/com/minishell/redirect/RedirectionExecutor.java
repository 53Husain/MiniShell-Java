package com.minishell.redirect;

import java.io.*;

public class RedirectionExecutor {

    public void executeRedirect(
            String command,
            String outputFile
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

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    process.getInputStream()
                            )
                    );

            BufferedWriter writer =
                    new BufferedWriter(
                            new FileWriter(outputFile)
                    );

            String line;

            while ((line = reader.readLine()) != null) {

                writer.write(line);

                writer.newLine();
            }

            writer.close();

            process.waitFor();

            System.out.println(
                    "Output redirected to: "
                    + outputFile
            );

        } catch (Exception e) {

            System.out.println(
                    "Redirection failed: "
                    + e.getMessage()
            );
        }
    }
}