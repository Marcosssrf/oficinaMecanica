package com.uniube.veiculos;

public class Moto extends Veiculo{

	private Integer cilindradas;
	private Boolean partidaEletrica;

	public Moto(){
	};

	public Moto(String marca, String modelo, Integer ano, Double valorBase, Integer cilindradas, Boolean partidaEletrica) {
		super(marca, modelo, ano, valorBase);
		this.cilindradas = cilindradas;
		this.partidaEletrica = partidaEletrica;
	}

	public Integer getCilindradas() {
		return cilindradas;
	}

	public void setCilindradas(Integer cilindradas) {
		if(cilindradas>0){
			this.cilindradas = cilindradas;
		}else{
			System.out.println("Zero cilindradas!");
		}
	}

	public Boolean getPartidaEletrica() {
		return partidaEletrica;
	}

	public void setPartidaEletrica(Boolean partidaEletrica) {
		this.partidaEletrica = partidaEletrica;
	}

	public String toString() {
		return  "-----------------------------\n" +
				"            MOTO\n" +
				"-----------------------------\n" +
				"Cilindradas: " + cilindradas + "\n" +
				"Partida Elétrica: " + partidaEletrica + "\n" +
				super.toString() + "\n" +
				"-----------------------------";
	}


}
