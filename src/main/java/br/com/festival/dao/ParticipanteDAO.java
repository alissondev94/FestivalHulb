package br.com.festival.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import br.com.festival.connection.ConectaBD;
import br.com.festival.model.Participante;

public class ParticipanteDAO {

	public int cadastrar(Participante participante) throws SQLException {

		String sql = "INSERT INTO PARTICIPANTE " + "(NOME_PARTICIPANTE, CPF, EMAIL) "
				+ "VALUES (?, ?, ?)";

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

			comando.setString(1, participante.getNomeParticipante());
			comando.setString(2, participante.getCpf());

			if (participante.getEmail() == null || participante.getEmail().isEmpty()) {

				comando.setNull(3, java.sql.Types.VARCHAR);

			} else {
				comando.setString(3, participante.getEmail());
			}

			int resultado = comando.executeUpdate();

			try (ResultSet chave = comando.getGeneratedKeys()) {
				if (chave.next()) {
					participante.setIdParticipante(chave.getInt(1));
				}
			}

			return resultado;
		}
	}

	public List<Participante> listarTodos() throws SQLException {

		String sql = "SELECT * FROM PARTICIPANTE ORDER BY ID_PARTICIPANTE";

		List<Participante> participantes = new ArrayList<>();

		try (Connection conexao = ConectaBD.conectar();
				PreparedStatement comando = conexao.prepareStatement(sql);
				ResultSet resultado = comando.executeQuery()) {

			while (resultado.next()) {

				Participante participante = new Participante(resultado.getInt("ID_PARTICIPANTE"),
						resultado.getString("NOME_PARTICIPANTE"), resultado.getString("CPF"),
						resultado.getString("EMAIL"));

				participantes.add(participante);
			}
		}

		return participantes;
	}

	public int atualizar(Participante participante) throws SQLException {

		String sql = "UPDATE PARTICIPANTE SET NOME_PARTICIPANTE = ?, CPF = ?, EMAIL = ? WHERE ID_PARTICIPANTE = ?";

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql)) {

			comando.setString(1, participante.getNomeParticipante());
			comando.setString(2, participante.getCpf());
			comando.setString(3, participante.getEmail());
			comando.setInt(4, participante.getIdParticipante());

			return comando.executeUpdate();
		}
	}

	public int excluir(int idParticipante) throws SQLException {

		String sql = "DELETE FROM PARTICIPANTE WHERE ID_PARTICIPANTE = ?";

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql)) {

			comando.setInt(1, idParticipante);

			return comando.executeUpdate();
		}
	}
}
