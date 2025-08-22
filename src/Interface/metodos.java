package Interface;

import java.util.List;

import Dominio.Clientes;

public interface metodos {
	
	public void guardar(Clientes clientes);
	
	public List<Clientes> mostrar();
	
	public Clientes consultarS(int nCuenta);
	
	public void depEfe(int nCuenta, Clientes clientes);
	
	public void retiro(int nCuenta);

}
