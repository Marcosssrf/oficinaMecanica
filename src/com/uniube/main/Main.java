package com.uniube.main;

import com.uniube.pessoa.Pessoa;
import com.uniube.veiculos.*;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String opcao;

		do {
			System.out.println("=== Cadastro de Proprietário e Veículo ===");
			System.out.println("1. Carro");
			System.out.println("2. Moto");
			System.out.println("Digite 'sair' para encerrar");
			opcao = sc.nextLine();

			if (opcao.equals("sair")){
				System.out.println("Saindo...");
				break;
			}

			System.out.println("Digite a Marca: ");
			String marca = sc.nextLine();
			System.out.println("Digite o Modelo: ");
			String modelo = sc.nextLine();
			System.out.println("Digite o Ano: ");
			Integer ano = sc.nextInt();
			System.out.println("Digite o Valor Base: ");
			Double valorBase = sc.nextDouble();

			Carro carro = new Carro();
			if (opcao.equals("1") ) {
				System.out.println("Digite as portas: ");
				Integer portas = sc.nextInt();
				System.out.println("Digite o preco do carro: ");
				Double preco = sc.nextDouble();
				carro = new Carro(marca, modelo, ano, valorBase, portas, preco);
			}

			Moto moto = new Moto();
			if (opcao.equals("2")) {
				System.out.println("Digite as cilindradas: ");
				Integer cilindradas = sc.nextInt();
				System.out.println("Partida Elétrica? (true/false)");
				Boolean partidaEletrica = sc.nextBoolean();
				moto = new Moto(marca, modelo, ano, valorBase, cilindradas, partidaEletrica);

			}

			sc.nextLine();
			System.out.println("Digite seu nome: ");
			String nome = sc.nextLine();
			System.out.println("Digite sua idade: ");
			Integer idade = sc.nextInt();
			if (idade <= 0) {
				System.out.println("Idade Invalida:");
			}
			sc.nextLine();
			System.out.println("Digite seu CPF: ");
			String cpf = sc.nextLine();
			Pessoa pessoa = new Pessoa(nome, idade, cpf);

			if (opcao.equals("1")) {
				pessoa.setVeiculo(carro);
			}
			if (opcao.equals("2")) {
				pessoa.setVeiculo(moto);
			}

			System.out.println(pessoa.toString());
			System.out.println("O Veiculo tem "+ carro.calcAntiguidade() + " anos");


		} while (true);

		sc.close();
	}
}
