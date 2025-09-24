package Encapsulamento;

import java.util.Scanner;

public class ObjetoContaBancaria {

	public static void main(String[] args) {

		Scanner ler = new Scanner(System.in);

		ContaBancaria conta = new ContaBancaria(100000.00);

		System.out.println("Saldo inicial: " + conta.getSaldo());
		System.out.println("-------------------");

		System.out.print("Digite o valor do primeiro depósito: ");
		double deposito1 = ler.nextDouble();
		conta.depositar(deposito1);

		System.out.print("Digite o valor do segundo depósito: ");
		double deposito2 = ler.nextDouble();
		conta.depositar(deposito2);

		System.out.println("-------------------");
		System.out.println("Saldo após depósitos: " + conta.getSaldo());

		System.out.println("-------------------");

		System.out.print("Digite o valor do saque: ");
		double saque = ler.nextDouble();
		conta.sacar(saque);

		System.out.println("Saldo final: " + conta.getSaldo());

	}
}
