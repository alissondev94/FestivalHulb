package br.com.festival.application;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import br.com.festival.dao.ArtistaDAO;
import br.com.festival.dao.FestivalDAO;
import br.com.festival.dao.ParticipanteDAO;
import br.com.festival.dao.PalcoDAO;
import br.com.festival.dao.ApresentacaoDAO;
import br.com.festival.dao.ParticipacaoDAO;
import br.com.festival.dao.IngressoDAO;
import br.com.festival.dao.RelatorioDAO;

import br.com.festival.model.Artista;
import br.com.festival.model.Festival;
import br.com.festival.model.Participante;
import br.com.festival.model.Palco;
import br.com.festival.model.Apresentacao;
import br.com.festival.model.Participacao;
import br.com.festival.model.Ingresso;
import br.com.festival.model.FaturamentoFestival;
import br.com.festival.model.IngressoDetalhado;
import br.com.festival.model.ProgramacaoFestival;

public class Main {

	private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	private static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		int opcao;

		do {

			System.out.println("\n===== FESTIVALHULB =====");

			System.out.println("1 - Cadastrar festival");
			System.out.println("2 - Consultar festivais");
			System.out.println("3 - Cadastrar artista/banda");
			System.out.println("4 - Consultar artistas/bandas");
			System.out.println("5 - Cadastrar participante");
			System.out.println("6 - Consultar participantes");
			System.out.println("7 - Cadastrar palco");
			System.out.println("8 - Consultar palcos");
			System.out.println("9 - Cadastrar apresentacao");
			System.out.println("10 - Consultar apresentacoes");
			System.out.println("11 - Cadastrar participacao");
			System.out.println("12 - Consultar participacoes");
			System.out.println("13 - Comprar ingresso");
			System.out.println("14 - Consultar ingressos");
			System.out.println("15 - Alterar registro");
			System.out.println("16 - Excluir registro");
			System.out.println("17 - Relatorios");
			System.out.println("0 - Sair");

			System.out.print("\nEscolha uma opcao: ");

			opcao = scanner.nextInt();
			scanner.nextLine();

			switch (opcao) {

			case 1:
				cadastrarFestival(scanner);
				break;

			case 2:
				consultarFestivais();
				break;

			case 3:
				cadastrarArtista(scanner);
				break;

			case 4:
				consultarArtistas();
				break;

			case 5:
				cadastrarParticipante(scanner);
				break;

			case 6:
				consultarParticipantes();
				break;

			case 7:
				cadastrarPalco(scanner);
				break;

			case 8:
				consultarPalcos();
				break;

			case 9:
				cadastrarApresentacao(scanner);
				break;

			case 10:
				consultarApresentacoes();
				break;

			case 11:
				cadastrarParticipacao(scanner);
				break;

			case 12:
				consultarParticipacoes();
				break;

			case 13:
				cadastrarIngresso(scanner);
				break;

			case 14:
				consultarIngressos();
				break;

			case 15:
				alterarRegistro(scanner);
				break;

			case 16:
				excluirRegistro(scanner);
				break;

			case 17:
				menuRelatorios(scanner);
				break;

			case 0:
				System.out.println("\nEncerrando o FestivalHulb...");
				break;

			default:
				System.out.println("\nOpcao invalida! Tente novamente.");
			}

		} while (opcao != 0);

