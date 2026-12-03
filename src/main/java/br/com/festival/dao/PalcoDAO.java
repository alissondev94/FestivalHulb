package br.com.festival.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import br.com.festival.connection.ConectaBD;
import br.com.festival.model.Palco;

public class PalcoDAO {

	public int cadastrar(Palco palco) throws SQLException {

		String sql = "INSERT INTO PALCO " + "(NOME_PALCO, CAPACIDADE, ID_FESTIVAL) " + "VALUES (?, ?, ?)";

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

			comando.setString(1, palco.getNomePalco());
			comando.setInt(2, palco.getCapacidade());
			comando.setInt(3, palco.getIdFestival());

			int resultado = comando.executeUpdate();

			try (ResultSet chave = comando.getGeneratedKeys()) {
				if (chave.next()) {
					palco.setIdPalco(chave.getInt(1));
				}
			}

			return resultado;
		}
	}

	public List<Palco> listarTodos() throws SQLException {

		String sql = "SELECT * FROM PALCO ORDER BY ID_PALCO";

		List<Palco> palcos = new ArrayList<>();

		try (Connection conexao = ConectaBD.conectar();
				PreparedStatement comando = conexao.prepareStatement(sql);
				ResultSet resultado = comando.executeQuery()) {

			while (resultado.next()) {

				Palco palco = new Palco(resultado.getInt("ID_PALCO"), resultado.getString("NOME_PALCO"),
						resultado.getInt("CAPACIDADE"), resultado.getInt("ID_FESTIVAL"));

				palcos.add(palco);
			}
		}

		return palcos;
	}

	public int atualizar(Palco palco) throws SQLException {

		String sql = "UPDATE PALCO SET NOME_PALCO = ?, CAPACIDADE = ?, ID_FESTIVAL = ? WHERE ID_PALCO = ?";

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql)) {

			comando.setString(1, palco.getNomePalco());
			comando.setInt(2, palco.getCapacidade());
			comando.setInt(3, palco.getIdFestival());
			comando.setInt(4, palco.getIdPalco());

			return comando.executeUpdate();
		}
	}

	public int excluir(int idPalco) throws SQLException {

		String sql = "DELETE FROM PALCO WHERE ID_PALCO = ?";

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql)) {

			comando.setInt(1, idPalco);

			return comando.executeUpdate();
		}
	}
}
