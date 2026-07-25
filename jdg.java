import java.io.Console;
import java.util.Scanner;
class jdg{
public static void main(String[] args){
	
	Scanner sc=new Scanner(System.in);
	Console console=System.console();
	String secretWord;
	
	Char[] password= console.readPassword("Enter secret Word");
	secretWord=new String(password).toUpperCase();
	
	System.out.println("=================WORD GURSS GAME=================");
	System.out.println("Hint:");
	System.out.println("-> String Letter: "+secretWord.charAt(0));
	System.out.println("-> Enter Letter: "+secretWordAt(secretWord.length()-1));
	System.out.println("-> Total Letters: "+secretWord.length());

	System.out.print("\nGuess the Word:");
	String guess=sc.next().toUpperCase();
	
	if(guess.equals(secretWord)){
	System.out.println("\nCongratulations!");
	System.out.println("Correct Answer.");
	System.out.println("You Won");
	}
	else{
	System.out.println("\nWrong Guess");
	System.out.println("Correct Answer: "+secretWord);
	System.out.println("Better luck next time");
	}


}}