package br.com.festival.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.festival.connection.ConectaBD;
import br.com.festival.model.Festival;

public class FestivalDAO {

	public int cadastrar(Festival festival) throws SQLException {

		String sql = "INSERT INTO FESTIVAL " + "(ID_FESTIVAL, NOME_FESTIVAL, LOCAL_EVENTO, DATA_INICIO, DATA_FIM) "
				+ "VALUES (?, ?, ?, ?, ?)";

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql)) {

			comando.setInt(1, festival.getIdFestival());
			comando.setString(2, festival.getNomeFestival());
			comando.setString(3, festival.getLocalEvento());
			comando.setDate(4, java.sql.Date.valueOf(festival.getDataInicio()));
			comando.setDate(5, java.sql.Date.valueOf(festival.getDataFim()));

			return comando.executeUpdate();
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
}
