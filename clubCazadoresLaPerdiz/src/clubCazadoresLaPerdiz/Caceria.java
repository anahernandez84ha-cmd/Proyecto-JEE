package clubCazadoresLaPerdiz;

import java.util.ArrayList;

public class Caceria {

	
	private String fecha;
	private String lugar;
	private String tipo;
	private ArrayList<Cazador> participantes;
	private ArrayList<Pieza> piezasCobradas;
	
	public Caceria(String fecha, String lugar, String tipo) {
		super();
		this.fecha = fecha;
		this.lugar = lugar;
		this.tipo = tipo;
		this.participantes = new ArrayList<>();
		this.piezasCobradas = new ArrayList<>();
	}
	
	
	public String getFecha() {
		return fecha;
	}


	public void setFecha(String fecha) {
		this.fecha = fecha;
	}


	public String getLugar() {
		return lugar;
	}


	public void setLugar(String lugar) {
		this.lugar = lugar;
	}


	public String getTipo() {
		return tipo;
	}


	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public void setPiezasCobradas(ArrayList<Pieza> piezasCobradas) {
		this.piezasCobradas = piezasCobradas;
	}


	public void setParticipantes(ArrayList<Cazador> participantes) {
		this.participantes = participantes;
	}


	public void anadirParticipante(Cazador cazador) {
		participantes.add(cazador);
	}
	
	public void registrarPieza(Pieza pieza) {
		piezasCobradas.add(pieza);
	}
	
	public ArrayList<Cazador> getParticipantes(){
		return participantes;
	}
	
	public ArrayList<Pieza> getPiezasCobradas(){
		return piezasCobradas;
	}


	@Override
	public String toString() {
		return "Caceria [fecha=" + fecha + ", lugar=" + lugar + ", tipo=" + tipo + ", participantes=" + participantes
				+ ", piezasCobradas=" + piezasCobradas.size() + "]";
	}
	
	
}
