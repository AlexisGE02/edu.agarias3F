package servicios;

import controladores.Inicio;

public class MenuEmpleadoImplementacion implements MenuInterfaz{
EmpleadoImplementacion ei = new EmpleadoImplementacion();
	@Override
	public void mostrarMenu() {
		System.out.println("·············Menu Empleado············");
		System.out.println("············Elija su opción···········");
		System.out.println("······································");
		System.out.println("1) Calcular total ventas del día······");
		System.out.println("2) Añadir Venta·······················");
		System.out.println("3) Volver al menú principal··");
	}

	@Override
	public boolean funcionarMenu(byte opcion) {
		
		boolean esCerrado = false;
		switch(opcion) {
		
		case 1: 
			ei.calcularTotalVentasDiarias();
			break;
		case 2: 
			ei.aniadirVenta();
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
