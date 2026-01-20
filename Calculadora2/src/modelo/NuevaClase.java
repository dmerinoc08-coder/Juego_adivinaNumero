package modelo;

public class NuevaClase {
	private String user="user";
	private String password="12345";
	
	public boolean logged(String user,String password) {
		return this.user.equals(user) && this.password.equals(password);
	}
}
