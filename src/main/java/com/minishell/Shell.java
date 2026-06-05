package com.minishell;
import com.minishell.autocomplete.AutoCompleteEngine;
import com.minishell.executor.PipelineExecutor;
import com.minishell.jobs.BackgroundProcessHandler;
import com.minishell.parser.CommandParser;
import com.minishell.parser.ParsedCommand;
import com.minishell.redirect.RedirectionExecutor;
import java.io.*;
import java.util.*;
public class Shell {

    private final Scanner scanner = new Scanner(System.in);

    private File currentDirectory =
            new File(System.getProperty("user.dir"));

    private final List<String> history = new ArrayList<>();

    private final CommandParser parser =
        new CommandParser();

    private final PipelineExecutor pipelineExecutor =
        new PipelineExecutor();

    private final RedirectionExecutor redirectionExecutor =
        new RedirectionExecutor();

    private final BackgroundProcessHandler
        backgroundProcessHandler =
        new BackgroundProcessHandler();

    private final AutoCompleteEngine
        autoCompleteEngine =
        new AutoCompleteEngine();

    // ANSI COLORS
    public static final String RESET = "\u001B[0m";
    public static final String GREEN = "\u001B[32m";
    public static final String CYAN = "\u001B[36m";
    public static final String RED = "\u001B[31m";
    public static final String YELLOW = "\u001B[33m";

    // START SHELL
    public void start() {

        printBanner();

        while (true) {

            System.out.print(
                    GREEN +
                    currentDirectory.getAbsolutePath()
                    + " > "
                    + RESET
            );

            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                continue;
            }

            history.add(input);

            // EXIT
            if (input.equalsIgnoreCase("exit")) {

                System.out.println(
                        YELLOW +
                        "Exiting Mini Shell..." +
                        RESET
                );

                break;
            }

            // BUILT-IN COMMANDS
            if (handleBuiltInCommands(input)) {
                continue;
                
            }

            // EXTERNAL COMMANDS
            ParsedCommand parsedCommand =
        parser.parse(input);

        executeParsedCommand(parsedCommand);

            
        }
    }

