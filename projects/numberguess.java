package projects;
import java.util.Scanner;
import java.util.Random;
public class numberguess {
    public static void main(String[] args) {
        Random rand = new Random();
        Scanner sc = new Scanner(System.in);
        System.out.println("--------------------");
        System.out.println("NUMBER GUESSING GAME");
        System.out.println("--------------------");
        System.out.print("Enter the min number: ");
        int min = sc.nextInt();
        System.out.print("Enter the max number: ");
        int max = sc.nextInt();
        int Rand = rand.nextInt(min,max+1);
        int Attempt = 1 ;
        System.out.printf("Enter your Guess between %d - %d: ",min,max);
        int guess = sc.nextInt();
        while (guess != Rand) {
            
            if (guess > Rand) {
                System.out.print("number is too high, try again: ");
                guess = sc.nextInt();
            }
            else if (guess < Rand) {
                System.out.print("number is too low, try again: ");
                guess = sc.nextInt();
            }
            Attempt ++;
        }
        System.out.println("You guessed the right number, the answer is "+ Rand);
        System.out.println("no of Attempts is "+Attempt);
        }
    }

