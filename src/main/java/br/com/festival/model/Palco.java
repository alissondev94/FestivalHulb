package br.com.festival.model;

public class Palco {

	private int idPalco;
	private String nomePalco;
	private int capacidade;
	private int idFestival;

	public Palco(int idPalco, String nomePalco, int capacidade, int idFestival) {
		super();
		this.idPalco = idPalco;
		this.nomePalco = nomePalco;
		this.capacidade = capacidade;
		this.idFestival = idFestival;
	}

	public int getIdPalco() {
		return idPalco;
	}

	public void setIdPalco(int idPalco) {
		this.idPalco = idPalco;
	}

	public String getNomePalco() {
		return nomePalco;
	}

	public void setNomePalco(String nomePalco) {
		this.nomePalco = nomePalco;
	}

	public int getCapacidade() {
		return capacidade;
	}

	public void setCapacidade(int capacidade) {
		this.capacidade = capacidade;
	}

	public int getIdFestival() {
		return idFestival;
	}

	public void setIdFestival(int idFestival) {
		this.idFestival = idFestival;
	}

}