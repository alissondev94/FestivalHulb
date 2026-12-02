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

import br.com.festival.model.Artista;
import br.com.festival.model.Festival;
import br.com.festival.model.Participante;
import br.com.festival.model.Palco;
import br.com.festival.model.Apresentacao;
import br.com.festival.model.Participacao;
import br.com.festival.model.Ingresso;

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

		System.out.print("ID do festival: ");
		int idFestival = scanner.nextInt();
		scanner.nextLine();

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

		System.out.print("ID do artista: ");
		int idArtista = scanner.nextInt();
		scanner.nextLine();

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

		System.out.print("ID do participante: ");
		int idParticipante = scanner.nextInt();
		scanner.nextLine();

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

		System.out.print("ID do palco: ");
		int idPalco = scanner.nextInt();
		scanner.nextLine();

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

		System.out.print("ID da apresentacao: ");
		int idApresentacao = scanner.nextInt();
		scanner.nextLine();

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

		System.out.print("ID do ingresso: ");
		int idIngresso = scanner.nextInt();
		scanner.nextLine();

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
}
