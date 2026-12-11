package tutorial;

public class Studente extends Persona {
	int matricola = 9348;
	String classe = "2A";
	float mediaVoti = 7.5f;
	
	void stampaVoti() {
		System.out.println(mediaVoti);
	}
}
