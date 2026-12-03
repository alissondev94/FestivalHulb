package br.com.festival.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import br.com.festival.connection.ConectaBD;
import br.com.festival.model.Ingresso;

public class IngressoDAO {

	public int cadastrar(Ingresso ingresso) throws SQLException {

		String sql = "INSERT INTO INGRESSO " + "(TIPO, PRECO, STATUS, ID_FESTIVAL, ID_PARTICIPANTE) "
				+ "VALUES (?, ?, ?, ?, ?)";

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

			comando.setString(1, ingresso.getTipo());
			comando.setBigDecimal(2, ingresso.getPreco());
			comando.setString(3, ingresso.getStatus());
			comando.setInt(4, ingresso.getIdFestival());
			comando.setInt(5, ingresso.getIdParticipante());

			int resultado = comando.executeUpdate();

			try (ResultSet chave = comando.getGeneratedKeys()) {
				if (chave.next()) {
					ingresso.setIdIngresso(chave.getInt(1));
				}
			}

			return resultado;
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

	public int atualizar(Ingresso ingresso) throws SQLException {

		String sql = "UPDATE INGRESSO SET TIPO = ?, PRECO = ?, STATUS = ? WHERE ID_INGRESSO = ?";

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql)) {

			comando.setString(1, ingresso.getTipo());
			comando.setBigDecimal(2, ingresso.getPreco());
			comando.setString(3, ingresso.getStatus());
			comando.setInt(4, ingresso.getIdIngresso());

			return comando.executeUpdate();
		}
	}

	public int excluir(int idIngresso) throws SQLException {

		String sql = "DELETE FROM INGRESSO WHERE ID_INGRESSO = ?";

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql)) {

			comando.setInt(1, idIngresso);

			return comando.executeUpdate();
		}
	}
}
