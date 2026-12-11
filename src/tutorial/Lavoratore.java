package tutorial;

public class Lavoratore extends Persona {
	float stipendio = 1500;
	String lavoro = "Operaio";
	
	void stampaLavoro() {
		System.out.println("Il mio lavoro da " + lavoro + " mi fa guadagnare " + stipendio);
	}
}
