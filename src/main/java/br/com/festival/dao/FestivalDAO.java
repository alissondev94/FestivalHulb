package br.com.festival.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import br.com.festival.connection.ConectaBD;
import br.com.festival.model.Festival;

public class FestivalDAO {

	public int cadastrar(Festival festival) throws SQLException {

		String sql = "INSERT INTO FESTIVAL " + "(NOME_FESTIVAL, LOCAL_EVENTO, DATA_INICIO, DATA_FIM) "
				+ "VALUES (?, ?, ?, ?)";

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

			comando.setString(1, festival.getNomeFestival());
			comando.setString(2, festival.getLocalEvento());
			comando.setDate(3, java.sql.Date.valueOf(festival.getDataInicio()));
			comando.setDate(4, java.sql.Date.valueOf(festival.getDataFim()));

			int resultado = comando.executeUpdate();

			try (ResultSet chave = comando.getGeneratedKeys()) {
				if (chave.next()) {
					festival.setIdFestival(chave.getInt(1));
				}
			}

			return resultado;
		}
	}

	public List<Festival> listarTodos() throws SQLException {

		String sql = "SELECT * FROM FESTIVAL ORDER BY ID_FESTIVAL";

		List<Festival> festivais = new ArrayList<>();

		try (Connection conexao = ConectaBD.conectar();
				PreparedStatement comando = conexao.prepareStatement(sql);
				ResultSet resultado = comando.executeQuery()) {

			while (resultado.next()) {

				Festival festival = new Festival(resultado.getInt("ID_FESTIVAL"), resultado.getString("NOME_FESTIVAL"),
						resultado.getString("LOCAL_EVENTO"), resultado.getDate("DATA_INICIO").toLocalDate(),
						resultado.getDate("DATA_FIM").toLocalDate());

				festivais.add(festival);
			}
		}

		return festivais;
	}

	public int atualizar(Festival festival) throws SQLException {

		String sql = "UPDATE FESTIVAL SET NOME_FESTIVAL = ?, LOCAL_EVENTO = ?, DATA_INICIO = ?, DATA_FIM = ? WHERE ID_FESTIVAL = ?";

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql)) {

			comando.setString(1, festival.getNomeFestival());
			comando.setString(2, festival.getLocalEvento());
			comando.setDate(3, Date.valueOf(festival.getDataInicio()));
			comando.setDate(4, Date.valueOf(festival.getDataFim()));
			comando.setInt(5, festival.getIdFestival());

			return comando.executeUpdate();
		}
	}

	public int excluir(int idFestival) throws SQLException {

		String sql = "DELETE FROM FESTIVAL WHERE ID_FESTIVAL = ?";

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql)) {

			comando.setInt(1, idFestival);

			return comando.executeUpdate();
		}
	}
}
