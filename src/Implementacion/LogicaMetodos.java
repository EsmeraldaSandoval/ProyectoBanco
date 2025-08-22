package Implementacion;

import java.util.ArrayList;
import java.util.List;

import Dominio.Clientes;
import Interface.metodos;

public class LogicaMetodos implements metodos{
	
	private List<Clientes> lista = new ArrayList<Clientes>();
	

	@Override
	public void guardar(Clientes clientes) {
		// TODO Auto-generated method stub
		boolean bandera = false;
		for (Clientes cli : lista)
		{
			if (cli.getNumCuenta() == clientes.getNumCuenta())
			{
				System.out.println("----------Registro existente----------");
				bandera=true;
				break; //detener el ciclo
			}
		}
		if(!bandera) //bandera == false
		{
			lista.add(clientes);
			System.out.println("----------Registro guardado----------");
	}
		
	}

	@Override
	public List<Clientes> mostrar() {
		// TODO Auto-generated method stub
		return lista;
	}

	@Override
	public Clientes consultarS(int nCuenta) {
		// TODO Auto-generated method stub
		for (Clientes cli : lista) {
			if (cli.getNumCuenta() == nCuenta) {
				if (cli.getStatus().equalsIgnoreCase("Inactivo")) {
	                System.out.println("La cuenta está inactiva.");
	                return null;
	            }
				return cli;
			}
		}
		return null;
	}

	@Override
	public void depEfe(int nCuenta, Clientes clientes) {
		// TODO Auto-generated method stub
		
		
	}

	@Override
	public void retiro(int nCuenta) {
		// TODO Auto-generated method stub
		
	}

}
