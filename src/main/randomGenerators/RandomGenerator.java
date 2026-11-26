package main.randomGenerators;

import java.util.List;

public interface RandomGenerator<T> {
    List<T> generateRandomList(int size);
}