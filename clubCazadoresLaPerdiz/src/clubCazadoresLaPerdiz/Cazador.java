package clubCazadoresLaPerdiz;

public class Cazador extends Socio{

	
	private String tipoLicencia;
	private int piezasCobradas;
	
	public Cazador(String nombre, String dni, int numeroSocio, boolean cuotaPagada, String fechaAlta,
			String tipoLicencia, int piezasCobradas) {
		super(nombre, dni, numeroSocio, fechaAlta);
		this.tipoLicencia = tipoLicencia;
		this.piezasCobradas = 0;
	}

	public String getTipoLicencia() {
		return tipoLicencia;
	}

	public void setTipoLicencia(String tipoLicencia) {
		this.tipoLicencia = tipoLicencia;
	}

	public int getPiezasCobradas() {
		return piezasCobradas;
	}

	public void setPiezasCobradas(int piezasCobradas) {
		this.piezasCobradas = piezasCobradas;
	}
	
	public void sumarPieza() {
		this.piezasCobradas++;
	}

	@Override
	public String toString() {
		return super.toString()+"Cazador [tipoLicencia=" + tipoLicencia + ", piezasCobradas=" + piezasCobradas + "]";
	}
	
	
}
