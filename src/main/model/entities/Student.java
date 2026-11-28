package main.model.entities;

import java.util.Objects;

public final class Student implements Comparable<Student> {
    private final int recordBookNumber;
    private final int groupNumber;
    private final double averageScore;

    private Student(Builder builder) {
        recordBookNumber = builder.recordBookNumber;
        groupNumber = builder.groupNumber;
        averageScore = builder.averageScore;
    }

    public int getRecordBookNumber() {
        return recordBookNumber;
    }

    public int getGroupNumber() {
        return groupNumber;
    }

    public double getAverageScore() {
        return averageScore;
    }

    @Override
    public int compareTo(Student other) {
        int byRecordBookNumber = Integer.compare(recordBookNumber, other.recordBookNumber);
        if (byRecordBookNumber != 0) {
            return byRecordBookNumber;
        }

        int byGroupNumber = Integer.compare(groupNumber, other.groupNumber);
        if (byGroupNumber != 0) {
            return byGroupNumber;
        }

        return Double.compare(averageScore, other.averageScore);
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof Student student)) {
            return false;
        }

        return recordBookNumber == student.recordBookNumber
                && groupNumber == student.groupNumber
                && Double.compare(averageScore, student.averageScore) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(recordBookNumber, groupNumber, averageScore);
    }

    @Override
    public String toString() {
        return "Student{" +
                "recordBookNumber=" + recordBookNumber +
                ", groupNumber=" + groupNumber +
                ", averageScore=" + averageScore +
                '}';
    }

    public static final class Builder {
        private final int recordBookNumber;
        private int groupNumber;
        private double averageScore;

        public Builder(int recordBookNumber) {
            this.recordBookNumber = recordBookNumber;
        }

        public Builder setGroupNumber(int groupNumber) {
            this.groupNumber = groupNumber;
            return this;
        }

        public Builder setAverageScore(double averageScore) {
            this.averageScore = averageScore;
            return this;
        }

        public Student build() {
            return new Student(this);
        }
    }
}
