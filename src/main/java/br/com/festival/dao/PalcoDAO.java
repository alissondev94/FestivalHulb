package br.com.festival.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.festival.connection.ConectaBD;
import br.com.festival.model.Palco;

public class PalcoDAO {

	public int cadastrar(Palco palco) throws SQLException {

		String sql = "INSERT INTO PALCO " + "(ID_PALCO, NOME_PALCO, CAPACIDADE, ID_FESTIVAL) " + "VALUES (?, ?, ?, ?)";

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql)) {

			comando.setInt(1, palco.getIdPalco());
			comando.setString(2, palco.getNomePalco());
			comando.setInt(3, palco.getCapacidade());
			comando.setInt(4, palco.getIdFestival());

			return comando.executeUpdate();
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
}
