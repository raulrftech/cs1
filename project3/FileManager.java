import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileManager {
    public List<String> readInstructions(String filename) throws IOException {
        // Milestone 5: Read the commands with java.nio.file.Files.readAllLines and Path.of.
        return Files.readAllLines(Path.of(filename));
    }

    public void writeOutput(String filename, List<String> lines) throws IOException {
        // Milestone 5: Save the trace with java.nio.file.Files.write and Path.of.
        Files.write(Path.of(filename), lines);

    }
}