package br.com.festival.model;

import java.math.BigDecimal;

public class FaturamentoFestival {

	private String nomeFestival;
	private int ingressosValidos;
	private BigDecimal faturamento;
	private BigDecimal ticketMedio;

	public FaturamentoFestival(String nomeFestival, int ingressosValidos, BigDecimal faturamento, BigDecimal ticketMedio) {
		super();
		this.nomeFestival = nomeFestival;
		this.ingressosValidos = ingressosValidos;
		this.faturamento = faturamento;
		this.ticketMedio = ticketMedio;
	}

	public String getNomeFestival() {
		return nomeFestival;
	}

	public void setNomeFestival(String nomeFestival) {
		this.nomeFestival = nomeFestival;
	}

	public int getIngressosValidos() {
		return ingressosValidos;
	}

	public void setIngressosValidos(int ingressosValidos) {
		this.ingressosValidos = ingressosValidos;
	}

	public BigDecimal getFaturamento() {
		return faturamento;
	}

	public void setFaturamento(BigDecimal faturamento) {
		this.faturamento = faturamento;
	}

	public BigDecimal getTicketMedio() {
		return ticketMedio;
	}

	public void setTicketMedio(BigDecimal ticketMedio) {
		this.ticketMedio = ticketMedio;
	}
}
