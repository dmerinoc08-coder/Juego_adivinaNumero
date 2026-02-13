package src;

import java.util.Random;

public class GameUtils {
	int min=0;
	int max=100;
	public static int generateRandomNumber(int min, int max) {
		 Random random = new Random();
	        return random.nextInt((max - min) + 1) + min;
	}
}