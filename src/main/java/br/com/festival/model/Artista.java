package br.com.festival.model;

public class Artista {

	private int idArtista;
	private String nomeArtista;
	private String generoMusical;

	public Artista(int idArtista, String nomeArtista, String generoMusical) {
		super();
		this.idArtista = idArtista;
		this.nomeArtista = nomeArtista;
		this.generoMusical = generoMusical;
	}

	public int getIdArtista() {
		return idArtista;
	}

	public void setIdArtista(int idArtista) {
		this.idArtista = idArtista;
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