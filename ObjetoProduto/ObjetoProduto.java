package Encapsulamento.ObjetoProduto;

import java.util.Scanner;

import Encapsulamento.produto.ClasseProduto.produto;

public class ObjetoProduto {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		produto produto1 = new produto();
		System.out.println("Digite o nome do produto: ");
		produto1.setNome(ler.next());
		System.out.println("Digite o valor do segundo depósito");
		produto1.setPreco(ler.nextDouble());
		System.out.println("Nome do produto: " + produto1.getNome() + " Preço do produto: " + produto1.getPreco());
		ler.close();
	}
}