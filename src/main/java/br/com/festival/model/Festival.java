package br.com.festival.model;

import java.time.LocalDate;

public class Festival {

	private int idFestival;
	private String nomeFestival;
	private String localEvento;
	private LocalDate dataInicio;
	private LocalDate dataFim;

	public Festival(int idFestival, String nomeFestival, String localEvento, LocalDate dataInicio, LocalDate dataFim) {
		super();
		this.idFestival = idFestival;
		this.nomeFestival = nomeFestival;
		this.localEvento = localEvento;
		this.dataInicio = dataInicio;
		this.dataFim = dataFim;
	}

	public int getIdFestival() {
		return idFestival;
	}

	public void setIdFestival(int idFestival) {
		this.idFestival = idFestival;
	}

	public String getNomeFestival() {
		return nomeFestival;
	}

	public void setNomeFestival(String nomeFestival) {
		this.nomeFestival = nomeFestival;
	}

	public String getLocalEvento() {
		return localEvento;
	}

	public void setLocalEvento(String localEvento) {
		this.localEvento = localEvento;
	}

	public LocalDate getDataInicio() {
		return dataInicio;
	}

	public void setDataInicio(LocalDate dataInicio) {
		this.dataInicio = dataInicio;
	}

	public LocalDate getDataFim() {
		return dataFim;
	}

	public void setDataFim(LocalDate dataFim) {
		this.dataFim = dataFim;
	}

}