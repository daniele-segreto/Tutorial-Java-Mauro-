package tutorial;
import java.util.Scanner;
import java.util.Random;

public class Main {

	public static void main(String[] args) {
		// Print
		System.out.println("Primo messaggio");
		System.out.println("Secondo messaggio");
		
		
		// Le Variabili
		int numero = 0;
		System.out.println(numero);
		numero = 500;
		System.out.println(numero);
		
		String parola;
		parola = "Ciao Mondo";
		System.out.println("La mia frase è: " + parola);
		
		
		// Gli Input
		/* Scanner scanner = new Scanner(System.in);
		
		System.out.println("Inserisci il tuo nome: ");
		String nome;
		nome = scanner.nextLine();
		System.out.println("Ciao " + nome);
		
		System.out.println("Inserisci la tua età: ");
		int eta;
		eta = scanner.nextInt();
		System.out.println("Hai " + eta + " anni."); */
		
		
		// Gli Operatori
		int numero2 = 15;
		numero2 = numero2 - 5;
		System.out.println(numero2);
		// +, -, /, *, %, ++, --
		
		float num = 15;
		num = (float)num / 4;
		System.out.println(num);
		
		
		// Java "if" Statement
		int age = 19;
		if (age > 18) {
			System.out.println("La tua età è maggiore di 18");
		} else if (age == 18) {
			System.out.println("Età esattamente uguale a 18");
		} else {
			System.out.println("Età minore di 18");
		}

	}

}
