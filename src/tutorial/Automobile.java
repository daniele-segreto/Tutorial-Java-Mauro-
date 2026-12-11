package tutorial;

public class Automobile {
	// attributi: le caratteristiche della nostra classe
	String modello;
	String marca;
	int anno;
	float prezzo;
	String colore;
	
	//costruttore vuoto
	Automobile() {
		
	}
	
	// costruttore con 3parametri
	Automobile(String mod, String mar, String col) {
		modello = mod;
		marca = mar;
		colore = col;
	}
	
	// costruttore con 2 parametri
	Automobile(String mod, String mar) {
		modello = mod;
		marca = mar;
	}
	
	// costruttore con 5 parametri
	Automobile(String mod, String mar, int a, float pr, String col) {
		modello = mod;
		marca = mar;
		anno = a;
		prezzo = pr;
		colore = col;
	}
	
	// metodi: le azioni/funzioni della nostra classe
	void stampaInfo() {
		System.out.println("");
	    System.out.println("Marca: " + marca);
	    System.out.println("Modello: " + modello);
	    System.out.println("Anno: " + anno);
	    System.out.println("Prezzo: " + prezzo);
	    System.out.println("Colore: " + colore);
	}
	void guida() {
		System.out.println("Stai guidando bene la macchina");
	}
	void frena() {
		System.out.println("Stai frenando");
	}

}
