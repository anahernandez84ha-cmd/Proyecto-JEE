package clubCazadoresLaPerdiz;

public class Socio extends Persona{

	
	private int numeroSocio;
	private boolean cuotaPagada;
	private String fechaAlta;
	
	public Socio(String nombre, String dni, int numeroSocio, String fechaAlta) {
		super(nombre, dni);
		this.numeroSocio = numeroSocio;
		this.cuotaPagada = false;
		this.fechaAlta = fechaAlta;
	}

	

	public int getNumeroSocio() {
		return numeroSocio;
	}



	public void setNumeroSocio(int numeroSocio) {
		this.numeroSocio = numeroSocio;
	}



	public boolean isCuotaPagada() {
		return cuotaPagada;
	}



	public void setCuotaPagada(boolean cuotaPagada) {
		this.cuotaPagada = cuotaPagada;
	}



	public String getFechaAlta() {
		return fechaAlta;
	}



	public void setFechaAlta(String fechaAlta) {
		this.fechaAlta = fechaAlta;
	}



	@Override
	public String toString() {
		return super.toString()+"Socio [numeroSocio=" + numeroSocio + ", cuotaPagada=" + cuotaPagada + ", fechaAlta=" + fechaAlta + "]";
	}
	
	
}
