import java.util.Scanner;
import java.util.ArrayList;

public class student_score_analyzer {
    public static ArrayList<Integer> takescore(Scanner sc, int n) {
        ArrayList<Integer> scores = new ArrayList<>();
        System.out.println("score of each students:");
        for (int i = 0; i < n; i++) {
            String input = sc.nextLine();
            try {
                int score = Integer.parseInt(input);
                scores.add(score);
            } catch (NumberFormatException e) {
                System.out.println("invalid:" + input);
                i--;

            }

        }
        return scores;
        
    }

    public static double avarage (ArrayList<Integer>scores)

    {
        double sum=0;
        for( int score:scores)
        {
            sum+=score;

        }
        return(double)sum/scores.size(); 
    }
    public static void maxnum(ArrayList<Integer>scores)
    {
        int hightest=scores.get(0);
        for(int score:scores)
        {
            if(score>hightest)
            {
                hightest=score;

            }
        }

    System.out.println("higest:"+hightest);
    }
    public static void minnum(ArrayList<Integer>scores)
    {
        int lowest=scores.get(0);
        for(int score:scores)
        {
            if(score<lowest)
            {
                lowest=score;

            }
        }

    System.out.println("lowest:"+lowest);
    }

    public static int countavove(ArrayList<Integer>scores,double avarage)
    {
        int count=0;
        for(int  score:scores)
        {
            if(score>avarage)
            {
                count++;

            }
        }

        return count;
    }
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("total student");
        int n = sc.nextInt();
        sc.nextLine();
        ArrayList<Integer> scores = takescore(sc, n);
       double avg= avarage(scores);
       System.out.println("avarage:"+avg);
       maxnum(scores);
       minnum(scores);
       int ca=countavove(scores, avg);
       System.out.println("count avove avag:"+ca);
       
    }

}
