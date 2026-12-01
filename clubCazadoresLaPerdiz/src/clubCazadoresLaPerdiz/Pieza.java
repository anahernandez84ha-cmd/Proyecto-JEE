package clubCazadoresLaPerdiz;

public class Pieza {

	
	private String especie;
	private double peso;
	private Cazador cazador;
	
	public Pieza(String especie, double peso, Cazador cazador) {
		this.especie = especie;
		this.peso = peso;
		this.cazador = cazador;
		cazador.sumarPieza();
	}

	public String getEspecie() {
		return especie;
	}

	public void setEspecie(String especie) {
		this.especie = especie;
	}

	public double getPeso() {
		return peso;
	}

	public void setPeso(double peso) {
		this.peso = peso;
	}

	public Cazador getCazador() {
		return cazador;
	}

	public void setCazador(Cazador cazador) {
		this.cazador = cazador;
	}

	@Override
	public String toString() {
		return "Pieza [especie=" + especie + ", peso=" + peso + ", cazador=" + cazador + "]";
	}
	
	
	
}
