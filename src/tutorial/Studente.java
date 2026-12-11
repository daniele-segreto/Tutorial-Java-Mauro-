package tutorial;

public class Studente extends Persona {
	int matricola = 9348;
	String classe = "2A";
	float mediaVoti = 7.5f;
	
	void stampaVoti() {
		System.out.println(mediaVoti);
	}
	
	// Sovrascrive il metodo stampaInfo() della superclasse Persona
	 @Override
	void stampaInfo() {
		System.out.println("Classe: " + classe + " | Matricola: " + matricola + " | Media dei Voti: " + mediaVoti);
	}
}
