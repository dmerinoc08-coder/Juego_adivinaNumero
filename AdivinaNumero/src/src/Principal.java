package src;

public class Principal {
	static Player player=new Player("Daniel");
	public static void main(String[] args) {
		System.out.println("Bienvenido "+player.getName());
		Game game = new Game();
		game.start();
	}
}
