package br.com.festival.model;

import java.time.LocalDate;

public class Participacao {

	private int idFestival;
	private int idParticipante;
	private LocalDate dataCompra;

	public Participacao(int idFestival, int idParticipante, LocalDate dataCompra) {
		super();
		this.idFestival = idFestival;
		this.idParticipante = idParticipante;
		this.dataCompra = dataCompra;
	}

	public int getIdFestival() {
		return idFestival;
	}

	public void setIdFestival(int idFestival) {
		this.idFestival = idFestival;
	}

	public int getIdParticipante() {
		return idParticipante;
	}

	public void setIdParticipante(int idParticipante) {
		this.idParticipante = idParticipante;
	}

	public LocalDate getDataCompra() {
		return dataCompra;
	}

	public void setDataCompra(LocalDate dataCompra) {
		this.dataCompra = dataCompra;
	}
}