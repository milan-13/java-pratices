import java.io.*;//file handleing like write,read, in text file
import java.util.Scanner;

// ১. ইন্টারফেস তৈরি
interface StudentOperations {
    void addStudent();
    void searchStudent();
    void editStudent();
    void deleteStudent();
}

// ২. অ্যাবস্ট্রাক্ট ক্লাস তৈরি
abstract class Person {
    String id;
    String name;
    String dept;

    // কনস্ট্রাক্টর (চাইল্ড ক্লাসের সুবিধার জন্য)
    public Person(String id, String name, String dept) {
        this.id = id;
        this.name = name;
        this.dept = dept;
    }
}

// ৩. কনক্রিট ক্লাস যা Person কে extends করে এবং StudentOperations কে implements করে
class Student extends Person implements StudentOperations {
    private final String FILE_NAME = "students.txt";
    private Scanner sc = new Scanner(System.in);

    // কনস্ট্রাক্টর (সুপার ক্লাসের কনস্ট্রাক্টর কল করার জন্য)
    public Student() {
        super("", "", "");
    }

    // নতুন স্টুডেন্ট যোগ করা (ফাইলে অ্যাপেন্ড/রাইট করা)
    @Override
    public void addStudent() {
        System.out.print("Enter ID: ");
        String id = sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        try (FileWriter fw = new FileWriter(FILE_NAME, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            
            // ফাইলে আইডি, নাম এবং ডিপার্টমেন্ট কমা (,) দিয়ে আলাদা করে সেভ করা হচ্ছে
            out.println(id + "," + name + "," + dept);
            System.out.println("Student added successfully!");
            
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    // আইডি দিয়ে স্টুডেন্ট খোঁজা
    @Override
    public void searchStudent() {
        System.out.print("Enter Student ID to Search: ");
        String searchId = sc.nextLine();
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[0].equals(searchId)) {
                    System.out.println("\n--- Student Found ---");
                    System.out.println("ID: " + parts[0]);
                    System.out.println("Name: " + parts[1]);
                    System.out.println("Department: " + parts[2]);
                    System.out.println("---------------------");
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println("Student with ID " + searchId + " not found.");
            }
        } catch (FileNotFoundException e) {
            System.out.println("No records found. Please add a student first.");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    // আইডি দিয়ে স্টুডেন্ট তথ্য এডিট করা
    @Override
    public void editStudent() {
        System.out.print("Enter Student ID to Edit: ");
        String editId = sc.nextLine();
        boolean found = false;

        File oldFile = new File(FILE_NAME);
        File tempFile = new File("temp.txt");

        try (BufferedReader br = new BufferedReader(new FileReader(oldFile));
             PrintWriter pw = new PrintWriter(new FileWriter(tempFile))) {
            
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[0].equals(editId)) {
                    found = true;
                    System.out.println("Current Name: " + parts[1] + ", Current Dept: " + parts[2]);
                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();
                    System.out.print("Enter New Department: ");
                    String newDept = sc.nextLine();
                    
                    // নতুন তথ্য টেম্পোরারি ফাইলে লেখা হচ্ছে
                    pw.println(editId + "," + newName + "," + newDept);
                } else {
                    // অপরিবর্তিত তথ্য টেম্পোরারি ফাইলে কপি হচ্ছে
                    pw.println(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error processing file: " + e.getMessage());
        }

        // মেইন ফাইল ডিলিট করে টেম্পোরারি ফাইল রিনেম করা হচ্ছে
        if (found) {
            oldFile.delete();
            tempFile.renameTo(oldFile);
            System.out.println("Student record updated successfully!");
        } else {
            tempFile.delete();
            System.out.println("Student ID not found.");
        }
    }

    // আইডি দিয়ে স্টুডেন্ট রেকর্ড ডিলিট করা
    @Override
    public void deleteStudent() {
        System.out.print("Enter Student ID to Delete: ");
        String deleteId = sc.nextLine();
        boolean found = false;

        File oldFile = new File(FILE_NAME);
        File tempFile = new File("temp.txt");

        try (BufferedReader br = new BufferedReader(new FileReader(oldFile));
             PrintWriter pw = new PrintWriter(new FileWriter(tempFile))) {
            
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts[0].equals(deleteId)) {
                    found = true; // এই লাইনটি টেম্প ফাইলে রাইট করা হবে না (অর্থাৎ ডিলিট)
                } else {
                    pw.println(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error processing file: " + e.getMessage());
        }

        if (found) {
            oldFile.delete();
            tempFile.renameTo(oldFile);
            System.out.println("Student record deleted successfully!");
        } else {
            tempFile.delete();
            System.out.println("Student ID not found.");
        }
    }
}

// ৪. মেইন ক্লাস এবং কনসোল ভিত্তিক মেনু ড্রাইভার (Menu-driven)
public class StudentManagementSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Student studentSystem = new Student();
        int choice;

        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Edit Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice (1-5): ");
            
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Scanner বাফার ক্লিয়ার করার জন্য
            } catch (Exception e) {
                System.out.println("Invalid choice. Please enter a number.");
                scanner.nextLine(); // ভুল ইনপুট ক্লিয়ার করা
                choice = 0;
                continue;
            }

            switch (choice) {
                case 1:
                    studentSystem.addStudent();
                    break;
                case 2:
                    studentSystem.searchStudent();
                    break;
                case 3:
                    studentSystem.editStudent();
                    break;
                case 4:
                    studentSystem.deleteStudent();
                    break;
                case 5:
                    System.out.println("Exiting system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option! Try again.");
            }
        } while (choice != 5);

        scanner.close();
    }
}