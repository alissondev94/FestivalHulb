package br.com.festival.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Date;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

import br.com.festival.connection.ConectaBD;
import br.com.festival.model.Apresentacao;

public class ApresentacaoDAO {

	public int cadastrar(Apresentacao apresentacao) throws SQLException {

		String sql = "INSERT INTO APRESENTACAO "
				+ "(DATA_APRESENTACAO, HORA_INICIO, HORA_FIM, ID_ARTISTA, ID_PALCO) "
				+ "VALUES (?, ?, ?, ?, ?)";

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

			comando.setDate(1, Date.valueOf(apresentacao.getDataApresentacao()));
			comando.setTime(2, Time.valueOf(apresentacao.getHoraInicio()));
			comando.setTime(3, Time.valueOf(apresentacao.getHoraFim()));
			comando.setInt(4, apresentacao.getIdArtista());
			comando.setInt(5, apresentacao.getIdPalco());

			int resultado = comando.executeUpdate();

			try (ResultSet chave = comando.getGeneratedKeys()) {
				if (chave.next()) {
					apresentacao.setIdApresentacao(chave.getInt(1));
				}
			}

			return resultado;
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

	public int atualizar(Apresentacao apresentacao) throws SQLException {

		String sql = "UPDATE APRESENTACAO SET DATA_APRESENTACAO = ?, HORA_INICIO = ?, HORA_FIM = ?, ID_ARTISTA = ?, ID_PALCO = ? WHERE ID_APRESENTACAO = ?";

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql)) {

			comando.setDate(1, Date.valueOf(apresentacao.getDataApresentacao()));
			comando.setTime(2, Time.valueOf(apresentacao.getHoraInicio()));
			comando.setTime(3, Time.valueOf(apresentacao.getHoraFim()));
			comando.setInt(4, apresentacao.getIdArtista());
			comando.setInt(5, apresentacao.getIdPalco());
			comando.setInt(6, apresentacao.getIdApresentacao());

			return comando.executeUpdate();
		}
	}

	public int excluir(int idApresentacao) throws SQLException {

		String sql = "DELETE FROM APRESENTACAO WHERE ID_APRESENTACAO = ?";

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql)) {

			comando.setInt(1, idApresentacao);

			return comando.executeUpdate();
		}
	}
}
