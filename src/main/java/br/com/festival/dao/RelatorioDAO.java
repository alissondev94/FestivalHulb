package br.com.festival.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.festival.connection.ConectaBD;
import br.com.festival.model.FaturamentoFestival;
import br.com.festival.model.IngressoDetalhado;
import br.com.festival.model.ProgramacaoFestival;

public class RelatorioDAO {

	public List<ProgramacaoFestival> listarProgramacao(int idFestival) throws SQLException {

		String sql = "SELECT NOME_FESTIVAL, NOME_PALCO, DATA_APRESENTACAO, HORA_INICIO, HORA_FIM, NOME_ARTISTA, GENERO_MUSICAL "
				+ "FROM VW_PROGRAMACAO " + "WHERE ID_FESTIVAL = ? " + "ORDER BY DATA_APRESENTACAO, HORA_INICIO";

		List<ProgramacaoFestival> programacao = new ArrayList<>();

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql)) {

			comando.setInt(1, idFestival);

			try (ResultSet resultado = comando.executeQuery()) {

				while (resultado.next()) {

					ProgramacaoFestival item = new ProgramacaoFestival(resultado.getString("NOME_FESTIVAL"),
							resultado.getString("NOME_PALCO"), resultado.getDate("DATA_APRESENTACAO").toLocalDate(),
							resultado.getTime("HORA_INICIO").toLocalTime(), resultado.getTime("HORA_FIM").toLocalTime(),
							resultado.getString("NOME_ARTISTA"), resultado.getString("GENERO_MUSICAL"));

					programacao.add(item);
				}
			}
		}

		return programacao;
	}

	public List<IngressoDetalhado> listarIngressosDetalhados() throws SQLException {

		String sql = "SELECT I.ID_INGRESSO, PA.NOME_PARTICIPANTE, F.NOME_FESTIVAL, I.TIPO, I.PRECO, I.STATUS "
				+ "FROM INGRESSO I " + "JOIN PARTICIPANTE PA ON PA.ID_PARTICIPANTE = I.ID_PARTICIPANTE "
				+ "JOIN FESTIVAL F ON F.ID_FESTIVAL = I.ID_FESTIVAL "
				+ "ORDER BY F.NOME_FESTIVAL, PA.NOME_PARTICIPANTE";

		List<IngressoDetalhado> ingressos = new ArrayList<>();

		try (Connection conexao = ConectaBD.conectar();
				PreparedStatement comando = conexao.prepareStatement(sql);
				ResultSet resultado = comando.executeQuery()) {

			while (resultado.next()) {

				IngressoDetalhado ingresso = new IngressoDetalhado(resultado.getInt("ID_INGRESSO"),
						resultado.getString("NOME_PARTICIPANTE"), resultado.getString("NOME_FESTIVAL"),
						resultado.getString("TIPO"), resultado.getBigDecimal("PRECO"), resultado.getString("STATUS"));

				ingressos.add(ingresso);
			}
		}

		return ingressos;
	}

	public List<FaturamentoFestival> faturamentoPorFestival(BigDecimal faturamentoMinimo) throws SQLException {

		String sql = "SELECT F.NOME_FESTIVAL, COUNT(I.ID_INGRESSO) AS INGRESSOS_VALIDOS, "
				+ "SUM(I.PRECO) AS FATURAMENTO, ROUND(AVG(I.PRECO), 2) AS TICKET_MEDIO " + "FROM FESTIVAL F "
				+ "JOIN INGRESSO I ON I.ID_FESTIVAL = F.ID_FESTIVAL " + "WHERE I.STATUS <> 'cancelado' "
				+ "GROUP BY F.ID_FESTIVAL, F.NOME_FESTIVAL " + "HAVING SUM(I.PRECO) >= ? "
				+ "ORDER BY FATURAMENTO DESC";

		List<FaturamentoFestival> lista = new ArrayList<>();

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql)) {

			comando.setBigDecimal(1, faturamentoMinimo);

			try (ResultSet resultado = comando.executeQuery()) {

				while (resultado.next()) {

					FaturamentoFestival item = new FaturamentoFestival(resultado.getString("NOME_FESTIVAL"),
							resultado.getInt("INGRESSOS_VALIDOS"), resultado.getBigDecimal("FATURAMENTO"),
							resultado.getBigDecimal("TICKET_MEDIO"));

					lista.add(item);
				}
			}
		}

		return lista;
	}

	public BigDecimal consultarPercentualOcupacao(int idFestival) throws SQLException {

		String sql = "SELECT FN_PERCENTUAL_OCUPACAO(?)";

		try (Connection conexao = ConectaBD.conectar(); PreparedStatement comando = conexao.prepareStatement(sql)) {

			comando.setInt(1, idFestival);

			try (ResultSet resultado = comando.executeQuery()) {

				if (resultado.next()) {
					return resultado.getBigDecimal(1);
				}
			}
		}

		return BigDecimal.ZERO;
	}
}