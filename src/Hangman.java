import java.util.Scanner;
import java.util.Random;

public class Hangman {
    public static void main(String[] args) { Scanner input = new Scanner(System.in);
        Random random = new Random();

        String[] words = {"PROJECT", "HAIL", "MARY"};
        int randomWord = random.nextInt(words.length);
        String Hangman = words[randomWord];

        int maxAttempts = 6;
        int incorrectGuesses = 0;
        boolean wordGuessed = false;
        String guessedLetters = "";

        String hangmanDash = "";
        for (int i = 0; i < Hangman.length(); i++) {
            hangmanDash += "_";
        }

        System.out.println("====================");
        System.out.println("Let's Play Hangman!");
        System.out.println("====================");

        while (incorrectGuesses < maxAttempts) {
            int remainingAttempts = Math.max(0, maxAttempts - incorrectGuesses);
            System.out.println("Word: " + hangmanDash);
            System.out.println("Guess: ");
            String guess = input.nextLine().toUpperCase();

            char letter = guess.charAt(0);
            guessedLetters += letter;
            boolean correct = false;

            for (int i = 0; i < Hangman.length(); i++) {
                if (Hangman.charAt(i) == letter) {
                    hangmanDash = hangmanDash.substring(0, i) + letter + hangmanDash.substring(i + 1);
                    correct = true;
                }
            }
            if (correct) {
                System.out.println("Nice!" + guess + "is in the word!");
            } else {
                incorrectGuesses++;
                System.out.println(guess + " isn't in the word.");
            }

            if (hangmanDash.equals(Hangman)) {
                wordGuessed = true;
            }

            if (wordGuessed) {
                System.out.println("Cool! You guessed it: " + Hangman);
            } else {
                System.out.println("Game Over! Womp womp. The word was: " + Hangman);
            }



        }
        input.close();

    }


}
