package br.com.festival.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import br.com.festival.connection.ConectaBD;
import br.com.festival.model.Participacao;

public class ParticipacaoDAO {

	public int cadastrar(Participacao participacao) throws SQLException {

		String sql = "INSERT INTO PARTICIPACAO " + "(ID_FESTIVAL, ID_PARTICIPANTE, DATA_COMPRA) " + "VALUES (?, ?, ?)";

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql)) {

			comando.setInt(1, participacao.getIdFestival());
			comando.setInt(2, participacao.getIdParticipante());
			comando.setDate(3, Date.valueOf(participacao.getDataCompra()));

			return comando.executeUpdate();
		}
	}

	public List<Participacao> listarTodos() throws SQLException {

		String sql = "SELECT * FROM PARTICIPACAO " + "ORDER BY ID_FESTIVAL, ID_PARTICIPANTE";

		List<Participacao> participacoes = new ArrayList<>();

		try (Connection conexao = ConectaBD.conectar();
				PreparedStatement comando = conexao.prepareStatement(sql);
				ResultSet resultado = comando.executeQuery()) {

			while (resultado.next()) {

				Participacao participacao = new Participacao(resultado.getInt("ID_FESTIVAL"),
						resultado.getInt("ID_PARTICIPANTE"), resultado.getDate("DATA_COMPRA").toLocalDate());

				participacoes.add(participacao);
			}
		}

		return participacoes;
	}

	public int excluir(int idFestival, int idParticipante) throws SQLException {

		String sql = "DELETE FROM PARTICIPACAO WHERE ID_FESTIVAL = ? AND ID_PARTICIPANTE = ?";

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql)) {

			comando.setInt(1, idFestival);
			comando.setInt(2, idParticipante);

			return comando.executeUpdate();
		}
	}
}
