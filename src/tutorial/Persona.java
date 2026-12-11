package tutorial;

public class Persona {
	String nome;
	String cognome;
	int eta;
	
	void stampaInfo() {
		System.out.println("Nome: " + nome + " Cognome: " + cognome + " Età: " + eta);
	}
	
	void cammina() {
		System.out.println("Stai camminando");
	}
}
