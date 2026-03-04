 package controladores;

import java.util.ArrayList;
import java.util.Scanner;

import entidades.Venta;
import servicios.MenuImplementacion;

/**
  * Clase controladora de la aplicación, muestra el menú principal 
  * y controla la aejecucíon principal de la aplicacíon
  * @author alexis
  */
public class Inicio {

	
	public static Scanner sc = new Scanner(System.in);
	public static MenuImplementacion mi = new MenuImplementacion();
	public static ArrayList<Venta> listaVentas = new ArrayList<>();
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		boolean esCerrado = false;
		do {
			mi.mostrarMenu();
			byte opcion = mi.recogerOpcion();
			esCerrado = mi.funcionarMenu(opcion);
		}while(!esCerrado);
		
		
	}

}