		scanner.close();
	}

	public static void cadastrarFestival(Scanner scanner) {

		System.out.println("\n===== CADASTRO DE FESTIVAL =====");

		int idFestival = 0; // o ID e gerado automaticamente pelo banco

		System.out.print("Nome do festival: ");
		String nomeFestival = scanner.nextLine();

		System.out.print("Local do evento: ");
		String localEvento = scanner.nextLine();

		LocalDate dataInicio;
		LocalDate dataFim;

		try {

			System.out.print("Data de inicio (DD/MM/AAAA): ");
			dataInicio = LocalDate.parse(scanner.nextLine(), FORMATO_DATA);

			System.out.print("Data de fim (DD/MM/AAAA): ");
			dataFim = LocalDate.parse(scanner.nextLine(), FORMATO_DATA);

			if (dataFim.isBefore(dataInicio)) {
				System.out.println("\nErro: a data de fim nao pode ser anterior a data de inicio.");
				return;
			}

		} catch (DateTimeParseException e) {

			System.out.println("\nFormato de data invalido. Utilize DD/MM/AAAA.");
			return;
		}

		Festival festival = new Festival(idFestival, nomeFestival, localEvento, dataInicio, dataFim);

		FestivalDAO festivalDAO = new FestivalDAO();

		try {

			int resultado = festivalDAO.cadastrar(festival);

			if (resultado > 0) {
				System.out.println("\nFestival cadastrado com sucesso!");
				System.out.println("ID gerado: " + festival.getIdFestival());
			} else {
				System.out.println("\nNenhum festival foi cadastrado.");
			}

		} catch (SQLException e) {

			System.out.println("\nErro ao cadastrar festival.");
			e.printStackTrace();
		}
	}

	public static void consultarFestivais() {

		FestivalDAO festivalDAO = new FestivalDAO();

		try {

			List<Festival> festivais = festivalDAO.listarTodos();

			System.out.println("\n===== FESTIVAIS CADASTRADOS =====");

			if (festivais.isEmpty()) {

				System.out.println("Nenhum festival cadastrado.");

			} else {

				for (Festival festival : festivais) {

					System.out.println("------------------------------");
					System.out.println("ID: " + festival.getIdFestival());
					System.out.println("Nome: " + festival.getNomeFestival());
					System.out.println("Local: " + festival.getLocalEvento());
					System.out.println("Data de inicio: " + festival.getDataInicio().format(FORMATO_DATA));
					System.out.println("Data de fim: " + festival.getDataFim().format(FORMATO_DATA));
				}

				System.out.println("------------------------------");
			}

		} catch (SQLException e) {

			System.out.println("\nErro ao consultar festivais.");
			e.printStackTrace();
		}
	}

	public static void cadastrarArtista(Scanner scanner) {

		System.out.println("\n===== CADASTRO DE ARTISTA/BANDA =====");

		int idArtista = 0; // o ID e gerado automaticamente pelo banco

		System.out.print("Nome do artista/banda: ");
		String nomeArtista = scanner.nextLine();

		System.out.print("Genero musical: ");
		String generoMusical = scanner.nextLine();

		Artista artista = new Artista(idArtista, nomeArtista, generoMusical);

		ArtistaDAO artistaDAO = new ArtistaDAO();

		try {

			int resultado = artistaDAO.cadastrar(artista);

			if (resultado > 0) {
				System.out.println("\nArtista/banda cadastrado com sucesso!");
				System.out.println("ID gerado: " + artista.getIdArtista());
			} else {
				System.out.println("\nNenhum artista foi cadastrado.");
			}

		} catch (SQLException e) {

			System.out.println("\nErro ao cadastrar artista/banda.");
			e.printStackTrace();
		}
	}

	public static void consultarArtistas() {

		ArtistaDAO artistaDAO = new ArtistaDAO();

		try {

			List<Artista> artistas = artistaDAO.listarTodos();

			System.out.println("\n===== ARTISTAS/BANDAS CADASTRADOS =====");

			if (artistas.isEmpty()) {

				System.out.println("Nenhum artista/banda cadastrado.");

			} else {

				for (Artista artista : artistas) {

					System.out.println("------------------------------");
					System.out.println("ID: " + artista.getIdArtista());
					System.out.println("Nome: " + artista.getNomeArtista());
					System.out.println("Genero musical: " + artista.getGeneroMusical());
				}

				System.out.println("------------------------------");
			}

		} catch (SQLException e) {

			System.out.println("\nErro ao consultar artistas/bandas.");
			e.printStackTrace();
		}
	}

	public static void cadastrarParticipante(Scanner scanner) {

		System.out.println("\n===== CADASTRO DE PARTICIPANTE =====");

		int idParticipante = 0; // o ID e gerado automaticamente pelo banco

		System.out.print("Nome do participante: ");
		String nomeParticipante = scanner.nextLine();

		System.out.print("CPF (somente numeros): ");
		String cpf = scanner.nextLine();

		System.out.print("Email (opcional): ");
		String email = scanner.nextLine();

		if (email.isEmpty()) {
			email = null;
		}

		Participante participante = new Participante(idParticipante, nomeParticipante, cpf, email);

		ParticipanteDAO participanteDAO = new ParticipanteDAO();

		try {

			int resultado = participanteDAO.cadastrar(participante);

			if (resultado > 0) {
				System.out.println("\nParticipante cadastrado com sucesso!");
				System.out.println("ID gerado: " + participante.getIdParticipante());
			} else {
				System.out.println("\nNenhum participante foi cadastrado.");
			}

		} catch (SQLException e) {

			System.out.println("\nErro ao cadastrar participante.");
			e.printStackTrace();
		}
	}

	public static void consultarParticipantes() {

		ParticipanteDAO participanteDAO = new ParticipanteDAO();

		try {

			List<Participante> participantes = participanteDAO.listarTodos();

			System.out.println("\n===== PARTICIPANTES CADASTRADOS =====");

			if (participantes.isEmpty()) {

				System.out.println("Nenhum participante cadastrado.");

			} else {

				for (Participante participante : participantes) {

					System.out.println("------------------------------");
					System.out.println("ID: " + participante.getIdParticipante());
					System.out.println("Nome: " + participante.getNomeParticipante());
					System.out.println("CPF: " + participante.getCpf());
					System.out.println("Email: " + participante.getEmail());
				}

				System.out.println("------------------------------");
			}

		} catch (SQLException e) {

			System.out.println("\nErro ao consultar participantes.");
			e.printStackTrace();
		}
	}

	public static void cadastrarPalco(Scanner scanner) {

		System.out.println("\n===== CADASTRO DE PALCO =====");

		int idPalco = 0; // o ID e gerado automaticamente pelo banco

		System.out.print("Nome do palco: ");
		String nomePalco = scanner.nextLine();

		System.out.print("Capacidade: ");
		int capacidade = scanner.nextInt();

		System.out.print("ID do festival: ");
		int idFestival = scanner.nextInt();
		scanner.nextLine();

		Palco palco = new Palco(idPalco, nomePalco, capacidade, idFestival);

		PalcoDAO palcoDAO = new PalcoDAO();

		try {

			int resultado = palcoDAO.cadastrar(palco);

			if (resultado > 0) {
				System.out.println("\nPalco cadastrado com sucesso!");
				System.out.println("ID gerado: " + palco.getIdPalco());
			} else {
				System.out.println("\nNenhum palco foi cadastrado.");
			}

		} catch (SQLException e) {

			System.out.println("\nErro ao cadastrar palco.");
			e.printStackTrace();
		}
	}

	public static void consultarPalcos() {

		PalcoDAO palcoDAO = new PalcoDAO();

		try {

			List<Palco> palcos = palcoDAO.listarTodos();

			System.out.println("\n===== PALCOS CADASTRADOS =====");

			if (palcos.isEmpty()) {

				System.out.println("Nenhum palco cadastrado.");

			} else {

				for (Palco palco : palcos) {

					System.out.println("------------------------------");
					System.out.println("ID: " + palco.getIdPalco());
					System.out.println("Nome: " + palco.getNomePalco());
					System.out.println("Capacidade: " + palco.getCapacidade());
					System.out.println("ID do festival: " + palco.getIdFestival());
				}

				System.out.println("------------------------------");
			}

		} catch (SQLException e) {

			System.out.println("\nErro ao consultar palcos.");
			e.printStackTrace();
		}
	}

	public static void cadastrarApresentacao(Scanner scanner) {

		System.out.println("\n===== CADASTRO DE APRESENTACAO =====");

		int idApresentacao = 0; // o ID e gerado automaticamente pelo banco

		LocalDate dataApresentacao;
		LocalTime horaInicio;
		LocalTime horaFim;

		try {

			System.out.print("Data da apresentacao (DD/MM/AAAA): ");
			dataApresentacao = LocalDate.parse(scanner.nextLine(), FORMATO_DATA);

			System.out.print("Hora de inicio (HH:mm): ");
			horaInicio = LocalTime.parse(scanner.nextLine(), FORMATO_HORA);

			System.out.print("Hora de fim (HH:mm): ");
			horaFim = LocalTime.parse(scanner.nextLine(), FORMATO_HORA);

			if (!horaFim.isAfter(horaInicio)) {

				System.out.println("\nErro: o horario de fim deve ser posterior ao horario de inicio.");
				return;
			}

		} catch (DateTimeParseException e) {

			System.out.println("\nFormato de data ou horario invalido.");
			System.out.println("Utilize data DD/MM/AAAA e horario HH:mm.");
			return;
		}

		System.out.print("ID do artista: ");
		int idArtista = scanner.nextInt();

		System.out.print("ID do palco: ");
		int idPalco = scanner.nextInt();
		scanner.nextLine();

		Apresentacao apresentacao = new Apresentacao(idApresentacao, dataApresentacao, horaInicio, horaFim, idArtista,
				idPalco);

		ApresentacaoDAO apresentacaoDAO = new ApresentacaoDAO();

		try {

			int resultado = apresentacaoDAO.cadastrar(apresentacao);

			if (resultado > 0) {
				System.out.println("\nApresentacao cadastrada com sucesso!");
				System.out.println("ID gerado: " + apresentacao.getIdApresentacao());
			} else {
				System.out.println("\nNenhuma apresentacao foi cadastrada.");
			}

		} catch (SQLException e) {

			System.out.println("\nErro ao cadastrar apresentacao.");
			e.printStackTrace();
		}
	}

	public static void consultarApresentacoes() {

		ApresentacaoDAO apresentacaoDAO = new ApresentacaoDAO();

		try {

			List<Apresentacao> apresentacoes = apresentacaoDAO.listarTodos();

			System.out.println("\n===== APRESENTACOES CADASTRADAS =====");

			if (apresentacoes.isEmpty()) {

				System.out.println("Nenhuma apresentacao cadastrada.");

			} else {

				for (Apresentacao apresentacao : apresentacoes) {

					System.out.println("------------------------------");
					System.out.println("ID: " + apresentacao.getIdApresentacao());
					System.out.println("Data: " + apresentacao.getDataApresentacao().format(FORMATO_DATA));
					System.out.println("Inicio: " + apresentacao.getHoraInicio().format(FORMATO_HORA));
					System.out.println("Fim: " + apresentacao.getHoraFim().format(FORMATO_HORA));
					System.out.println("ID Artista: " + apresentacao.getIdArtista());
					System.out.println("ID Palco: " + apresentacao.getIdPalco());
				}

				System.out.println("------------------------------");
			}

		} catch (SQLException e) {

			System.out.println("\nErro ao consultar apresentacoes.");
			e.printStackTrace();
		}
	}

	public static void cadastrarParticipacao(Scanner scanner) {

		System.out.println("\n===== CADASTRO DE PARTICIPACAO =====");

		System.out.print("ID do festival: ");
		int idFestival = scanner.nextInt();

		System.out.print("ID do participante: ");
		int idParticipante = scanner.nextInt();
		scanner.nextLine();

		LocalDate dataCompra = LocalDate.now();

		Participacao participacao = new Participacao(idFestival, idParticipante, dataCompra);

		ParticipacaoDAO participacaoDAO = new ParticipacaoDAO();

		try {

			int resultado = participacaoDAO.cadastrar(participacao);

			if (resultado > 0) {

				System.out.println("\nParticipacao cadastrada com sucesso!");
				System.out.println("Data da compra: " + dataCompra.format(FORMATO_DATA));

			} else {

				System.out.println("\nNenhuma participacao foi cadastrada.");
			}

		} catch (SQLException e) {

			System.out.println("\nErro ao cadastrar participacao.");
			e.printStackTrace();
		}
	}

	public static void consultarParticipacoes() {

		ParticipacaoDAO participacaoDAO = new ParticipacaoDAO();

		try {

			List<Participacao> participacoes = participacaoDAO.listarTodos();

			System.out.println("\n===== PARTICIPACOES CADASTRADAS =====");

			if (participacoes.isEmpty()) {

				System.out.println("Nenhuma participacao cadastrada.");

			} else {

				for (Participacao participacao : participacoes) {

					System.out.println("------------------------------");
					System.out.println("ID Festival: " + participacao.getIdFestival());
					System.out.println("ID Participante: " + participacao.getIdParticipante());
					System.out.println("Data da compra: " + participacao.getDataCompra().format(FORMATO_DATA));
				}

				System.out.println("------------------------------");
			}

		} catch (SQLException e) {

			System.out.println("\nErro ao consultar participacoes.");
			e.printStackTrace();
		}
	}

	public static void cadastrarIngresso(Scanner scanner) {

		System.out.println("\n===== COMPRA DE INGRESSO =====");

		int idIngresso = 0; // o ID e gerado automaticamente pelo banco

		System.out.print("Tipo do ingresso: ");
		String tipo = scanner.nextLine();

		BigDecimal preco;

		try {

			System.out.print("Preco do ingresso (ex: 150.50): ");
			preco = new BigDecimal(scanner.nextLine());

		} catch (NumberFormatException e) {

			System.out.println("\nPreco invalido. Utilize ponto decimal.");
			System.out.println("Exemplo: 150.50");
			return;
		}

		System.out.print("Status do ingresso: ");
		String status = scanner.nextLine();

		System.out.print("ID do festival: ");
		int idFestival = scanner.nextInt();

		System.out.print("ID do participante: ");
		int idParticipante = scanner.nextInt();
		scanner.nextLine();

		Ingresso ingresso = new Ingresso(idIngresso, tipo, preco, status, idFestival, idParticipante);

		IngressoDAO ingressoDAO = new IngressoDAO();

		try {

			int resultado = ingressoDAO.cadastrar(ingresso);

			if (resultado > 0) {
				System.out.println("\nIngresso cadastrado com sucesso!");
				System.out.println("ID gerado: " + ingresso.getIdIngresso());
			} else {
				System.out.println("\nNenhum ingresso foi cadastrado.");
			}

		} catch (SQLException e) {

			System.out.println("\nErro ao cadastrar ingresso.");
			e.printStackTrace();
		}
	}

	public static void consultarIngressos() {

		IngressoDAO ingressoDAO = new IngressoDAO();

		try {

			List<Ingresso> ingressos = ingressoDAO.listarTodos();

			System.out.println("\n===== INGRESSOS CADASTRADOS =====");

			if (ingressos.isEmpty()) {

				System.out.println("Nenhum ingresso cadastrado.");

			} else {

				for (Ingresso ingresso : ingressos) {

					System.out.println("------------------------------");
					System.out.println("ID: " + ingresso.getIdIngresso());
					System.out.println("Tipo: " + ingresso.getTipo());
					System.out.println("Preco: R$ " + ingresso.getPreco());
					System.out.println("Status: " + ingresso.getStatus());
					System.out.println("ID Festival: " + ingresso.getIdFestival());
					System.out.println("ID Participante: " + ingresso.getIdParticipante());
				}

				System.out.println("------------------------------");
			}

		} catch (SQLException e) {

			System.out.println("\nErro ao consultar ingressos.");
			e.printStackTrace();
		}
	}

	public static void alterarRegistro(Scanner scanner) {

		System.out.println("\n===== ALTERAR REGISTRO =====");
		System.out.println("1 - Festival");
		System.out.println("2 - Artista/banda");
		System.out.println("3 - Participante");
		System.out.println("4 - Palco");
		System.out.println("5 - Apresentacao");
		System.out.println("6 - Ingresso");
		System.out.print("\nO que deseja alterar? ");
		int tipo = scanner.nextInt();
		scanner.nextLine();

		try {

			int resultado;

			switch (tipo) {

			case 1:
				System.out.print("ID do festival: ");
				int idFestival = scanner.nextInt();
				scanner.nextLine();
				System.out.print("Novo nome: ");
				String nomeFestival = scanner.nextLine();
				System.out.print("Novo local: ");
				String localEvento = scanner.nextLine();
				System.out.print("Nova data de inicio (DD/MM/AAAA): ");
				LocalDate dataInicio = LocalDate.parse(scanner.nextLine(), FORMATO_DATA);
				System.out.print("Nova data de fim (DD/MM/AAAA): ");
				LocalDate dataFim = LocalDate.parse(scanner.nextLine(), FORMATO_DATA);
				resultado = new FestivalDAO()
						.atualizar(new Festival(idFestival, nomeFestival, localEvento, dataInicio, dataFim));
				break;

			case 2:
				System.out.print("ID do artista/banda: ");
				int idArtista = scanner.nextInt();
				scanner.nextLine();
				System.out.print("Novo nome: ");
				String nomeArtista = scanner.nextLine();
				System.out.print("Novo genero musical: ");
				String generoMusical = scanner.nextLine();
				resultado = new ArtistaDAO().atualizar(new Artista(idArtista, nomeArtista, generoMusical));
				break;

			case 3:
				System.out.print("ID do participante: ");
				int idParticipante = scanner.nextInt();
				scanner.nextLine();
				System.out.print("Novo nome: ");
				String nomeParticipante = scanner.nextLine();
				System.out.print("Novo CPF (somente numeros): ");
				String cpf = scanner.nextLine();
				System.out.print("Novo email (opcional): ");
				String email = scanner.nextLine();
				if (email.isEmpty()) {
					email = null;
				}
				resultado = new ParticipanteDAO()
						.atualizar(new Participante(idParticipante, nomeParticipante, cpf, email));
				break;

			case 4:
				System.out.print("ID do palco: ");
				int idPalco = scanner.nextInt();
				scanner.nextLine();
				System.out.print("Novo nome: ");
				String nomePalco = scanner.nextLine();
				System.out.print("Nova capacidade: ");
				int capacidade = scanner.nextInt();
				System.out.print("ID do festival: ");
				int idFestivalPalco = scanner.nextInt();
				scanner.nextLine();
				resultado = new PalcoDAO().atualizar(new Palco(idPalco, nomePalco, capacidade, idFestivalPalco));
				break;

			case 5:
				System.out.print("ID da apresentacao: ");
				int idApresentacao = scanner.nextInt();
				scanner.nextLine();
				System.out.print("Nova data (DD/MM/AAAA): ");
				LocalDate dataApresentacao = LocalDate.parse(scanner.nextLine(), FORMATO_DATA);
				System.out.print("Novo horario de inicio (HH:mm): ");
				LocalTime horaInicio = LocalTime.parse(scanner.nextLine(), FORMATO_HORA);
				System.out.print("Novo horario de fim (HH:mm): ");
				LocalTime horaFim = LocalTime.parse(scanner.nextLine(), FORMATO_HORA);
				System.out.print("ID do artista: ");
				int idArtistaShow = scanner.nextInt();
				System.out.print("ID do palco: ");
				int idPalcoShow = scanner.nextInt();
				scanner.nextLine();
				resultado = new ApresentacaoDAO().atualizar(new Apresentacao(idApresentacao, dataApresentacao,
						horaInicio, horaFim, idArtistaShow, idPalcoShow));
				break;

			case 6:
				System.out.print("ID do ingresso: ");
				int idIngresso = scanner.nextInt();
				scanner.nextLine();
				System.out.print("Novo tipo: ");
				String tipoIngresso = scanner.nextLine();
				System.out.print("Novo preco (ex: 150.50): ");
				BigDecimal preco = new BigDecimal(scanner.nextLine());
				System.out.print("Novo status (ativo / utilizado / cancelado): ");
				String status = scanner.nextLine();
				resultado = new IngressoDAO().atualizar(new Ingresso(idIngresso, tipoIngresso, preco, status, 0, 0));
				break;

			default:
				System.out.println("\nOpcao invalida!");
				return;
			}

			if (resultado > 0) {
				System.out.println("\nRegistro alterado com sucesso!");
			} else {
				System.out.println("\nNenhum registro encontrado com esse ID.");
			}

		} catch (DateTimeParseException e) {

			System.out.println("\nFormato invalido. Utilize data DD/MM/AAAA e horario HH:mm.");

		} catch (NumberFormatException e) {

			System.out.println("\nPreco invalido. Utilize ponto decimal. Exemplo: 150.50");

		} catch (SQLException e) {

			mostrarErroDoBanco("Erro ao alterar registro.", e);
		}
	}

	public static void excluirRegistro(Scanner scanner) {

		System.out.println("\n===== EXCLUIR REGISTRO =====");
		System.out.println("1 - Festival");
		System.out.println("2 - Artista/banda");
		System.out.println("3 - Participante");
		System.out.println("4 - Palco");
		System.out.println("5 - Apresentacao");
		System.out.println("6 - Ingresso");
		System.out.println("7 - Participacao");
		System.out.print("\nO que deseja excluir? ");
		int tipo = scanner.nextInt();
		scanner.nextLine();

		try {

			int resultado;

			switch (tipo) {

			case 1:
				System.out.print("ID do festival: ");
				resultado = new FestivalDAO().excluir(scanner.nextInt());
				break;

			case 2:
				System.out.print("ID do artista/banda: ");
				resultado = new ArtistaDAO().excluir(scanner.nextInt());
				break;

			case 3:
				System.out.print("ID do participante: ");
				resultado = new ParticipanteDAO().excluir(scanner.nextInt());
				break;

			case 4:
				System.out.print("ID do palco: ");
				resultado = new PalcoDAO().excluir(scanner.nextInt());
				break;

			case 5:
				System.out.print("ID da apresentacao: ");
				resultado = new ApresentacaoDAO().excluir(scanner.nextInt());
				break;

			case 6:
				System.out.print("ID do ingresso: ");
				resultado = new IngressoDAO().excluir(scanner.nextInt());
				break;

			case 7:
				System.out.print("ID do festival: ");
				int idFestival = scanner.nextInt();
				System.out.print("ID do participante: ");
				int idParticipante = scanner.nextInt();
				resultado = new ParticipacaoDAO().excluir(idFestival, idParticipante);
				break;

			default:
				System.out.println("\nOpcao invalida!");
				return;
			}

			scanner.nextLine();

			if (resultado > 0) {
				System.out.println("\nRegistro excluido com sucesso!");
			} else {
				System.out.println("\nNenhum registro encontrado com esse ID.");
			}

		} catch (SQLException e) {

			scanner.nextLine();
			mostrarErroDoBanco("Erro ao excluir registro.", e);
		}
	}

	public static void menuRelatorios(Scanner scanner) {

		System.out.println("\n===== RELATORIOS =====");
		System.out.println("1 - Programacao de um festival (VIEW)");
		System.out.println("2 - Ingressos com nome do participante e do festival (JOIN)");
		System.out.println("3 - Faturamento por festival (JOIN + GROUP BY + HAVING + ORDER BY)");
		System.out.print("\nEscolha um relatorio: ");
		int tipo = scanner.nextInt();
		scanner.nextLine();

		RelatorioDAO relatorioDAO = new RelatorioDAO();

		try {

			switch (tipo) {

			case 1:
				System.out.print("ID do festival: ");
				int idFestival = scanner.nextInt();
				scanner.nextLine();

				List<ProgramacaoFestival> programacao = relatorioDAO.listarProgramacao(idFestival);
				BigDecimal percentualOcupacao = relatorioDAO.consultarPercentualOcupacao(idFestival);

				System.out.println("\n===== PROGRAMACAO DO FESTIVAL =====");

				if (programacao.isEmpty()) {
					System.out.println("Nenhuma apresentacao encontrada para esse festival.");
				} else {
					System.out.println("Festival: " + programacao.get(0).getNomeFestival());
					for (ProgramacaoFestival item : programacao) {
						System.out.println("------------------------------");
						System.out.println("Data: " + item.getDataApresentacao().format(FORMATO_DATA));
						System.out.println("Horario: " + item.getHoraInicio().format(FORMATO_HORA) + " as "
								+ item.getHoraFim().format(FORMATO_HORA));
						System.out.println("Palco: " + item.getNomePalco());
						System.out.println("Artista: " + item.getNomeArtista() + " (" + item.getGeneroMusical() + ")");
					}
					System.out.println("------------------------------");
				}

				System.out.println("Percentual de ocupacao: " + percentualOcupacao.toPlainString() + "%");
				break;

			case 2:
				List<IngressoDetalhado> ingressos = relatorioDAO.listarIngressosDetalhados();

				System.out.println("\n===== INGRESSOS DETALHADOS =====");

				for (IngressoDetalhado ingresso : ingressos) {
					System.out.println("------------------------------");
					System.out.println("Ingresso: " + ingresso.getIdIngresso());
					System.out.println("Participante: " + ingresso.getNomeParticipante());
					System.out.println("Festival: " + ingresso.getNomeFestival());
					System.out.println("Tipo: " + ingresso.getTipo() + " | Preco: R$ " + ingresso.getPreco()
							+ " | Status: " + ingresso.getStatus());
				}
				System.out.println("------------------------------");
				break;

			case 3:
				System.out.print("Faturamento minimo (ex: 500): ");
				BigDecimal minimo = new BigDecimal(scanner.nextLine());

				List<FaturamentoFestival> faturamentos = relatorioDAO.faturamentoPorFestival(minimo);

				System.out.println("\n===== FATURAMENTO POR FESTIVAL =====");
				System.out.println(
						"Festivais com faturamento de pelo menos R$ " + minimo + ", sem contar ingressos cancelados:");

				if (faturamentos.isEmpty()) {
					System.out.println("Nenhum festival atingiu esse valor.");
				} else {
					for (FaturamentoFestival item : faturamentos) {
						System.out.println("------------------------------");
						System.out.println("Festival: " + item.getNomeFestival());
						System.out.println("Ingressos validos: " + item.getIngressosValidos());
						System.out.println("Faturamento: R$ " + item.getFaturamento());
						System.out.println("Ticket medio: R$ " + item.getTicketMedio());
					}
					System.out.println("------------------------------");
				}
				break;

			default:
				System.out.println("\nOpcao invalida!");
			}

		} catch (NumberFormatException e) {

			System.out.println("\nValor invalido. Utilize ponto decimal. Exemplo: 500.00");

		} catch (SQLException e) {

			mostrarErroDoBanco("Erro ao gerar relatorio.", e);
		}
	}

	public static void mostrarErroDoBanco(String mensagem, SQLException e) {

		System.out.println("\n" + mensagem);

		String estado = e.getSQLState() == null ? "" : e.getSQLState();

		if (estado.equals("23503")) {
			System.out.println("Motivo: o registro esta ligado a outra tabela (chave estrangeira).");
		} else if (estado.equals("23505")) {
			System.out.println("Motivo: ja existe um registro com esse ID, CPF ou email.");
		} else if (estado.equals("23514")) {
			System.out.println("Motivo: valor nao permitido pelas regras do banco.");
		} else {
			String detalhe = e.getMessage() == null ? "" : e.getMessage().split("\\R")[0];
			System.out.println("Motivo: " + detalhe.replace("ERROR: ", "").replace("ERRO: ", ""));
		}
	}
}