
import java.util.Scanner;

class opration {
    Scanner sc1 = new Scanner(System.in);
    double num1;
    double num2;

    public void mecanism() {
        System.out.println("enter first num:");
        num1 = sc1.nextDouble();
        System.out.println("enter second num:");
        num2 = sc1.nextDouble();

    }

    public void addition() {
        mecanism();
        System.out.println("result:" + (num1 + num2));

    }

    public void substruction() {
         mecanism();
        System.out.println("result:" + (num1 - num2));

    }

    public void multiplication() {
         mecanism();
        System.out.println("result:" + (num1 * num2));

    }

    public void divition() {
         mecanism();
        if(num2!=0){
            System.out.println("result.2f:" + (num1 / num2));
        }
        else{
            System.out.println("wrong ! \n any number never can be divide 0 !");
        }

    }

}

public class Calculator_Pratices {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        opration myobj = new opration();
        int choice;
        do {
            System.out.println("**************************");
            System.out.println("1:addition");
            System.out.println("2:substruction");
            System.out.println("3:multiplication");
            System.out.println("4:divition");
            System.out.println("5:exit");
            System.out.print("choose an option:");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    myobj.addition();

                    break;
                case 2:
                    myobj.substruction();
                    break;
                case 3:
                    myobj.multiplication();
                    break;
                case 4:
                    myobj.divition();
                    break;
                case 5:
                    System.out.println("thank for visiting");
                    break;

                default:
                    System.out.println("pressing wrong key!\n Try again");
                    break;
            }

        } while (choice != 5);
    }

}
