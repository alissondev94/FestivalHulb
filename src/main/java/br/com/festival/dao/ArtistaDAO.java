package br.com.festival.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import br.com.festival.connection.ConectaBD;
import br.com.festival.model.Artista;

public class ArtistaDAO {

	public int cadastrar(Artista artista) throws SQLException {

		String sql = "INSERT INTO ARTISTA " + "(NOME_ARTISTA, GENERO_MUSICAL) " + "VALUES (?, ?)";

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

			comando.setString(1, artista.getNomeArtista());
			comando.setString(2, artista.getGeneroMusical());

			int resultado = comando.executeUpdate();

			try (ResultSet chave = comando.getGeneratedKeys()) {
				if (chave.next()) {
					artista.setIdArtista(chave.getInt(1));
				}
			}

			return resultado;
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

	public int atualizar(Artista artista) throws SQLException {

		String sql = "UPDATE ARTISTA SET NOME_ARTISTA = ?, GENERO_MUSICAL = ? WHERE ID_ARTISTA = ?";

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql)) {

			comando.setString(1, artista.getNomeArtista());
			comando.setString(2, artista.getGeneroMusical());
			comando.setInt(3, artista.getIdArtista());

			return comando.executeUpdate();
		}
	}

	public int excluir(int idArtista) throws SQLException {

		String sql = "DELETE FROM ARTISTA WHERE ID_ARTISTA = ?";

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql)) {

			comando.setInt(1, idArtista);

			return comando.executeUpdate();
		}
	}
}
