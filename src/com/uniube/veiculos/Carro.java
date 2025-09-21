package com.uniube.veiculos;

public class Carro extends Veiculo{

	private Integer portas;
	private Double preco;

	public Carro() {
	}

	public Carro(String marca, String modelo, Integer ano, Double valorBase, Integer portas, Double preco) {
		super(marca, modelo, ano, valorBase);
		this.portas = portas;
		this.preco = preco;
	}

	public Integer getPortas() {
		return portas;
	}

	public void setPortas(Integer portas) {
		if(portas > 0){
			this.portas = portas;
		}else{
			System.out.println("Carro sem porta!");
		}
	}

	public Double getPreco() {
		return preco;
	}

	public void setPreco(Double preco) {
		if(preco >= 0) {
			this.preco = preco;
		}else{
			System.out.println("Preco menor que 0!");
		}

	}
	public int calcAntiguidade(){
		return super.calcAntiguidade();
	}

	public String toString() {
		return  "-----------------------------\n" +
				"            CARRO\n" +
				"-----------------------------\n" +
				"Portas: " + portas + "\n" +
				"Preço: " + preco + "\n" +
				super.toString() + "\n" +
				"-----------------------------";
	}


}
