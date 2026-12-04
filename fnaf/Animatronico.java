package fnaf;

public class Animatronico extends Thread{

	String nombre;
	int id;
	int dificultad;
	boolean activo = false;
	Mapa m;
	
	Animatronico(String n, int id, int d, Mapa m){
		this.nombre = n;
		this.id = id;
		this.dificultad = d;
		this.m = m;
	}
	
	public int getIdd() {
		return this.id;
	}
	
	public boolean getActivo() {
		return this.activo;
	}
	
	public void animatronicActivo() {
		activo = true;
	}
	
	public void cambiarDeHabitación(int camara, int id) {
		m.cambioHabitación(camara, id);
	}
	
	public void moverse() {
		int mover = (int)(Math.random() * 101);
		if(mover <= dificultad) {
			
		}
	}
}
