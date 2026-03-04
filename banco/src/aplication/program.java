package aplication;

import java.util.Locale;
import java.util.Scanner;

import entities.cliente;


public class program {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		cliente cliente;
		
		
		System.out.print(" Enter account number: ");
		int number = sc.nextInt();
		sc.nextLine();
		
		System.out.print(" Enter account holder: ");
		String name = sc.nextLine();
				
		System.out.print(" Is there na initial deposit (y/n) ? ");
		char response = sc.next().charAt(0);
		
		
		if ( response == 'y') {
			System.out.print(" Enter inititial deposit value: ");
			double inicialDeposit = sc.nextDouble();
			cliente = new cliente(number,name,inicialDeposit);
		}
		else {
			cliente = new cliente(number, name);
		}
		
		
		System.out.println();
		System.out.println(" Account data: ");
		System.out.println(cliente);
		
		System.out.println();
		System.out.print(" Enter a deposit value: ");
		double valor = sc.nextDouble();
		cliente.setValor(valor);
		System.out.println(" Updated accoount data: ");
		System.out.println(cliente);
		
		System.out.println();
		System.out.printf(" Enter a withdraw value: ");
	    valor = sc.nextDouble();
		cliente.subtra(valor);
		System.out.println(" Updated accoount data: ");
		System.out.println(cliente);
		
		
		
		
		sc.close();
		
		
		

	}

}
