import java.util.Scanner;

public class grades {
    public static void main (String[] args)
    {

        Scanner ob = new Scanner(System.in);

        System.out.println("PLease enter your test score: ");
        int score = ob.nextInt();

        if (score < 0 || score > 100){
            System.out.println("Invalid Score");
        }
        else if (score >= 97){
            System.out.println("A+");
        }
        else if (score >= 93){
            System.out.println("A");
        }
        else if (score >= 90){
            System.out.println("A-");
        }
        else if (score >= 87){
            System.out.println("B+");
        }
        else if (score >= 83){
            System.out.println("B");
        }
        else if (score >= 80){
            System.out.println("B-");
        }
        else if (score >= 77){
            System.out.println("C+");
        }
        else if (score >= 73){
            System.out.println("C");
        }
        else if (score >= 70){
            System.out.println("C-");
        }
        else if (score >= 67){
            System.out.println("D+");
        }
        else if (score >= 63){
            System.out.println("D");
        }
        else if (score >= 60){
            System.out.println("D-");
        }
        else {
            System.out.println("F");
        }
    }
}
