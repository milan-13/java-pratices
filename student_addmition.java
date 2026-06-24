class student {
    private String name;
    private int age;
    private int marks;
    private String course;
    private boolean IsAdmited;

    student() {
        name = "not elligiable";
        age = 0;
        marks = 0;
        course = "not assign";
        IsAdmited = false;

    }

    student(String n, int a, int m) {
        name = n;
        age = a;
        marks = m;
        
    
        if (age > 17 && marks > 60) {
            IsAdmited = true;
            course = "computer science";
        }

        else {
            course = "not assign";
            IsAdmited = false;
        }

    }

    public void cheakilligiable() {
        if (IsAdmited) {
            System.out.println("elligiable");

        }

        else {
            System.out.println("not elligiable");
        }

    }

    public void printall() {
        System.out.println("***********************");
        System.out.println("name:" + name);
        System.out.println("age:" + age);
        System.out.println("courrse:" + course);
        System.out.println("isadmited:" + IsAdmited);

    }

}

public class student_addmition {
    public static void main(String[] args) {
        student myobj1 = new student("milan", 22, 65);
        student myobj2 = new student("somoy", 20, 70);
        student myobj3 = new student("barury", 23, 50);

        myobj1.printall();
        myobj1.cheakilligiable();

        
        myobj2.printall();
        myobj2.cheakilligiable();

        myobj3.printall();
        myobj3.cheakilligiable();
    }
}
