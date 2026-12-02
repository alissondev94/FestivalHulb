package br.com.festival.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.festival.connection.ConectaBD;
import br.com.festival.model.Ingresso;

public class IngressoDAO {

	public int cadastrar(Ingresso ingresso) throws SQLException {

		String sql = "INSERT INTO INGRESSO " + "(ID_INGRESSO, TIPO, PRECO, STATUS, ID_FESTIVAL, ID_PARTICIPANTE) "
				+ "VALUES (?, ?, ?, ?, ?, ?)";

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql)) {

			comando.setInt(1, ingresso.getIdIngresso());
			comando.setString(2, ingresso.getTipo());
			comando.setBigDecimal(3, ingresso.getPreco());
			comando.setString(4, ingresso.getStatus());
			comando.setInt(5, ingresso.getIdFestival());
			comando.setInt(6, ingresso.getIdParticipante());

			return comando.executeUpdate();
		}
	}

	public List<Ingresso> listarTodos() throws SQLException {

		String sql = "SELECT * FROM INGRESSO ORDER BY ID_INGRESSO";

		List<Ingresso> ingressos = new ArrayList<>();

		try (Connection conexao = ConectaBD.conectar();
				PreparedStatement comando = conexao.prepareStatement(sql);
				ResultSet resultado = comando.executeQuery()) {

			while (resultado.next()) {

				Ingresso ingresso = new Ingresso(resultado.getInt("ID_INGRESSO"), resultado.getString("TIPO"),
						resultado.getBigDecimal("PRECO"), resultado.getString("STATUS"),
						resultado.getInt("ID_FESTIVAL"), resultado.getInt("ID_PARTICIPANTE"));

				ingressos.add(ingresso);
			}
		}

		return ingressos;
	}
}
