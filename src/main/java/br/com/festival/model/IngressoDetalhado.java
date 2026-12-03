package br.com.festival.model;

import java.math.BigDecimal;

public class IngressoDetalhado {

	private int idIngresso;
	private String nomeParticipante;
	private String nomeFestival;
	private String tipo;
	private BigDecimal preco;
	private String status;

	public IngressoDetalhado(int idIngresso, String nomeParticipante, String nomeFestival, String tipo, BigDecimal preco, String status) {
		super();
		this.idIngresso = idIngresso;
		this.nomeParticipante = nomeParticipante;
		this.nomeFestival = nomeFestival;
		this.tipo = tipo;
		this.preco = preco;
		this.status = status;
	}

	public int getIdIngresso() {
		return idIngresso;
	}

	public void setIdIngresso(int idIngresso) {
		this.idIngresso = idIngresso;
	}

	public String getNomeParticipante() {
		return nomeParticipante;
	}

	public void setNomeParticipante(String nomeParticipante) {
		this.nomeParticipante = nomeParticipante;
	}

	public String getNomeFestival() {
		return nomeFestival;
	}

	public void setNomeFestival(String nomeFestival) {
		this.nomeFestival = nomeFestival;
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
}
