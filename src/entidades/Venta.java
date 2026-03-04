package entidades;

import java.time.LocalDateTime;

import controladores.Inicio;

public class Venta {
	
	
	
	public Venta() {
		super();
		if(!Inicio.listaVentas.isEmpty()) {
		int ultimoId = Inicio.listaVentas.getLast().getId();
		this.id = ultimoId++;
		}else {
			this.id=1;
		}
	}


	private int id;
	private float importe;
	private LocalDateTime fechaVenta = LocalDateTime.now();
	

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public float getImporte() {
		return importe;
	}
	public void setImporte(float importe) {
		this.importe = importe;
	}
	public LocalDateTime getFechaVenta() {
		return fechaVenta;
	}
	
	
	@Override
	public String toString() {
		return "Venta [id=" + id + ", importe=" + importe + ", fechaVenta=" + fechaVenta + "]";
	}
	
	
	
}
