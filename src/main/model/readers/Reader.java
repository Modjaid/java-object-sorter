package main.model.readers;

import java.io.IOException;
import java.util.List;

public interface Reader {
    List<String> readFromFile(String filePath) throws IOException;
}
