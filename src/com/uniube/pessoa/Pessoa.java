package com.uniube.pessoa;

import com.uniube.veiculos.Veiculo;

public class Pessoa {

	private String nome;
	private Integer idade;
	private String cpf;
	private Veiculo veiculo;

	public Pessoa(){
	}

	public Pessoa(String nome, Integer idade, String cpf) {
		this.nome = nome;
		this.idade = idade;
		this.cpf = cpf;
	}

	public Pessoa(String nome, Integer idade, String cpf, Veiculo veiculo) {
		this.nome = nome;
		this.idade = idade;
		this.cpf = cpf;
		this.veiculo = veiculo;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Integer getIdade() {
		return idade;
	}

	public void setIdade(Integer idade) {
		this.idade = idade;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public Veiculo getVeiculo() {
		return veiculo;
	}

	public void setVeiculo(Veiculo veiculo) {
		this.veiculo = veiculo;
	}

	public String toString() {
		return  "=============================\n" +
				"         PESSOA\n" +
				"=============================\n" +
				"Nome: " + nome + "\n" +
				"Idade: " + idade + "\n" +
				"CPF: " + cpf + "\n" +
				"Veiculo: \n" + veiculo.toString().replaceAll("(?m)^", "   ") + "\n" +
				"=============================";
	}


}
