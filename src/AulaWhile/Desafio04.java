package AulaWhile;

import java.util.Random;
import java.util.Scanner;

public class Desafio04 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		Random ale = new Random();
		int numUser , numCode, caminhos = 0; 

		System.out.println("Você entrou na caverna, mas cuidado para o dragão não te achar");
		System.out.println("Escolha uma direção. Direita = 1. Frente = 2. Esquerda = 3");

		numCode = ale.nextInt(3)+1;
System.out.println("Digite o numero de 1 a 3");
		numCode = ler.nextInt();
        numUser = ler.nextInt();

    while (numUser != numCode) {
	caminhos++;
	
		System.out.println("Direção errada, o dragão te achou hahaha");
		
		numCode = ale.nextInt(3)+1;
		System.out.println("Digite o numero de 1 a 3");
        numUser = ler.nextInt();
    }
    System.out.println("Ufa , você escapou, o dragão não te achou!!");
	System.out.println( "tentativas + caminhos");
	ler.close();

	}

	}
