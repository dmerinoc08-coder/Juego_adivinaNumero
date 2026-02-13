package src;

import java.util.Scanner;

public class Game {
	private static final int MAX_ATTEMPTS = 7;
	private int secretNumber;
	private Player player;

	public Game() {
// TODO 4:
// - Crear el jugador con nombre "Jugador"
// - Generar el número secreto usando GameUtils
	}

	public void start() {
		Scanner sc = new Scanner(System.in);
		int attempts = 1;
		int Respuesta;
		final int MAX_ATTEMPTS=3;
		boolean win = false;
		secretNumber=GameUtils.generateRandomNumber(0, 100);
		System.out.println("🎯 Adivina el número (1 - 100)");
		System.out.println("Tienes " + MAX_ATTEMPTS + " intentos");
// TODO 5:
// - Mientras queden intentos y no se haya ganado:
// - Pedir un número al usuario
// - Incrementar intentos
// - Comparar con el número secreto
// - Mostrar si es mayor o menor
		
		while(attempts<=MAX_ATTEMPTS && !win) {
			System.out.println("Ingresa el número que crees correcto");
			Respuesta=sc.nextInt();
			attempts++;
			if(Respuesta==secretNumber) {
				win=true;
			}
			if (win==true) {
				System.out.println("Has adivinado el número. ¡Enhorabuena!");
				// TODO 6: mostrar mensaje de victoria con intentos
				sc.close();
			} else if (attempts<=MAX_ATTEMPTS) {
//		TODO 7: mostrar mensaje de derrota y el número secreto
				System.out.println("Has fallado. Inténtalo de nuevo");
				sc.nextLine();
			}else if(attempts>MAX_ATTEMPTS) {
				System.out.println("Se acabó la partida. El número era "+secretNumber);
			}
		}	
	}
}
