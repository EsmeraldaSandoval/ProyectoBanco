package Main;

import java.util.Scanner;

import Dominio.Clientes;
import Implementacion.LogicaMetodos; 


public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner lectura = null;
		
		int numCuenta, menuPrin;
		String nombre;
		String correo;
		float saldo=0;
		float depo, saldoAct, retiro;
		String status;
		
		Clientes clientes;
		
		LogicaMetodos imp = new LogicaMetodos();
		
		do {
			System.out.println("BIENVENIDO ELIJA UNA OPCIÓN");
			System.out.println("1.Alta de Cliente");
			System.out.println("2.Consultar Saldo");
			System.out.println("3.Depósito en efectivo");
			System.out.println("4.Retiro en efectivo");
			System.out.println("5.Salir");
			lectura = new Scanner(System.in);
			menuPrin=lectura.nextInt();
			
			switch (menuPrin) {
			case 1:
				try {
					System.out.println("Ingrese los datos del cliente:");
					System.out.print("Número de cuenta: ");
					lectura = new Scanner(System.in);
					numCuenta = lectura.nextInt();
					
					System.out.print("Nombre del cliente: ");
					lectura = new Scanner(System.in);
					nombre = lectura.nextLine();
					
					System.out.print("Correo electronico: ");
					lectura = new Scanner(System.in);
					correo = lectura.nextLine();
					
					System.out.print("Estatus (Activo---Inactivo): ");
					lectura = new Scanner(System.in);
					status = lectura.nextLine();
					
					//creamos objeto
					clientes = new Clientes(numCuenta, nombre, correo, saldo, status);
					
					//guardamos
					imp.guardar(clientes);
					
				} catch (Exception e) {
					// TODO: handle exception
					System.out.println("Error al guardar");
				}
				
				break;
			case 2:
				if(imp.mostrar().size()>0)
				{
					try {
						System.out.print("Ingresa la cuenta que deseas consultar: ");
						lectura = new Scanner(System.in);
						numCuenta = lectura.nextInt();
						
						clientes = imp.consultarS(numCuenta);
						
			            if (clientes.getStatus().equalsIgnoreCase("Inactivo")) {
			                System.out.println("La cuenta está inactiva.");
			            } else {
			                System.out.println("El cliente es: ");
			                System.out.println(clientes);
			            }
						
					} catch (Exception e) {
						// TODO: handle exception
						System.out.println("Cuenta inválida");
					}
				}else {
					System.out.println("No hay registros");
				}
				break;
			case 3: //deposito en efectivo
				if(imp.mostrar().size()>0) 
				{
				try {
					System.out.print("Ingresa la cuenta a dépositar: ");
					lectura = new Scanner(System.in);
					numCuenta = lectura.nextInt();
					
					clientes = imp.consultarS(numCuenta);
					
					if (clientes.getStatus().equalsIgnoreCase("Inactivo")) {
		                System.out.println("La cuenta está inactiva.");
		            } else {
		            	//ingresar monto
						System.out.print("Monto a dépositar: $");
						lectura = new Scanner(System.in);
						saldo = lectura.nextFloat();
						if (saldo <=0) 
						{
							System.out.println("----------Déposito inválido----------");
						}
						else {
							System.out.println("----------Déposito exitoso----------");
							//actualizar el objeto
							clientes.setSaldo(saldo);
							
							//Actualizar en la lista
							imp.consultarS(numCuenta);
						}
		            }
				  } catch (Exception e) {
					// TODO: handle exception
				   }
				}else {
					System.out.println("No hay registros");
				}
				break;
			case 4: //retiro en efectivo
				if(imp.mostrar().size()>0)
				{
				try {
					System.out.print("Ingresa la cuenta: ");
					lectura = new Scanner(System.in);
					numCuenta = lectura.nextInt();
					
					clientes = imp.consultarS(numCuenta);
					
					if (clientes.getStatus().equalsIgnoreCase("Inactivo")) {
		                System.out.println("La cuenta está inactiva.");
		            }
					else {
						 System.out.print("Monto a retirar: $");
						 lectura = new Scanner(System.in);
						 retiro = lectura.nextFloat();
						 
						    if (retiro <= 0) {
		                        System.out.println("Retiro inválido");
		                    } else if (retiro <= clientes.getSaldo()) {
		                    	clientes.setSaldo(clientes.getSaldo() - retiro);
		                        System.out.println("Retiro exitoso. Saldo disponible: " + clientes.getSaldo());
		    
		                    } else {
		                    	System.out.println("Saldo insuficiente");
		                    }
		                    break;
					}

				} catch (Exception e) 
				{
					// TODO: handle exception
					System.out.println("Registro invalido");
				}
				}else {
					System.out.println("No hay registros");
				}
				
				break;
			case 5:
	
				break;
			}		
		} while (menuPrin!=5);
		}
	}


