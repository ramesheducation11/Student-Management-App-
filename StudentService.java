import java.util.*;

public class StudentService {

    private ArrayList<Student> studentList = new ArrayList<>();
    private HashMap<Integer, Student> studentMap = new HashMap<>();

    public void addStudent(Student student) throws DuplicateStudentException {

        if (studentMap.containsKey(student.getStudentId())) {
            throw new DuplicateStudentException("Student ID already exists");
        }

        studentList.add(student);
        studentMap.put(student.getStudentId(), student);
    }

    public void removeStudent(int studentId) throws StudentNotFoundException {

        if (!studentMap.containsKey(studentId)) {
            throw new StudentNotFoundException("Student not found");
        }

        Student student = studentMap.get(studentId);

        studentList.remove(student);
        studentMap.remove(studentId);
    }

    public void updateMarks(int studentId, double newMarks) throws StudentNotFoundException {

        if (!studentMap.containsKey(studentId)) {
            throw new StudentNotFoundException("Student not found");
        }

        Student student = studentMap.get(studentId);
        student.setMarks(newMarks);
    }

    public void displayAllStudentsSorted() {

        List<Student> sortedList = new ArrayList<>(studentList);

        sortedList.sort((s1, s2) -> Double.compare(s2.getMarks(), s1.getMarks()));

        for (Student s : sortedList) {
            System.out.println(s.getName() + " - " + s.getMarks());
        }
    }

    public void findTopScorer() throws StudentNotFoundException {

        if (studentList.isEmpty()) {
            throw new StudentNotFoundException("No students available");
        }

        Student topStudent = Collections.max(studentList,
                Comparator.comparingDouble(Student::getMarks));

        System.out.println("Top Scorer: " + topStudent.getName()
                + " - " + topStudent.getMarks());
    }

    public void findAverageMarksByCourse(String course) throws StudentNotFoundException {

        double total = 0;
        int count = 0;

        for (Student s : studentList) {
            if (s.getCourse().equalsIgnoreCase(course)) {
                total += s.getMarks();
                count++;
            }
        }

        if (count == 0) {
            throw new StudentNotFoundException("No students found for this course");
        }

        double average = total / count;

        System.out.println("Average Marks (" + course + "): " + average);
    }

    public void displayStudentsGroupedByCourse() {

        HashMap<String, List<String>> courseMap = new HashMap<>();

        for (Student s : studentList) {

            courseMap.putIfAbsent(s.getCourse(), new ArrayList<>());
            courseMap.get(s.getCourse()).add(s.getName());
        }

        System.out.println("Students grouped by course:");

        for (String course : courseMap.keySet()) {

            System.out.print(course + " -> ");

            List<String> names = courseMap.get(course);

            for (int i = 0; i < names.size(); i++) {

                System.out.print(names.get(i));

                if (i != names.size() - 1) {
                    System.out.print(", ");
                }
            }

            System.out.println();
        }
    }
}
