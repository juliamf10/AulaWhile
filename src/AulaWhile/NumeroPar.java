package AulaWhile;

import java.util.Scanner;

public class NumeroPar {
public static void main (String [] args) {
	Scanner ler = new Scanner (System.in);
	int numero;
	
	System.out.print("Digite um numero: ");
	numero = ler.nextInt();
	
	while (numero % 2 != 0 ) {
		System.out.println("O numero digita não é par, Digite Novamente");
		numero = ler.nextInt();
		
	}
	System.out.println("O numero digitado é par!! ");
	
	ler.close();
}
}
