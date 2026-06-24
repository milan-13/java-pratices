import java.util.Scanner;

class bank {
    public static double intrest = 0.05;
    private double bank_acc;
    public double ballence;

    public static double set_intrest(double inter) {
        return intrest = inter;
    }

    bank(double bank_acc, double ballence) {
        this.ballence = ballence;
        this.bank_acc = bank_acc;

    }

    public void add_balence(Scanner sc) {
        System.out.println("add amount:");
        double new_val = sc.nextInt();

        ballence = ballence + new_val;

    }

    public void w_ballence(Scanner sc) {

        System.out.println("withdow amount:");
        double withdow = sc.nextInt();

        if (ballence >= withdow) {
            ballence = ballence - withdow;
        } else {
            System.out.println("insufficient balance");
        }
    }

    public void printall() {
        System.out.println("account number:" + bank_acc);
        System.out.println("balance:" + ballence);
        System.out.println("interest rate:" + intrest * 100 + "%");

    }

}

public class banking_system {
    public static void main(String[] args) {
        bank myobj = new bank(123, 30000);
        Scanner sc = new Scanner(System.in);
        int option;
        do {
            System.out.println("**************************");

            System.out.println("choose an option:");
            System.out.println("1:dasbord:");
            System.out.println("2:widthow:");
            System.out.println("3:addbalance:");
            System.out.println("4:exit");
               System.out.print(" entered here: " );

            option = sc.nextInt();
           
            switch (option) {
                case 1:

                    myobj.printall();

                    break;
                case 2:

                    myobj.w_ballence(sc);
                    myobj.printall();
                    break;
                case 3:

                    myobj.add_balence(sc);
                      myobj.printall();
                    break;
                    case 4:
                        System.out.print("thank for comeing");
                        break;

                default:
                    System.out.println("invalid option");
                    break;
            }
        } while (option != 4);

    }

}