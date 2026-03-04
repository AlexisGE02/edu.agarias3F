package servicios;

import controladores.Inicio;

public class MenuImplementacion implements MenuInterfaz{

	@Override
	public void mostrarMenu() {
		System.out.println("····Menu Principal····");
		System.out.println("····Elija su opción···");
		System.out.println("······················");
		System.out.println("1) Menú Empleado······");
		System.out.println("2) Menú Gerencia······");
		System.out.println("3) Cerrar Aplicación··");
	}

	@Override
	public boolean funcionarMenu(byte opcion) {
		
		MenuEmpleadoImplementacion mei = new MenuEmpleadoImplementacion();
		MenuGerenciaImplementacion mgi = new MenuGerenciaImplementacion();
		boolean esCerrado = false;
		switch(opcion) {
		
		case 1: 
			mei.mostrarMenu();
			byte opcion1 = mei.recogerOpcion();
			mei.funcionarMenu(opcion1);
			break;
		case 2: 
			mgi.mostrarMenu();
			byte opcion2 = mgi.recogerOpcion();
			mgi.funcionarMenu(opcion2);
			break;
		case 3: 
			System.out.println("Cerrando Aplicación");
			esCerrado = true;
			break;
			
			default:
				System.out.println("La opcion no es válida");
			
		}
		return esCerrado;
	}

	@Override
	public byte recogerOpcion() {
		byte opcion = Inicio.sc.nextByte();
		return opcion;
	}

}
