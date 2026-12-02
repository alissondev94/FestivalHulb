package br.com.festival.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.festival.connection.ConectaBD;
import br.com.festival.model.Artista;

public class ArtistaDAO {

	public int cadastrar(Artista artista) throws SQLException {

		String sql = "INSERT INTO ARTISTA " + "(ID_ARTISTA, NOME_ARTISTA, GENERO_MUSICAL) " + "VALUES (?, ?, ?)";

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql)) {

			comando.setInt(1, artista.getIdArtista());
			comando.setString(2, artista.getNomeArtista());
			comando.setString(3, artista.getGeneroMusical());

			return comando.executeUpdate();
		}
	}

	public List<Artista> listarTodos() throws SQLException {

		String sql = "SELECT * FROM ARTISTA ORDER BY ID_ARTISTA";

		List<Artista> artistas = new ArrayList<>();

		try (Connection conexao = ConectaBD.conectar();
				PreparedStatement comando = conexao.prepareStatement(sql);
				ResultSet resultado = comando.executeQuery()) {

			while (resultado.next()) {

				Artista artista = new Artista(resultado.getInt("ID_ARTISTA"), resultado.getString("NOME_ARTISTA"),
						resultado.getString("GENERO_MUSICAL"));

				artistas.add(artista);
			}
		}

		return artistas;
	}
}
