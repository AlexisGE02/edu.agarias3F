package servicios;

public interface MenuInterfaz {
	
	/**
	 * Muestra las opciones del menú por consola
	 * @author alexis
	 */
	public void mostrarMenu();
	
	/**
	 * Ejecuta la lógica elegida en el menú filtrando por la opción
	 * @author alexis
	 */
	public boolean funcionarMenu(byte opcion);
	
	/**
	 * Recoge la opción del usuario
	 * @return byte
	 */
	public byte recogerOpcion();

}
