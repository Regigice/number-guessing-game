import java.util.Random;
import java.util.Scanner;
public class Main {

    //while loop = repeat some code forever
    //             while some condition remains true
    //             if the condition is no longer true then we skip through while loop and go through the program



    public static void main(String[] args){

       Random random = new Random();
       Scanner scanner = new Scanner(System.in);

       int guess;
       int attempts = 0;
       int randomNumber = random.nextInt(1, 11);

       System.out.println("Number guessing game");
       System.out.println("Guess a number between 1-10");

       do{

           System.out.print("Enter a guess: ");
           guess = scanner.nextInt();
           attempts++;

           if(guess<randomNumber){

               System.out.println("too LOW try again");
           }

           else if(guess>randomNumber){

               System.out.println("too HIGH  try again");

           }

           else{

               System.out.println("Correct!, the number was " + randomNumber);
               System.out.println("# of attempts: " + attempts);
           }
       }while(guess != randomNumber);


       scanner.close();




    }
}
