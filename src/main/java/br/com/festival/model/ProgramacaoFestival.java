package br.com.festival.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class ProgramacaoFestival {

	private String nomeFestival;
	private String nomePalco;
	private LocalDate dataApresentacao;
	private LocalTime horaInicio;
	private LocalTime horaFim;
	private String nomeArtista;
	private String generoMusical;

	public ProgramacaoFestival(String nomeFestival, String nomePalco, LocalDate dataApresentacao, LocalTime horaInicio, LocalTime horaFim, String nomeArtista, String generoMusical) {
		super();
		this.nomeFestival = nomeFestival;
		this.nomePalco = nomePalco;
		this.dataApresentacao = dataApresentacao;
		this.horaInicio = horaInicio;
		this.horaFim = horaFim;
		this.nomeArtista = nomeArtista;
		this.generoMusical = generoMusical;
	}

	public String getNomeFestival() {
		return nomeFestival;
	}

	public void setNomeFestival(String nomeFestival) {
		this.nomeFestival = nomeFestival;
	}

	public String getNomePalco() {
		return nomePalco;
	}

	public void setNomePalco(String nomePalco) {
		this.nomePalco = nomePalco;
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

	public String getNomeArtista() {
		return nomeArtista;
	}

	public void setNomeArtista(String nomeArtista) {
		this.nomeArtista = nomeArtista;
	}

	public String getGeneroMusical() {
		return generoMusical;
	}

	public void setGeneroMusical(String generoMusical) {
		this.generoMusical = generoMusical;
	}
}
