package entities;

public class cliente {
	
	private int number;
	private String name;
	private double valor;
	
	public cliente(int number, String name, double inicialDeposit) {
		this.number = number;
		this.name = name;
		this.valor = inicialDeposit;
	}
	
	public cliente(int number, String name) {
		this.number = number;
		this.name = name;
	}
	
	public void setValor ( double valor ) {
		this.valor += valor;
	}
	
	public void subtra( double valor ) {
		this.valor -=( valor + 5.00);
	}
	
	public String toString() {
		return " Account, " + number + " Holder: " + name + ", Balance: $," + String.format("%.2f%n" , valor);
	}
	
	

}
