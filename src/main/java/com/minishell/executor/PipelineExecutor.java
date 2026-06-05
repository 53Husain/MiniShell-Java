package com.minishell.executor;

import java.io.*;

public class PipelineExecutor {

    public void executePipe(
            String firstCommand,
            String secondCommand
    ) {

        try {

            ProcessBuilder pb1 =
                    new ProcessBuilder(
                            "cmd",
                            "/c",
                            firstCommand
                    );

            ProcessBuilder pb2 =
                    new ProcessBuilder(
                            "cmd",
                            "/c",
                            secondCommand
                    );

            pb1.redirectErrorStream(true);
            pb2.redirectErrorStream(true);

            Process process1 = pb1.start();
            Process process2 = pb2.start();

            // OUTPUT OF FIRST PROCESS
            InputStream process1Output =
                    process1.getInputStream();

            // INPUT OF SECOND PROCESS
            OutputStream process2Input =
                    process2.getOutputStream();

            byte[] buffer = new byte[1024];

            int bytesRead;

            while ((bytesRead =
                    process1Output.read(buffer)) != -1) {

                process2Input.write(
                        buffer,
                        0,
                        bytesRead
                );
            }

            process2Input.close();

            // FINAL OUTPUT
            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    process2.getInputStream()
                            )
                    );

            String line;

            while ((line = reader.readLine()) != null) {

                System.out.println(line);
            }

            process1.waitFor();
            process2.waitFor();

        } catch (Exception e) {

            System.out.println(
                    "Pipe execution failed: "
                    + e.getMessage()
            );
        }
    }
}