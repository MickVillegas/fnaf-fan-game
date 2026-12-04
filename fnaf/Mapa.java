package fnaf;

import java.util.Iterator;

public class Mapa {

	int habitaciones[] = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

	public void cambioHabitación(int camara, int id) {
		dejarHabitacion(id);
		habitaciones[camara] = id;
	}
	
	public void dejarHabitacion(int x) {
		for (int i = 0; i < habitaciones.length; i++) {
			if(habitaciones[i] == x) {
				habitaciones[i] = 0;
				break;
			}
		}
	}
	
	
}
