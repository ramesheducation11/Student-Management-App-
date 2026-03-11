public class Main {

        public static void main(String[] args) {

                StudentService service = new StudentService();

                try {

                        service.addStudent(new Student(101, "Rahul", "Java", 85));
                        service.addStudent(new Student(102, "Sneha", "Java", 90));
                        service.addStudent(new Student(103, "Aman", "Python", 88));

                        service.findTopScorer();

                        service.findAverageMarksByCourse("Java");

                        service.displayStudentsGroupedByCourse();

                        System.out.println("\nAll Students Sorted by Marks:");
                        service.displayAllStudentsSorted();

                } catch (DuplicateStudentException | StudentNotFoundException e) {
                        System.out.println(e.getMessage());
}
        }
}