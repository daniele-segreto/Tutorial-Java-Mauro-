package tutorial;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Random;

public class Main {

	public static void main(String[] args) {
		// Print
		System.out.println("-----PRIMI MESSAGGI-----");
		System.out.println("Primo messaggio");
		System.out.println("Secondo messaggio");
		
		
		System.out.println("---------------");
		
		
		// Le Variabili
		System.out.println("-----LE VARIABILI-----");
		int numero = 0;
		System.out.println(numero);
		numero = 500;
		System.out.println(numero);
		
		String parola;
		parola = "Ciao Mondo";
		System.out.println("La mia frase è: " + parola);
		
		
		System.out.println("---------------");
		
		
		// Gli Input
		
		/* Scanner scanner = new Scanner(System.in);
		System.out.println("GLI INPUT");
		System.out.println("Inserisci il tuo nome: ");
		String nome;
		nome = scanner.nextLine();
		System.out.println("Ciao " + nome);
		
		System.out.println("Inserisci la tua età: ");
		int eta;
		eta = scanner.nextInt();
		System.out.println("Hai " + eta + " anni."); */
		
		
		System.out.println("---------------");
		
		
		// Gli Operatori
		System.out.println("-----GLI OPERATORI-----");
		int numero2 = 15;
		numero2 = numero2 - 5;
		System.out.println(numero2);
		// +, -, /, *, %, ++, --
		
		float num = 15;
		num = (float)num / 4;
		System.out.println(num);
		
		
		System.out.println("---------------");
		
		
		// "If" Statement
		System.out.println("-----IF STATEMENT-----");
		int age = 19;
		if (age > 18) {
			System.out.println("La tua età è maggiore di 18");
		} else if (age == 18) {
			System.out.println("Età esattamente uguale a 18");
		} else {
			System.out.println("Età minore di 18");
		}
		
		
		System.out.println("---------------");
		
		
		// Generare Numeri Random
		System.out.println("-----GENERARE NUMERI RANDOM-----");
		Random random = new Random();
		int a = random.nextInt(); // random qualsiasi
		System.out.println(a);
		
		
		int b = random.nextInt(10) +1; // random da 0 a 9 (i numeri partono da 0| +1 per fare da 1 a 10)
		System.out.println(b);
		
		double x = random.nextDouble(); // numero double casuale/random
		System.out.println(x);
		
		boolean y = random.nextBoolean(); // booleano casuale/random
		System.out.println(y);
		
		
		System.out.println("---------------");
		
		
		// "Switch" Statement
		System.out.println("-----SWITCH STATEMENT-----");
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
		
		
		System.out.println("---------------");
		
		
		// Operatori Logici: &&, ||, !
		System.out.println("-----OPERATORI LOGICI-----");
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
		
		
		System.out.println("---------------");
		
		System.out.println("Inserisci un valore numerico: ");
		Scanner input3 = new Scanner(System.in);
		int scelta = input3.nextInt();
		
		if (scelta == 0 || scelta ==1) {
			System.out.println("Hai vinto");
		}
		else {
			System.out.println("Hai perso");
		}
		
		
		System.out.println("---------------");
		
		System.out.println("Inserisci un altro valore numerico: ");
		Scanner input4 = new Scanner(System.in);
		int scelta2 = input4.nextInt();
		
		if (scelta2 != 0 || scelta2 !=1) {
			System.out.println("Hai vinto");
		}
		else {
			System.out.println("Hai perso");
		}
		
		
		System.out.println("---------------");
		
		
		// Ciclo For
		System.out.println("-----CICLO FOR-----");
		for (int i=0; i < 10; i++) {
			System.out.println(i);
		}
		System.out.println("Auguri: i (fuori dal ciclo)");
		
		System.out.println("---------------");
		
		for (int w=10; w > 0; w--) {
			System.out.println(w);
		}
		System.out.println("Auguri: w (fuori dal ciclo)");
		
		System.out.println("---------------");
		
		for (int z=10; z > 0; z=z-2) { // decrementiamo di 2
			System.out.println(z);
		}
		System.out.println("Auguri: z (fuori dal ciclo)");
		
		
		System.out.println("---------------");
		
		
		// Ciclo While e Do While
		System.out.println("-----CICLO WHILE E DO WHILE-----");
		Scanner input5 = new Scanner(System.in);
		String inputUtente = "n";
		
		do {
			System.out.println("Inserisci il carattere n per uscire da questo ciclo");
			inputUtente = input.next();
		} while (!inputUtente.equalsIgnoreCase("n"));
		
		System.out.println("---------------");
		
		/* String inputUtente = "";
		// finchè l'utente non ha inserito la lettera "n" (ignorando maiuscole e minuscole)...
		// ...non uscire dal ciclo
		while(!inputUtente.equalsIgnoreCase("n")) {
			System.out.println("Inserisci il carattere n per uscire da questo ciclo");
			inputUtente = input.next();
		} */
		
		
		System.out.println("---------------");
		
		
		// Array
		System.out.println("-----ARRAY-----");
		String[] colori = {"Giallo", "Rosso", "Blu"};
		System.out.println(colori[1]); // Rosso
		colori[1] = "Verde"; // sostituisco Rosso con Verde
		System.out.println(colori[1]); // Verde
		
		System.out.println("---------------");
		
		// Dichiara e crea un array di 3 elementi (inizialmente null)
		String[] colors = new String[3];
		colors[0] = "Giallo";
		colors[1] = "Rosso";
		colors[2] = "Blu";
		System.out.println(colors[2]); // Blu
		
		System.out.println("---------------");
		
		for (int i = 0; i < colors.length; i++) {
			System.out.println(colors[i]); // Stampa tutti gli elementi dell'array
		}
		
		
		System.out.println("---------------");
		
		
		// Array Bidimensionali (Matrici)
		System.out.println("-----ARRAY BIDIMENSIONALI (MATRICI)-----");
		int[][] numeri = { {1, 2, 3, 4}, {5, 6, 7, 8, 9}, {10} };
		System.out.println(numeri[1][3]); // numero 8 ( 2° array = [1] / 4° elemento = [3] )
		System.out.println(numeri[2][0]); // numero 10
		
		numeri[2][0] = 20;
		System.out.println(numeri[2][0]); // era 10, adesso + 20
		System.out.println("---------------");
		
		for (int i = 0; i < numeri.length; i++) {
			for (int j = 0; j < numeri[i].length; j++) {
				System.out.print(numeri[i][j]);
			}
			System.out.println();
		}
		
		
		System.out.println("---------------");
		
		
		// Break e Continue
		System.out.println("-----BREAK E CONTINUE-----");
		for (int i = 0; i < 10; i++) {
			
			if (i == 2) {
				continue; // quando i è uguale a 2, salta questa posizione del ciclo (skippala)
				// più precisamente: salta il resto del ciclo per i == 2 e va all'iterazione successiva
			}
			
			System.out.println(i);
			
			if (i == 5) {
				break; // quando i è uguale a 5, esce dal ciclo (lo interrompe)
				// più precisamente: esce subito dal ciclo dopo aver stampato 5
			}
		}
		
		
		System.out.println("---------------");
		
		
		// Metodi sulle Stringhe
		System.out.println("-----METODI SULLE STRINGHE-----");
		String nome = "Mario";
		String nome2 = "";
		String nome3 = "    M a  rio    "; // per testare il metodo trim()
		
		boolean risultato1 = nome.equals("Mario");
		System.out.println(risultato1); // true
		
		boolean risultato2 = nome.equals("mario");
		System.out.println(risultato2); // false
		
		boolean risultato3 = nome.equalsIgnoreCase("mario");
		System.out.println(risultato3); // true: ingora il "case sensitive"
		
		int risultato4 = nome.length();
		System.out.println(risultato4); // 5: lunghezza del nome Mario
		
		boolean risultato5 = nome.isEmpty();
		System.out.println(risultato5); // false: la variabile non è vuota (contiene un valore)
		
		boolean risultato6= nome2.isEmpty();
		System.out.println(risultato6); // true: la variabile è vuota (non contiene un valore)
		
		char risultato7 = nome.charAt(2);
		System.out.println(risultato7); // r: lettera all'indice 2 (terza lettera)
		
		char risultato8 = nome.charAt(4);
		System.out.println(risultato8); // o: lettera all'indice 4 (quinta lettera)
		
		int risultato9 = nome.indexOf("r");
		System.out.println(risultato9); // 2: indice della lettera "r"
		
		int risultato10 = nome.indexOf("f");
		System.out.println(risultato10); // -1: la lettera "f" non è presente
		
		String risultato11 = nome3.trim();
		System.out.println(risultato11); // M a  rio: elimina gli spazi al di fuori delle lettere (gli spazi tra una lettera e l'altra rimangono)
		
		String risultato12 = nome.replace("r", "l");
		System.out.println(risultato12); // Malio: tutte le lettere "r" verranno sostituite dalla lettera "l"
		
		String risultato13 = nome.toUpperCase();
		System.out.println(risultato13); // MARIO: tutto in maiuscolo
		
		String risultato14 = nome.toLowerCase();
		System.out.println(risultato14); // mario: tutto in minuscolo
		
		
		System.out.println("---------------");
		
		
		// ArrayList
		System.out.println("-----ARRAYLIST-----");
		ArrayList<String> colorix = new ArrayList<String>();
		colorix.add("Blu");
		colorix.add("Rosso");
		colorix.add("Giallo");
		
		colorix.set(1, "Verde"); // sostituisce "Rosso" (indice 1) con "Verde"
		colorix.remove(1); // rimuove "Verde" (indice 1)
		
		// colorix.clear(); // elimina tutti gli elementi all'interno dell'ArrayList
		
		for (int i = 0; i < colorix.size(); i++) {
			System.out.println(colorix.get(i));
		}
		
		
		System.out.println("---------------");
		
		
		// Ciclo For-Each
		System.out.println("-----CICLO FOR-EACH-----");
		for(String i : colorix) {
			System.out.println(i);
		}
		
		int[] numerix = {1, 2, 3, 4, 5};
		for(int i : numerix) {
			System.out.println(i);
		}
		
		
		System.out.println("---------------");
		
		
		// Variabili "final"
		System.out.println("-----VARIABILI FINAL-----");
		final float PI = 3.14f;
		// PI = 5; // è una costante (final), non può essere riassegnata
		System.out.println(PI);
		
		
		System.out.println("---------------");
		
		
		// Metodi (*1)
		System.out.println("-----METODI-----");
		saluto("Mauro", 25); // chiamo la funziona saluto()
		saluto("Lucia", 40); // posso richiamarla quante volte voglio (con prarametri differenti)
		
		
		System.out.println("---------------");
		
		
		// Restituire Valori con i Metodi (*2)
		System.out.println("-----RESTITUIRE VALORI CON I METODI-----");
		int aa = 5;
		int bb = 10;
		int cc = somma(aa, bb);
		System.out.println(cc);
		
		
		System.out.println("---------------");
		
		
		// OOP (Programmazione ad Oggetti + Costruttori) | (vedi il file: Automobile.java)
		System.out.println("-----PROGRAMMAZIONE AD OGGETTI-----");

		Automobile auto1 = new Automobile("Model S", "Tesla", 2012, 90000.00f, "Blu");
		Automobile auto2 = new Automobile("Panda", "Fiat", 2019, 13000.00f, "Giallo");
		
		Automobile auto3 = new Automobile("Panda", "Fiat");
		Automobile auto4 = new Automobile();
		Automobile auto5 = new Automobile("Fiesta", "Ford", "Grigio");

		// assegno valori a due attributi
		// auto1.modello = "Model S";
		// auto1.marca = "Tesla";

		// leggo e stampo gli attributi
		/* System.out.println("Marca: " + auto1.marca + " | Modello: " + auto1.modello);
		System.out.println("-----COSTRUTTORI-----");
		System.out.println("Marca: " + auto2.marca + " | Modello: " + auto2.modello +
				" | Anno: " + auto2.anno + " | Prezzo: " + auto2.prezzo + " | Colore: " + auto2.colore); */

		// chiamo i metodi
		/* System.out.println("-----METODI-----");
		auto1.guida();
		auto1.frena(); */
		
		// Scope delle Variabili
		System.out.println("-----SCOPE DELLE VARIABILI-----");
		auto1.stampaInfo(); // vedi classe: Automobile.java
		System.out.println("---------------");
		auto2.stampaInfo();
		
		
		System.out.println("---------------");
		
		
		// Costruttori Overloaded
		System.out.println("-----COSTRUTTORI OVERLOADED-----");
		auto3.stampaInfo(); // auto con 2 parametri attivi
		auto4.stampaInfo(); // auto senza parametri attivi (costruttore vuoto)
		auto5.stampaInfo(); // auto con 3 parametri attivi
		
		
		System.out.println("---------------");
		
		
		// Array di Oggetti
		System.out.println("-----ARRAY DI OGGETTI-----");
		int[] numbers = new int[3];
		Squadra[] squadre = new Squadra[3];
		
		squadre[0] = new Squadra("Juventus");
		Squadra squadra1 = new Squadra("Inter");
		squadre[1] = squadra1;
		squadre[2] = new Squadra("Milan");
		
		for(int i=0; i<squadre.length; i++) {
			System.out.println(squadre[i].nome);
		}
		
		
		System.out.println("---------------");
		// Passare Oggetti come Parametro
		System.out.println("-----PASSARE OGGETTI COME PARAMETRO-----");
		Auto auto6 = new Auto("Fiat", "Tipo");
		Garage garage = new Garage();
		Auto auto7 = new Auto("Ford", "Fiesta");
		
		garage.parcheggia(auto6); // Hai parcheggiato una Fiat Tipo
		garage.parcheggia(auto7); // Hai parcheggiato una Ford Fiesta
		
		
		System.out.println("---------------");
		
		
		// Ereditarietà
		System.out.println("-----EREDITARIETA'-----");
		
		Studente stu1 = new Studente();
		stu1.cammina(); // Stai camminando
		
		Lavoratore lavoratore1 = new Lavoratore();
		lavoratore1.cammina(); // Stai camminando
		
		stu1.stampaVoti(); // 7.5
		lavoratore1.stampaLavoro(); // Il mio lavoro da operaio mi fa guadagnare 1500.0 euro
		
		
		System.out.println("---------------");
		
		
		// Overriding dei Metodi
		System.out.println("-----OVERRIDING DEI METODI-----");
		Studente st1 = new Studente();
		st1.stampaInfo();
		
		
		System.out.println("---------------");
		
		
		// Classi "abstract"
		System.out.println("-----CLASSI ABSTRACT-----");
		
		Macchina macchina1 = new Macchina();
		macchina1.accellera();
		
		// E' impossibile istanziare un oggetto della classe veicolo (perchè è una classe di tipo abstract)
		// Veicolo veicolo1 = new Veicolo();
		
		
		System.out.println("---------------");
	}
	
	// funzione saluto (*1)
	static void saluto(String stringa, int eta) { // siamo fuori dal main
		System.out.println("Ciao " + stringa + "! Hai " + eta + " anni.");
	}
	
	// metodo somma (*2)
	static int somma(int x, int y) {
		int zz = x + y;
		return zz; // è la stessa cosa di fare solo return x + y; (che è anche meglio)
	}

}
