package projects;
    // questions array[] done 
    // options array[][] done 
    // declare variables done 
    // welcome message done 
    // question(loop) done
    // options done(difficulty medium)
    // guess from user done  
    // check our guess 
    // display final score

/**                      
 * quizgame             
 */
import java.util.Scanner;
public class quizgame {
    public static void main(String[] args) {
        String Questions[] = {"Who is the most richest person in the world:",
                              "Who is the goat in football:",
                              "Who is the goat in cricket:",
                              "How much WC trophies did the goat(football) earned:"};
        
        String Options[][] = {{"1. Elon musk","2. Jeff bezos","3. Bill gates ","4. Ambani"},
                             {"1. Ronaldo", "2. Maradona", "3. Neymar","4. Messi"},
                             {"1. Babar azam","2. Virat Kohli","3. Rizwan","4. nasim shah"},
                             {"1. 0","2. 1","3. 2","4. 3"}};
        int answers [] = {1,4,2,2};
        int Score = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("-------------------------");
        System.out.println("Welcome to the quiz game");
        System.out.println("-------------------------");
        for(int i = 0 ; i < Questions.length ; i++){
            System.out.println(Questions[i]);
            for(int j = 0 ; j < Options.length ; j++){
                System.out.println(Options[i][j]);
            }
            System.out.print("Enter your Guess:");
            int guess = sc.nextInt();
            if (guess == answers[i]) {
                System.out.println("--------");
                System.out.println("CORRECT");
                System.out.println("--------");
                Score = Score + 1;
            }
            else{
                System.out.println("-------");
                System.out.println("WRONG");
                System.out.println("-------");
            }
            System.out.println("Your Score is: "+ Score);
        }
    }
}