public class GradeTracker {

    public static void main(String[] args) {

        Student s1 = new Student("Asim", "23p-3044", 85);
        Student s2 = new Student("Talha", "23p-3045", 90);
        Student s3 = new Student("Ahmed", "23p-3046", 95);

        System.out.println(s1.name + ": " + s1.average());
        System.out.println(s2.name + ": " + s2.average());
        System.out.println(s3.name + ": " + s3.average());
    }
}