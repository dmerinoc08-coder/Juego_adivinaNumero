package game;

import java.util.Scanner;

public class Game {
	private static final int MAX_ATTEMPTS = 7;
	private int secretNumber;
	private Player player;
	public int numero;

	Scanner teclado= new Scanner(System.in);

	public Game() {
// TODO 4:
// - Crear el jugador con nombre "Jugador"
		GameUtils.generateRandomNumber(secretNumber, MAX_ATTEMPTS);
		this.player= new Player("Jugador");
		this.secretNumber=GameUtils.generateRandomNumber(1, 100);
	}

	public void start() {
		Scanner sc = new Scanner(System.in);
		int attempts = MAX_ATTEMPTS;
		boolean win = false;
		System.out.println("🎯 Adivina el número (1 - 100)");
		System.out.println("Tienes " + MAX_ATTEMPTS + " intentos");
		
		while(attempts>0 && win==false) {
			numero=teclado.nextInt();
		}
		
		if(numero==secretNumber) {
			win=true;
		}
// TODO 5:
// - Mientras queden intentos y no se haya ganado:
// - Pedir un número al usuario
// - Incrementar intentos
// - Comparar con el número secreto
// - Mostrar si es mayor o menor
		if (win) {
			System.out.println("Has acertado el número. Enhorabuena");
		} else {
			if(numero<secretNumber) {
				System.out.println("Has fallado. Tu número es menor al número correcto");
				attempts--;
			}else if (numero>secretNumber) {
				System.out.println("Has fallado. Tu número es mayor al número correcto");
				attempts--;
			}
		}
		sc.close();
	}
}