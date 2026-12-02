package br.com.festival.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

import br.com.festival.connection.ConectaBD;
import br.com.festival.model.Apresentacao;

public class ApresentacaoDAO {

	public int cadastrar(Apresentacao apresentacao) throws SQLException {

		String sql = "INSERT INTO APRESENTACAO "
				+ "(ID_APRESENTACAO, DATA_APRESENTACAO, HORA_INICIO, HORA_FIM, ID_ARTISTA, ID_PALCO) "
				+ "VALUES (?, ?, ?, ?, ?, ?)";

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql)) {

			comando.setInt(1, apresentacao.getIdApresentacao());
			comando.setDate(2, Date.valueOf(apresentacao.getDataApresentacao()));
			comando.setTime(3, Time.valueOf(apresentacao.getHoraInicio()));
			comando.setTime(4, Time.valueOf(apresentacao.getHoraFim()));
			comando.setInt(5, apresentacao.getIdArtista());
			comando.setInt(6, apresentacao.getIdPalco());

			return comando.executeUpdate();
		}
	}

	public List<Apresentacao> listarTodos() throws SQLException {

		String sql = "SELECT * FROM APRESENTACAO ORDER BY ID_APRESENTACAO";

		List<Apresentacao> apresentacoes = new ArrayList<>();

		try (Connection conexao = ConectaBD.conectar();
				PreparedStatement comando = conexao.prepareStatement(sql);
				ResultSet resultado = comando.executeQuery()) {

			while (resultado.next()) {

				Apresentacao apresentacao = new Apresentacao(resultado.getInt("ID_APRESENTACAO"),
						resultado.getDate("DATA_APRESENTACAO").toLocalDate(),
						resultado.getTime("HORA_INICIO").toLocalTime(), resultado.getTime("HORA_FIM").toLocalTime(),
						resultado.getInt("ID_ARTISTA"), resultado.getInt("ID_PALCO"));

				apresentacoes.add(apresentacao);
			}
		}

		return apresentacoes;
	}
}
