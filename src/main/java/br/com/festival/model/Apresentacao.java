package br.com.festival.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Apresentacao {

	private int idApresentacao;
	private LocalDate dataApresentacao;
	private LocalTime horaInicio;
	private LocalTime horaFim;
	private int idArtista;
	private int idPalco;

	public Apresentacao(int idApresentacao, LocalDate dataApresentacao, LocalTime horaInicio, LocalTime horaFim,
			int idArtista, int idPalco) {
		super();
		this.idApresentacao = idApresentacao;
		this.dataApresentacao = dataApresentacao;
		this.horaInicio = horaInicio;
		this.horaFim = horaFim;
		this.idArtista = idArtista;
		this.idPalco = idPalco;
	}

	public int getIdApresentacao() {
		return idApresentacao;
	}

	public void setIdApresentacao(int idApresentacao) {
		this.idApresentacao = idApresentacao;
	}

	public LocalDate getDataApresentacao() {
		return dataApresentacao;
	}

	public void setDataApresentacao(LocalDate dataApresentacao) {
		this.dataApresentacao = dataApresentacao;
	}

	public LocalTime getHoraInicio() {
		return horaInicio;
	}

	public void setHoraInicio(LocalTime horaInicio) {
		this.horaInicio = horaInicio;
	}

	public LocalTime getHoraFim() {
		return horaFim;
	}

	public void setHoraFim(LocalTime horaFim) {
		this.horaFim = horaFim;
	}

	public int getIdArtista() {
		return idArtista;
	}

	public void setIdArtista(int idArtista) {
		this.idArtista = idArtista;
	}

	public int getIdPalco() {
		return idPalco;
	}

	public void setIdPalco(int idPalco) {
		this.idPalco = idPalco;
	}

}