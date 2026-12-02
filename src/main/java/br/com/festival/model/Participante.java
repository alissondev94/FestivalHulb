package br.com.festival.model;

public class Participante {

	private int idParticipante;
	private String nomeParticipante;
	private String cpf;
	private String email;

	public Participante(int idParticipante, String nomeParticipante, String cpf, String email) {
		super();
		this.idParticipante = idParticipante;
		this.nomeParticipante = nomeParticipante;
		this.cpf = cpf;
		this.email = email;
	}

	public int getIdParticipante() {
		return idParticipante;
	}

	public void setIdParticipante(int idParticipante) {
		this.idParticipante = idParticipante;
	}

	public String getNomeParticipante() {
		return nomeParticipante;
	}

	public void setNomeParticipante(String nomeParticipante) {
		this.nomeParticipante = nomeParticipante;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

}