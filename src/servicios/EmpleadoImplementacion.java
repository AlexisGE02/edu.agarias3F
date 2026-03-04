package servicios;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;

import controladores.Inicio;
import entidades.Venta;

public class EmpleadoImplementacion {

	
	/**
	 * Crea una venta pide y añade 
	 */
	public void aniadirVenta() {
		
		Venta nuevaVenta = new Venta();
		System.out.println("¿De cuánto ha sido el importe de la venta? (0,00)");
		float importeIntroduciodo = Inicio.sc.nextFloat();
		nuevaVenta.setImporte(importeIntroduciodo);
		Inicio.listaVentas.add(nuevaVenta);
		System.out.println("Venta añadida correctamente");
		
			
		}
	
	
	public void calcularTotalVentasDiarias() {
		System.out.println("Introduzca la fecha del día (dd-mm-aaaa)\ndel que quiere calcular el total de ventas");
		String fechaIntroducidaStr = Inicio.sc.next();
		
		String diaStr = fechaIntroducidaStr.split("-")[0];
		String mesStr = fechaIntroducidaStr.split("-")[1];
		String anioStr = fechaIntroducidaStr.split("-")[2];
		
		String fechaIntroducidaFormateada = anioStr+"-"+mesStr+"-"+diaStr;
		
//		int diaInt = Integer.parseInt(diaStr);
//		int mesInt = Integer.parseInt(mesStr);
//		int anioInt = Integer.parseInt(anioStr);
//		LocalDate fechaIntroducida = LocalDate.of(anioInt, mesInt, diaInt);
		
		ArrayList<Venta> listaVentasDia = new ArrayList<>();
		boolean existeDia = false;
			for (Venta v : Inicio.listaVentas) {
				LocalDate fechaDia = v.getFechaVenta().toLocalDate();
				String fechaDiaStr = fechaDia.toString();
				
				if(fechaDiaStr.equals(fechaIntroducidaFormateada)) {
					listaVentasDia.add(v);
					existeDia = true;
				}
				if(!existeDia) {
					System.out.println("En el dia Introducido no se realizó ninguna venta, o no existen registros");
				}
				
			}
		float totalVentas = 0;
		LocalTime tiempoTranscurrido;
		ArrayList<Venta> listaVentasOrdenada = new ArrayList<>(listaVentasDia);
			if(!listaVentasDia.isEmpty()) {
				for (Venta v : listaVentasDia) {
					totalVentas += v.getImporte();
				}
				listaVentasOrdenada.sort(Comparator.comparing(Venta::getFechaVenta));
				Venta primeraVenta = listaVentasOrdenada.getFirst();
				Venta ultimaVenta = listaVentasOrdenada.getLast();
				LocalTime horaPrimeraVenta = primeraVenta.getFechaVenta().toLocalTime();
				LocalTime horaUltimaVenta = ultimaVenta.getFechaVenta().toLocalTime();
				LocalTime diferenciaHorasVentas = horaUltimaVenta.minusHours(horaPrimeraVenta.getHour()).minusMinutes(horaPrimeraVenta.getMinute()).minusSeconds(horaPrimeraVenta.getSecond());
				tiempoTranscurrido = diferenciaHorasVentas;
				String horasTranscurridas = tiempoTranscurrido.toString().split(":")[0];
				String minutosTranscurridos = tiempoTranscurrido.toString().split(":")[1];
				String segundosTranscurridos = tiempoTranscurrido.toString().split(":")[2];
				System.out.println("Total ventas: "+totalVentas+" euros");
				System.out.println("Tiempo transcurrido: "+horasTranscurridas+" horas "+minutosTranscurridos+" minutos y "+segundosTranscurridos+" segundos");
			}
			
			
		}
		
		
		
	}

