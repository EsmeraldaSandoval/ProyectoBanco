package Dominio;

public class Clientes {
	
	private int numCuenta;
	private String nombre;
	private String correo;
	private float saldo;
	private String status;
	
	public Clientes(int numCuenta, String nombre, String correo, float saldo, String status) {
		this.numCuenta = numCuenta;
		this.nombre = nombre;
		this.correo = correo;
		this.saldo = saldo;
		this.status = status;
	}

	@Override
	public String toString() {
		return "Clientes [numCuenta=" + numCuenta + ", nombre=" + nombre + ", correo=" + correo + ", saldo=" + saldo
				+ ", status=" + status + "]\n";
	}

	public int getNumCuenta() {
		return numCuenta;
	}

	public void setNumCuenta(int numCuenta) {
		this.numCuenta = numCuenta;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public float getSaldo() {
		return saldo;
	}

	public void setSaldo(float saldo) {
		this.saldo = saldo;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	
	

	
	
	
	
	

}
