package servicios;

import controladores.Inicio;

public class MenuGerenciaImplementacion implements MenuInterfaz{

	@Override
	public void mostrarMenu() {
		System.out.println("·······Menu Gerencia·······");
		System.out.println("······Elija su opción······");
		System.out.println("···························");
		System.out.println("1) Guardar Ventas··········");
		System.out.println("2) Nuevo Pedido············");
		System.out.println("3) Volver al menú principal··");
	}

	@Override
	public boolean funcionarMenu(byte opcion) {
		
		boolean esCerrado = false;
		switch(opcion) {
		
		case 1: 
			//Guardar Ventas
			break;
		case 2: 
			//Nuevo Pedido
			break;
		case 3: 
			System.out.println("Volviendo al menú principal");
			break;
			
			default:
				System.out.println("La opcion no es valida");
		
			
		}
		return esCerrado;
	}

	@Override
	public byte recogerOpcion() {
		byte opcion = Inicio.sc.nextByte();
		return opcion;
	}

}

