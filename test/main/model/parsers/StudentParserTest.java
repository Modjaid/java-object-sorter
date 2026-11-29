package main.model.parsers;

import main.model.entities.Student;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

class StudentParserTest {

    private final StudentParser parser = new StudentParser();
    @Test
    public void shouldParseValidStudent() {
        Student expected = new Student.Builder(125)
                .setGroupNumber(25)
                .setAverageScore(55.8)
                .build();
        Student actual = parser.parseLine("125;25;55.8");
        assertEquals(expected, actual);
    }
    @Test
    public void shouldParseStudentWithEmptyOptionalFields() {
        Student expected = new Student.Builder(12345)
                .setGroupNumber(0)
                .setAverageScore(0)
                .build();
        Student actual = parser.parseLine("12345;;");
        assertEquals(expected, actual);
    }
    @Test
    public void shouldParseListOfStudents() {
        List<Student> expected = List.of(
                new Student.Builder(101)
                        .setGroupNumber(12)
                        .setAverageScore(3.8)
                        .build(),
                new Student.Builder(103)
                        .setGroupNumber(13)
                        .setAverageScore(4.5)
                        .build()
        );
        List<Student> actual = parser.parseLinesFrom(List.of("101;12;3.8", "103;13;4.5"));
        assertEquals(expected, actual);
    }
    @Test
    public void shouldReturnEmptyListForEmptyInput() {
        List<Student> students = parser.parseLinesFrom(List.of());
        assertTrue(students.isEmpty());
    }
}