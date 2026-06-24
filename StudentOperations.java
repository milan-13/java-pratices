
import java.util.ArrayList;
import java.util.Scanner;

public interface StudentOperations {
    void addStudent();

    void searchStudent();

    void editStudent();

    void deleteStudent();
}

abstract class Person {
    String id;
    String name;
    String dept;

    Person(String id, String name, String dept) {
        this.id = id;
        this.name = name;
        this.dept = dept;
    }
}

class student extends Person implements StudentOperations {
    ArrayList<student> studentslist = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    student(String id, String name, String dept) {
        super(id, name, dept);

    }

    student() {
        super("", "", ",");
    }

    @Override
    public void addStudent() {
        System.out.println("1:student id:");
        String id = sc.nextLine();
        System.out.println("2:student name:");
        String name = sc.nextLine();
        System.out.println("3:student dept:");
        String dpet = sc.nextLine();
        student newStudent = new student(id, name, dpet);
        studentslist.add(newStudent);

    }

    @Override
    public void searchStudent() {
        System.out.println("search id");
        String s_id = sc.nextLine();
        boolean found = false;
        for (student s : studentslist) {
            if (s.id.equals(s_id)) {
                System.out.println("id:" + s_id);
                System.out.println("name:" + s.name);
                System.out.println("dept:" + s.dept);
                found = true;
                break;
            }

        }
        if (!found) {
            System.out.println("student id invalid");
        }

    }

    @Override
    public void editStudent() {
        System.out.println("search id");
        String s_id = sc.nextLine();
        boolean found = false;
        for (student s : studentslist) {
            if (s.id.equals(s_id)) {
                System.out.println("id:" + s.id + "name:" + s.name + "dept:" + s.dept);
                System.out.println("enter new name:");
                s.id = sc.nextLine();
                System.out.println("enter dept name:");
                s.dept = sc.nextLine();
                found = true;
                break;

            }
        }
        if (!found) {
            System.out.println("student id not fount");

        }
    }

    @Override
    public void deleteStudent() {
        System.out.println("delete id");
        String d_id = sc.nextLine();
        boolean found=false;
        for (int i = 0; i < studentslist.size(); i++) {
            if(studentslist.get(i).equals(d_id)){
                studentslist.remove(i);
                found=true;
                break;
            }

        }
        if(!found)
        {
            System.out.println("student informaton not found");
        }

    }

}

class without_file_S_M_S {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         student myobj = new student();
        int choice;

        do {
            System.out.print("eneter choice:");
            choice = sc.nextInt();
            sc.nextLine();
            System.out.print("1:add student");
            System.out.print("2:search student");
            System.out.print("3:edit student");
            System.out.print("4:delete");
            System.out.print("5:exit");
           
            
            switch (choice) {
                case 1:
                    myobj.addStudent();

                    break;
                case 2:
                    myobj.searchStudent();
                    break;
                case 3:
                    myobj.editStudent();
                    break;
                case 4:
                    myobj.deleteStudent();
                    break;

                case 5:
                    System.out.println("thanks for visiting");
                    break;

                default:
                    System.out.println("invalid option");
                    break;
            }

        } while (choice != 5);

    }
}
