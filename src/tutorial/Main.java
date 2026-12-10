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
		
		
		// Generare Numeri Random
		Random random = new Random();
		int a = random.nextInt(); // random qualsiasi
		System.out.println(a);
		
		int b = random.nextInt(10) +1; // random da 0 a 9 (i numeri partono da 0| +1 per fare da 1 a 10)
		System.out.println(b);
		
		double x = random.nextDouble(); // numero casuale Double
		System.out.println(x);
		
		boolean y = random.nextBoolean();
		System.out.println(y);
		
		
		// "Switch" Statement
		int giorno = 0;
		System.out.println("Inserisci un valore da 1 a 7: ");
		Scanner input = new Scanner(System.in);
		giorno = input.nextInt();
		
		switch (giorno) {
			case 1:
				System.out.println("Lunedi");
				break;
			case 2:
				System.out.println("Martedi");
				break;
			case 3:
				System.out.println("Mercoledi");
				break;
			case 4:
				System.out.println("Giovedi");
				break;
			case 5:
				System.out.println("Venerdi");
				break;
			case 6:
				System.out.println("Sabato");
				break;
			case 7:
				System.out.println("Domenica");
				break;
			default:
				System.out.println("Input invalido");
				break;
		}
		
		
		// Operatori Logici: &&, ||, !
		System.out.println("Inserisci la tua età: ");
		Scanner input2 = new Scanner(System.in);
		int eta = input2.nextInt();
		
		if (eta >= 0 &&  eta < 19) {
			System.out.println("Sei un adolescente");
		}
		else if (eta > 18 && eta < 65) {
			System.out.println("Sei un adulto");
		}
		else if (eta > 65) {
			System.out.println("Sei un anziano");
		}
		
		System.out.println("Inserisci un valore numerico: ");
		Scanner input3 = new Scanner(System.in);
		int scelta = input3.nextInt();
		
		if (scelta == 0 || scelta ==1) {
			System.out.println("Hai vinto");
		}
		else {
			System.out.println("Hai perso");
		}
		
		System.out.println("Inserisci un altro valore numerico: ");
		Scanner input4 = new Scanner(System.in);
		int scelta2 = input4.nextInt();
		
		if (scelta2 != 0 || scelta2 !=1) {
			System.out.println("Hai vinto");
		}
		else {
			System.out.println("Hai perso");
		}
		
		
		// Ciclo For
		for (int i=0; i < 10; i++) {
			System.out.println(i);
		}
		System.out.println("Auguri: i (fuori dal ciclo)");
		
		for (int w=10; w > 0; w--) {
			System.out.println(w);
		}
		System.out.println("Auguri: w (fuori dal ciclo)");
		
		for (int z=10; z > 0; z=z-2) { // decrementiamo di 2
			System.out.println(z);
		}
		System.out.println("Auguri: z (fuori dal ciclo)");
		
		
		// Ciclo While e Do While
		Scanner input5 = new Scanner(System.in);
		String inputUtente = "n";
		
		do {
			System.out.println("Inserisci il carattere n per uscire da questo ciclo");
			inputUtente = input.next();
		} while (!inputUtente.equalsIgnoreCase("n"));
		
		/* String inputUtente = "";
		// finchè l'utente non ha inserito la lettera "n" (ignorando maiuscole e minuscole)...
		// ...non uscire dal ciclo
		while(!inputUtente.equalsIgnoreCase("n")) {
			System.out.println("Inserisci il carattere n per uscire da questo ciclo");
			inputUtente = input.next();
		} */
		
	}

}
