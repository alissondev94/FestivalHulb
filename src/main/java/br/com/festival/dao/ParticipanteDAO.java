package br.com.festival.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.festival.connection.ConectaBD;
import br.com.festival.model.Participante;

public class ParticipanteDAO {

	public int cadastrar(Participante participante) throws SQLException {

		String sql = "INSERT INTO PARTICIPANTE " + "(ID_PARTICIPANTE, NOME_PARTICIPANTE, CPF, EMAIL) "
				+ "VALUES (?, ?, ?, ?)";

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql)) {

			comando.setInt(1, participante.getIdParticipante());
			comando.setString(2, participante.getNomeParticipante());
			comando.setString(3, participante.getCpf());

			if (participante.getEmail() == null || participante.getEmail().isEmpty()) {

				comando.setNull(4, java.sql.Types.VARCHAR);

			} else {
				comando.setString(4, participante.getEmail());
			}

			return comando.executeUpdate();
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
}
