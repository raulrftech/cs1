import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static final int DEFAULT_STACK_DEPTH = 10;
    public static final String INPUT_FILE = "commands.txt";
    public static final String OUTPUT_FILE = "execution.txt";

    public static void main(String[] args) {
        if (args.length == 0) {
            runFromConsole();
        } else if (args.length == 1 && args[0].equals("--file")) {
            runFromFile();
        } else {
            System.err.println("Usage: java Main [--file]");
        }
    }

    private static void runFromConsole() {
        List<String> instructions = new ArrayList<>();
        Scanner console = new Scanner(System.in);
        while (console.hasNextLine()) {
            String line = console.nextLine();
            if (line.trim().equals("END")) {
                break;
            }
            instructions.add(line);
        }
        
        // Milestone 1: Uncomment the engine calls and remove the command echo
        // once execute can process valid commands.
        ExecutionEngine engine = new ExecutionEngine(DEFAULT_STACK_DEPTH);
        printTrace(engine.execute(instructions));
    }

    private static void runFromFile() {
        // Milestone 5: Read the commands, run the engine, and save the trace.
        FileManager fm = new FileManager();
        ExecutionEngine ee = new ExecutionEngine(DEFAULT_STACK_DEPTH);
        try {
            List<String> instructions = fm.readInstructions(Main.INPUT_FILE);
            List<String> trace = ee.execute(instructions);
            trace.forEach((s) -> System.out.println(s));
            try {
                fm.writeOutput(Main.OUTPUT_FILE, trace);
            } catch (IOException e) {
                System.err.println(String.format("Could not write execution.txt: %s", e.getMessage()));
            }
        } catch (IOException e) {
            List<String> list = new ArrayList<>(); list.add(String.format("FILE ERROR: %s", e.getMessage()));
            try {
                fm.writeOutput(Main.OUTPUT_FILE, list);
            } catch (IOException f) {
                System.err.println(String.format("Could not write execution.txt: %s", f.getMessage()));
            }
            
            System.out.println(list.get(0));
        }
    }

    private static void printTrace(List<String> trace) {
        for (String line : trace) {
            System.out.println(line);
        }
    }
}