package br.com.festival.model;

import java.math.BigDecimal;

public class Ingresso {

	private int idIngresso;
	private String tipo;
	private BigDecimal preco;
	private String status;
	private int idFestival;
	private int idParticipante;

	public Ingresso(int idIngresso, String tipo, BigDecimal preco, String status, int idFestival, int idParticipante) {
		super();
		this.idIngresso = idIngresso;
		this.tipo = tipo;
		this.preco = preco;
		this.status = status;
		this.idFestival = idFestival;
		this.idParticipante = idParticipante;
	}

	public int getIdIngresso() {
		return idIngresso;
	}

	public void setIdIngresso(int idIngresso) {
		this.idIngresso = idIngresso;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public BigDecimal getPreco() {
		return preco;
	}

	public void setPreco(BigDecimal preco) {
		this.preco = preco;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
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

}