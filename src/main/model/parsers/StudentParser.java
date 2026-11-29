package main.model.parsers;

import main.model.entities.Student;
import java.util.List;

public class StudentParser implements Parser<Student> {

    @Override
    public Student parseLine(String line) {
        String[] data = line.split(";", -1);
        int recordBookNumber = Integer.parseInt(data[0].trim());
        Student.Builder builder = new Student.Builder(recordBookNumber);

        if (!data[1].isBlank()) {
            builder.setGroupNumber(Integer.parseInt(data[1].trim()));
        }

        if (!data[2].isBlank()) {
            builder.setAverageScore(Double.parseDouble(data[2].trim()));
        }
        return builder.build();
    }

    @Override
    public List<Student> parseLinesFrom(List<String> lines) {
        return lines.stream()
                .map(this::parseLine)
                .toList();
    }
}