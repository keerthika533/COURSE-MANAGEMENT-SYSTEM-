
import java.util.*;
import java.io.*;
class Course implements Serializable {
    int id;
    String name;
    double fee;
    String professorName = "Not Assigned";
    Course(int id, String name, double fee) {
        this.id = id;
        this.name = name;
        this.fee = fee;
    }
    public String toString() {
        return id + " - " + name + " | Fee: " + fee + " | Professor: " +     professorName;
    } }
class Student implements Serializable {
    String username;
    String password;
    ArrayList<Course> enrolledCourses = new ArrayList<>();
    boolean paid = false;
    Student(String u, String p) {
        username = u;
        password = p;
    } }
class Professor implements Serializable {
    String username;
    String password;
    ArrayList<Course> teachingCourses = new ArrayList<>();
    Professor(String u, String p) {
        username = u;
        password = p;
    } }
public class Project3 {
    static ArrayList<Student> students = new ArrayList<>();
    static ArrayList<Professor> professors = new ArrayList<>();
    static ArrayList<Course> courses = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        loadData();
        if (courses.isEmpty()) {
            courses.add(new Course(1, "Java", 5000));
            courses.add(new Course(2, "Python", 4000));
            courses.add(new Course(3, "DSA", 6000));
        }
        while (true) {
            try {
                System.out.println("\n1. Student\n2. Professor\n3. Admin\n4. Exit");
                int choice = sc.nextInt();
                switch (choice) {
                    case 1 -> studentModule();
                    case 2 -> professorModule();
                    case 3 -> adminModule();
                    case 4 -> {
                        saveData();
                        System.exit(0);
                    }
                    default -> System.out.println("Invalid choice");
                }
            } catch (Exception e) {
                System.out.println("⚠️ Invalid input! Try again.");
                sc.nextLine();
            } } }
    static void studentModule() {
        System.out.println("1. Register\n2. Login");
        int ch = sc.nextInt();
        if (ch == 1) {
            System.out.print("Enter username: ");
            String u = sc.next();
            System.out.print("Enter password: ");
            String p = sc.next();
            students.add(new Student(u, p));
            saveData();
            System.out.println("Registered successfully!");
        } else {
            System.out.print("Username: ");
            String u = sc.next();
            System.out.print("Password: ");
            String p = sc.next();

            Student s = findStudent(u, p);
            if (s != null) {
                studentMenu(s);
            } else {
                System.out.println("Invalid login!");
            } } }
    static void studentMenu(Student s) {
        while (true) {
            System.out.println("\n1. View Courses\n2. Apply Course\n3. My Courses\n4. Pay & Receipt\n5. Logout");
            int ch = sc.nextInt();

            switch (ch) {
                case 1 -> showCourses();
                case 2 -> applyCourse(s);
                case 3 -> showStudentCourses(s);
                case 4 -> generateReceipt(s);
                case 5 -> {
                    saveData();
                    return;
                }
                default -> System.out.println("Invalid choice");
            } } }
    static void professorModule() {
        System.out.println("1. Register\n2. Login");
        int ch = sc.nextInt();
        if (ch == 1) {
            System.out.print("Enter username: ");
            String u = sc.next();
            System.out.print("Enter password: ");
            String p = sc.next();
            professors.add(new Professor(u, p));
            saveData();
            System.out.println("Registered successfully!");
        } else {
            System.out.print("Username: ");
            String u = sc.next();
            System.out.print("Password: ");
            String p = sc.next();
            Professor prof = findProfessor(u, p);
            if (prof != null) {
                professorMenu(prof);
            } else {
                System.out.println("Invalid login!");
            } } }
    static void professorMenu(Professor p) {
        while (true) {
            System.out.println("\n1. View Courses\n2. Assign Course\n3. My Courses\n4. Logout");
            int ch = sc.nextInt();
            switch (ch) {
                case 1 -> showCourses();
                case 2 -> assignCourse(p);
                case 3 -> showProfessorCourses(p);
                case 4 -> {
                    saveData();
                    return;
                } } } }
    static void adminModule() {
        while (true) {
            System.out.println("\n1. Add Course\n2. Remove Course\n3. View Students\n4. View Professors\n5. Logout");
            int ch = sc.nextInt();
            switch (ch) {
                case 1 -> {
                    System.out.print("Course name: ");
                    String name = sc.next();
                    System.out.print("Fee: ");
                    double fee = sc.nextDouble();
                    courses.add(new Course(courses.size() + 1, name, fee));
                    saveData();
                }
                case 2 -> {
                    showCourses();
                    System.out.print("Enter ID to remove: ");
                    int id = sc.nextInt();
                    courses.removeIf(c -> c.id == id);
                    saveData();
                }
                case 3 -> students.forEach(st -> System.out.println(st.username));
                case 4 -> professors.forEach(pr -> System.out.println(pr.username));
                case 5 -> {
                    saveData();
                    return;
                } } } }
    static void showCourses() {
        courses.forEach(System.out::println);
    }
    static void applyCourse(Student s) {
        showCourses();
        System.out.print("Enter course ID: ");
        int id = sc.nextInt();
        for (Course c : courses) {
            if (c.id == id) {
                s.enrolledCourses.add(c);
                System.out.println("Course added");
                return;
            } }
        System.out.println("Invalid ID");
    }
    static void assignCourse(Professor p) {
        showCourses();
        System.out.print("Enter course ID: ");
        int id = sc.nextInt();
        for (Course c : courses) {
            if (c.id == id) {
                c.professorName = p.username;
                p.teachingCourses.add(c);
                System.out.println("Assigned successfully");
                return;
            } } }
    static void showStudentCourses(Student s) {
        s.enrolledCourses.forEach(System.out::println);
    }
    static void showProfessorCourses(Professor p) {
        p.teachingCourses.forEach(System.out::println);
    }
    static void generateReceipt(Student s) {
        double total = 0;
        System.out.println("\n--- PAYMENT RECEIPT ---");
        for (Course c : s.enrolledCourses) {
            System.out.println(c.name + " - " + c.fee);
            total += c.fee;
        }
        System.out.println("Total: " + total);
        s.paid = true;
    }
    static Student findStudent(String u, String p) {
        for (Student s : students) {
            if (s.username.equals(u) && s.password.equals(p)) return s;
        }
        return null;
    }
    static Professor findProfessor(String u, String p) {
        for (Professor pr : professors) {
            if (pr.username.equals(u) && pr.password.equals(p)) return pr;
        }
        return null;
    }
    static void saveData() {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("data.ser"));
            oos.writeObject(students);
            oos.writeObject(professors);
            oos.writeObject(courses);
            oos.close();
        } catch (Exception e) {
            System.out.println("Error saving data");
        } }
    static void loadData() {
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream("data.ser"));
            students = (ArrayList<Student>) ois.readObject();
            professors = (ArrayList<Professor>) ois.readObject();
            courses = (ArrayList<Course>) ois.readObject();
            ois.close();
        } catch (Exception e) {
            System.out.println("No previous data found. Starting fresh.");
        } } }
