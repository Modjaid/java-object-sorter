package main.model.randomGenerators;

import main.model.entities.Student;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Stream;

public class StudentRandomGenerator implements RandomGenerator<Student> {

    private static final int DEFAULT_MIN_RECORD_BOOK = 100000;
    private static final int DEFAULT_MAX_RECORD_BOOK = 999999;

    private static final int DEFAULT_MIN_GROUP = 100;
    private static final int DEFAULT_MAX_GROUP = 999;

    private static final double DEFAULT_MIN_SCORE = 2.0;
    private static final double DEFAULT_MAX_SCORE = 5.0;

    private final int minRecordBook;
    private final int maxRecordBook;
    private final int minGroup;
    private final int maxGroup;
    private final double minScore;
    private final double maxScore;

    public StudentRandomGenerator() {
        this(DEFAULT_MIN_RECORD_BOOK, DEFAULT_MAX_RECORD_BOOK,
                DEFAULT_MIN_GROUP, DEFAULT_MAX_GROUP,
                DEFAULT_MIN_SCORE, DEFAULT_MAX_SCORE);
    }

    public StudentRandomGenerator(int minRecordBook, int maxRecordBook,
            int minGroup, int maxGroup,
            double minScore, double maxScore) {
        if (minRecordBook > maxRecordBook) {
            throw new IllegalArgumentException("Минимальный номер зачётки (" + minRecordBook
                    + ") не может быть больше максимального (" + maxRecordBook + ")");
        }
        if (minGroup > maxGroup) {
            throw new IllegalArgumentException("Минимальный номер группы (" + minGroup
                    + ") не может быть больше максимального (" + maxGroup + ")");
        }
        if (minScore > maxScore) {
            throw new IllegalArgumentException(
                    "Минимальный балл (" + minScore + ") не может быть больше максимального (" + maxScore + ")");
        }
        this.minRecordBook = minRecordBook;
        this.maxRecordBook = maxRecordBook;
        this.minGroup = minGroup;
        this.maxGroup = maxGroup;
        this.minScore = minScore;
        this.maxScore = maxScore;

    }

    @Override
    public List<Student> generateRandomList(int size) {
        if (size < 0) {
            throw new IllegalArgumentException("Размер списка не может быть отрицательным: " + size);
        }

        return Stream.generate(this::generateOne)
                .limit(size)
                .toList();
    }

    private Student generateOne() {
        ThreadLocalRandom random = ThreadLocalRandom.current();

        int recordBook = random.nextInt(minRecordBook, maxRecordBook + 1);
        int group = random.nextInt(minGroup, maxGroup + 1);
        double score = minScore + (maxScore - minScore) * random.nextDouble();
        score = Math.round(score * 100.0) / 100.0;

        return new Student.Builder(recordBook)
                .setGroupNumber(group)
                .setAverageScore(score)
                .build();
    }
}