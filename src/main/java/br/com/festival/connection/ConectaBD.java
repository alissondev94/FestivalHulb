package br.com.festival.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConectaBD {

	private static final String URL = System.getenv("FESTIVAL_DB_URL");
	private static final String USUARIO = System.getenv("FESTIVAL_DB_USER");
	private static final String SENHA = System.getenv("FESTIVAL_DB_PASSWORD");

	public static Connection conectar() throws SQLException {

		if (URL == null || USUARIO == null || SENHA == null) {
			throw new SQLException("Configuracoes de conexao com o banco nao encontradas.");
		}

		return DriverManager.getConnection(URL, USUARIO, SENHA);
	}
}
