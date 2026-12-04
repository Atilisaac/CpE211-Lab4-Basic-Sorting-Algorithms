/**
 * A student with a name and a grade.
 *
 * The fields are final so sorting can only move references in an array; it
 * cannot change a student's name or grade.
 */
public class Student {
    private final String name;
    private final int grade;

    public Student(String name, int grade) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Student name must not be null or blank");
        }

        this.name = name;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public int getGrade() {
        return grade;
    }

    @Override
    public String toString() {
        return name + " (" + grade + ")";
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }

        if (!(other instanceof Student)) {
            return false;
        }

        Student student = (Student) other;
        return grade == student.grade && name.equals(student.name);
    }

    @Override
    public int hashCode() {
        int result = name.hashCode();
        result = 31 * result + grade;
        return result;
    }
}
