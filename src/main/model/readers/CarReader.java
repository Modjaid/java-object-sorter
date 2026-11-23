package main.model.readers;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class CarReader implements Reader {

    @Override
    public List<String> readFromFile(String filePath) throws IOException {
        return Files.readAllLines(Path.of(filePath));
    }
}
