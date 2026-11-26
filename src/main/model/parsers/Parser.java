package main.model.parsers;

import java.util.List;

public interface Parser<T> {

    T parseLine(String line);
    List<T> parseLinesFrom(List<String> lines);

}