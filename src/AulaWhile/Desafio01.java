package AulaWhile;

	import java.util.Random;
import java.util.Scanner;

	public class Desafio01 {
	public static void main (String [] args) {
		Scanner ler = new Scanner (System.in);
		int numero, tentativas = 0;
		Random ale = new Random();
		
		int numCode = ale.nextInt(99)+1; 
		System.out.print("Digite um numero: ");
		numero = ler.nextInt();
		
		while ( numero != numCode) {
			tentativas ++ ;
			System.out.println(tentativas +" tentativa");
			System.out.println(" Errou hahaha, tente novamente: ");
			numero = ler.nextInt();
		}
			System.out.println(" Acertou, numero correto!! ");
			
			ler.close();
			
		}
	}
	

