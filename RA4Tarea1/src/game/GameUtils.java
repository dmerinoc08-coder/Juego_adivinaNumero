package game;

import java.util.Random;

public class GameUtils {
	int min=1;
	int max=100;
	public static int generateRandomNumber(int min, int max) {
	int secretNumber;
	
	secretNumber=((int)Math.random()*(max-min+1));
// - Crear un objeto Random
//	- Devolver un número aleatorio entre min y max (incluidos)

		return secretNumber;
	}
}