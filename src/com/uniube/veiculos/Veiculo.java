package com.uniube.veiculos;

public abstract class Veiculo {
	private String marca;
	private String modelo;
	private Integer ano;
	protected Double valorBase;

	public Veiculo() {
	}

	public Veiculo(String marca, String modelo, Integer ano, Double valorBase) {
		this.marca = marca;
		this.modelo = modelo;
		this.ano = ano;
		this.valorBase = valorBase;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public Integer getAno() {
		return ano;
	}

	public void setAno(Integer ano) {
		if(ano>0){
			this.ano = ano;
		}else{
			System.out.println("Ano menor que zero!");
		}
	}

	public Double getValorBase() {
		return valorBase;
	}

	public void setValorBase(Double valorBase) {
		if(valorBase>= 0){
			this.valorBase = valorBase;
		}
		else{
			System.out.println("Valor base menor que zero!");
		}
	}

	public String toString() {
		return  "-----------------------------\n" +
				"          VEICULO\n" +
				"-----------------------------\n" +
				"Marca: " + marca + "\n" +
				"Modelo: " + modelo + "\n" +
				"Ano: " + ano + "\n" +
				"Valor Base: " + valorBase + "\n" +
				"-----------------------------";
	}



	protected int calcAntiguidade(){
		return java.time.Year.now().getValue() - ano;
	}




}