private void executeParsedCommand(
        ParsedCommand command
) {

    System.out.println(CYAN + "\nPARSED COMMAND\n" + RESET);

    System.out.println(
            "Arguments: "
            + command.getArguments()
    );

    System.out.println(
            "Background: "
            + command.isBackground()
    );

    System.out.println(
            "Output Redirect: "
            + command.getOutputRedirectFile()
    );

    // BACKGROUND PROCESS
if (command.isBackground()) {

    String commandString =
            String.join(
                    " ",
                    command.getArguments()
            );

    backgroundProcessHandler
            .executeBackgroundProcess(
                    commandString
            );

    return;
}

    // OUTPUT REDIRECTION
if (command.getOutputRedirectFile() != null) {

    String commandString =
            String.join(
                    " ",
                    command.getArguments()
            );

    redirectionExecutor.executeRedirect(
            commandString,
            command.getOutputRedirectFile()
    );

    return;
}   

    // PIPE EXECUTION
    if (command.getNextPipe() != null) {

        String firstCommand =
                String.join(
                        " ",
                        command.getArguments()
                );

        String secondCommand =
                String.join(
                        " ",
                        command.getNextPipe()
                               .getArguments()
                );

        System.out.println(
                CYAN +
                "\nExecuting Pipe:\n"
                + firstCommand
                + " | "
                + secondCommand
                + RESET
        );

        pipelineExecutor.executePipe(
                firstCommand,
                secondCommand
        );

        return;
    }

    // NORMAL COMMAND
    executeExternalCommand(
            String.join(
                    " ",
                    command.getArguments()
            )
    );
}

    // BANNER
    private void printBanner() {

        System.out.println(CYAN);

        System.out.println("========================================");
        System.out.println("         MINI SHELL TERMINAL            ");
        System.out.println("========================================");

        System.out.println(RESET);
    }

    // HANDLE BUILT-IN COMMANDS
    private boolean handleBuiltInCommands(String input) {

        String[] parts = input.split("\\s+");

        String command = parts[0].toLowerCase();

        switch (command) {

            case "cd":
                changeDirectory(parts);
                return true;

            case "pwd":
                printWorkingDirectory();
                return true;

            case "clear":
            case "cls":
                clearScreen();
                return true;

            case "history":
                showHistory();
                return true;

            case "jobs":
                backgroundProcessHandler.showJobs();
                return true;

            case "suggest":
                if (parts.length > 1) {

                autoCompleteEngine
                .suggestCommands(parts[1]);
            }

    return true;

            case "help":
                showHelp();
                return true;

            case "mkdir":
                createDirectory(parts);
                return true;

            case "touch":
                createFile(parts);
                return true;

            case "echo":
                echo(parts);
                return true;

            default:
                return false;
        }
    }

    // CHANGE DIRECTORY
    private void changeDirectory(String[] parts) {

        if (parts.length < 2) {

            System.out.println(
                    RED +
                    "Usage: cd <directory>" +
                    RESET
            );

            return;
        }

        File newDir;

        if (parts[1].equals("..")) {

            newDir = currentDirectory.getParentFile();

            if (newDir == null) {

                System.out.println(
                        RED +
                        "Already at root directory" +
                        RESET
                );

                return;
            }

        } else {

            newDir = new File(currentDirectory, parts[1]);
        }

        if (newDir.exists() && newDir.isDirectory()) {

            currentDirectory = newDir;

        } else {

            System.out.println(
                    RED +
                    "Directory not found" +
                    RESET
            );
        }
    }

    // PRINT CURRENT DIRECTORY
    private void printWorkingDirectory() {

        System.out.println(
                currentDirectory.getAbsolutePath()
        );
    }

    // CLEAR SCREEN
    private void clearScreen() {

        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    // SHOW HISTORY
    private void showHistory() {

        if (history.isEmpty()) {

            System.out.println(
                    YELLOW +
                    "No history available" +
                    RESET
            );

            return;
        }

        System.out.println(
                CYAN +
                "\nCommand History:\n" +
                RESET
        );

        for (int i = 0; i < history.size(); i++) {

            System.out.println(
                    (i + 1) + " -> " + history.get(i)
            );
        }
    }

    // HELP MENU
    private void showHelp() {

        System.out.println(
                CYAN +
                "\nAVAILABLE COMMANDS\n" +
                RESET
        );

        System.out.println("cd <dir>      -> Change directory");
        System.out.println("pwd           -> Print current directory");
        System.out.println("clear / cls   -> Clear screen");
        System.out.println("history       -> Show command history");
        System.out.println("mkdir <name>  -> Create directory");
        System.out.println("touch <name>  -> Create file");
        System.out.println("echo <text>   -> Print text");
        System.out.println("help          -> Show help");
        System.out.println("exit          -> Exit shell");

        System.out.println(
                CYAN +
                "\nExternal Windows commands also supported"
                + RESET
        );
    }

    // CREATE DIRECTORY
    private void createDirectory(String[] parts) {

        if (parts.length < 2) {

            System.out.println(
                    RED +
                    "Usage: mkdir <folder-name>" +
                    RESET
            );

            return;
        }

        File dir = new File(currentDirectory, parts[1]);

        if (dir.mkdir()) {

            System.out.println(
                    GREEN +
                    "Directory created" +
                    RESET
            );

        } else {

            System.out.println(
                    RED +
                    "Failed to create directory" +
                    RESET
            );
        }
    }

    // CREATE FILE
    private void createFile(String[] parts) {

        if (parts.length < 2) {

            System.out.println(
                    RED +
                    "Usage: touch <file-name>" +
                    RESET
            );

            return;
        }

        File file = new File(currentDirectory, parts[1]);

        try {

            if (file.createNewFile()) {

                System.out.println(
                        GREEN +
                        "File created" +
                        RESET
                );

            } else {

                System.out.println(
                        RED +
                        "File already exists" +
                        RESET
                );
            }

        } catch (IOException e) {

            System.out.println(
                    RED +
                    "Error creating file" +
                    RESET
            );
        }
    }

    // ECHO
    private void echo(String[] parts) {

        for (int i = 1; i < parts.length; i++) {

            System.out.print(parts[i] + " ");
        }

        System.out.println();
    }

    // EXECUTE WINDOWS COMMANDS
    private void executeExternalCommand(String command) {

        try {

            ProcessBuilder processBuilder =
                    new ProcessBuilder(
                            "cmd",
                            "/c",
                            command
                    );

            processBuilder.directory(currentDirectory);

            processBuilder.redirectErrorStream(true);

            Process process = processBuilder.start();

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    process.getInputStream()
                            )
                    );

            String line;

            while ((line = reader.readLine()) != null) {

                System.out.println(line);
            }

            process.waitFor();

        } catch (Exception e) {

            System.out.println(
                    RED +
                    "Command execution failed: "
                    + e.getMessage()
                    + RESET
            );
        }
    }
}