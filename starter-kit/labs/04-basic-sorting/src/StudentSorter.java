/**
 * Comparison-based sorting for Student objects.
 *
 * sortByGrade uses Insertion Sort. It is stable: students with equal grades
 * keep their original relative order.
 *
 * sortByName uses Insertion Sort with case-insensitive name comparison. Names
 * that compare as equal (for example, "alice" and "Alice") keep their original
 * relative order.
 */
public class StudentSorter {

    /**
     * Sorts students by grade in ascending order using stable Insertion Sort.
     */
    public static void sortByGrade(Student[] students) {
        requireStudents(students);

        for (int i = 1; i < students.length; i++) {
            Student key = students[i];
            int j = i - 1;

            while (j >= 0 && students[j].getGrade() > key.getGrade()) {
                students[j + 1] = students[j];
                j--;
            }

            students[j + 1] = key;
        }
    }

    /**
     * Sorts students alphabetically by name using case-insensitive Insertion Sort.
     */
    public static void sortByName(Student[] students) {
        requireStudents(students);

        for (int i = 1; i < students.length; i++) {
            Student key = students[i];
            int j = i - 1;

            while (j >= 0
                    && students[j].getName().compareToIgnoreCase(key.getName()) > 0) {
                students[j + 1] = students[j];
                j--;
            }

            students[j + 1] = key;
        }
    }

    private static void requireStudents(Student[] students) {
        if (students == null) {
            throw new IllegalArgumentException("Student array must not be null");
        }

        for (Student student : students) {
            if (student == null) {
                throw new IllegalArgumentException(
                    "Student array must not contain null elements"
                );
            }
        }
    }
}
