package commons.generators;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * Refactored by Gemini - 2024 Original purpose: Robot data generation for
 * ReclameAqui
 */
public class Generators {

	private static final Random RANDOM = ThreadLocalRandom.current();

	// --- MÉTODOS AUXILIARES (O "Cérebro" da classe) ---

	private static String pickRandom(String source) {
		String[] options = source.split("/");
		return options[RANDOM.nextInt(options.length)];
	}

	public static int randomInt(int min, int max) {
		return RANDOM.nextInt((max - min) + 1) + min;
	}

	// --- GENERATORS ---

	public static String generateBirthDate() {
		// 1. Define um intervalo de anos para gerar adultos (ex: nascidos entre 1965 e
		// 2005)
		int year = ThreadLocalRandom.current().nextInt(1965, 2006);

		// 2. Sorteia um mês aleatório
		int month = ThreadLocalRandom.current().nextInt(1, 13);

		// 3. Sorteia um dia válido para aquele mês e ano (evita erros em meses de 30
		// dias ou bissextos)
		LocalDate baseDate = LocalDate.of(year, month, 1);
		int maxDay = baseDate.lengthOfMonth();
		int day = ThreadLocalRandom.current().nextInt(1, maxDay + 1);

		// 4. Monta a data e formata no padrão brasileiro
		LocalDate birthDate = LocalDate.of(year, month, day);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("ddMMyyyy");

		return birthDate.format(formatter);
	}

	// --- GERADORES DE PLACA ---

	/**
	 * Gera uma placa no padrão atual MERCOSUL (Ex: ABC1D23)
	 */
	public static String generateMercosulPlate() {
		String letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

		StringBuilder sb = new StringBuilder();

		// 3 Primeiras Letras
		for (int i = 0; i < 3; i++) {
			sb.append(letters.charAt(RANDOM.nextInt(letters.length())));
		}

		// 1 Número
		sb.append(RANDOM.nextInt(10));

		// 1 Letra (Posição do 5º caractere no Mercosul)
		sb.append(letters.charAt(RANDOM.nextInt(letters.length())));

		// 2 Números Finais
		sb.append(RANDOM.nextInt(10));
		sb.append(RANDOM.nextInt(10));

		return sb.toString();
	}

	/**
	 * Gera uma placa no padrão ANTIGO (Ex: ABC1234)
	 */
	public static String generateOldPlate() {
		String letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

		StringBuilder sb = new StringBuilder();

		// 3 Letras
		for (int i = 0; i < 3; i++) {
			sb.append(letters.charAt(RANDOM.nextInt(letters.length())));
		}

		// 4 Números
		for (int i = 0; i < 4; i++) {
			sb.append(RANDOM.nextInt(10));
		}

		return sb.toString();
	}
	
	
	
	public static String generateCEP() {
	    List<String> cepsValidos = Arrays.asList(
	        "01001-000", "01310-100", "04571-010", "02033-000", "05407-002",
	        "08210-040", "01202-001", "03178-200", "04001-001", "05001-000",
	        "01153-000", "04101-300", "03012-000", "02011-000", "05508-000",
	        "08010-000", "09010-000", "11010-000", "12245-000", "13010-000",
	        "14010-000", "15010-000", "16010-000", "17010-000", "18010-000",
	        "19010-000", "06010-000", "07010-000", "04533-010", "01414-001"
	    );

	    Random random = new Random();
	    return cepsValidos.get(random.nextInt(cepsValidos.size()));
	}

	public static String generateMotherName() {
		// 1. Lista de nomes femininos comuns
		String[] firstNames = { "Maria", "Ana", "Adriana", "Luciana", "Sonia", "Sandra", "Marcia", "Aline", "Patrícia",
				"Fernanda", "Cláudia", "Regina", "Antônia", "Rosa", "Tereza", "Margarida", "Elisabete", "Silvana",
				"Eliane" };

		// 2. Lista de sobrenomes comuns
		String[] lastNames = { "Silva", "Santos", "Oliveira", "Souza", "Rodrigues", "Ferreira", "Alves", "Pereira",
				"Lima", "Gomes", "Costa", "Ribeiro", "Martins", "Carvalho", "Almeida", "Lopes", "Soares", "Barbosa",
				"Vieira" };

		// 3. Sorteia um de cada lista
		String firstName = firstNames[ThreadLocalRandom.current().nextInt(firstNames.length)];
		String lastName1 = lastNames[ThreadLocalRandom.current().nextInt(lastNames.length)];
		String lastName2 = lastNames[ThreadLocalRandom.current().nextInt(lastNames.length)];

		// 4. Garante que os sobrenomes não sejam iguais
		while (lastName1.equals(lastName2)) {
			lastName2 = lastNames[ThreadLocalRandom.current().nextInt(lastNames.length)];
		}

		// Retorna Nome + Dois Sobrenomes (ex: Maria Silva Oliveira)
		return firstName + " " + lastName1 + " " + lastName2;
	}

	public static String generateCNPJ() {
		int[] n = IntStream.range(0, 12).map(i -> RANDOM.nextInt(9)).toArray();

		int d1 = calculateDigit(n, new int[] { 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2 });
		int d2 = calculateDigit(appendElement(n, d1), new int[] { 6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2 });

		return formatArray(n) + d1 + d2;
	}

	public static String geradorCPF() {
		int[] n = IntStream.range(0, 9).map(i -> RANDOM.nextInt(9)).toArray();

		int d1 = calculateDigit(n, new int[] { 10, 9, 8, 7, 6, 5, 4, 3, 2 });
		int d2 = calculateDigit(appendElement(n, d1), new int[] { 11, 10, 9, 8, 7, 6, 5, 4, 3, 2 });

		return formatArray(n) + d1 + d2;
	}

	public static String generateNamesCompany() {
		String base = "oficina/restaurante/imobiliaria/lanchonete/loja/adega/pastelaria/farmacia/posto de gasolina/mercado/shopping/hospital";
		return pickRandom(base) + randomInt(1000, 9999);
	}

	public static String generateEmail() {
		// Mantendo a essência do seu mr.robot+
		return "rcardoso1904" + randomInt(100000, 999999) + "@gmail.com";
	}

	public static String generateTel() {
		String ddd = pickRandom("11/12/13/14/15");
		long numero = 900000000L + RANDOM.nextInt(100000000); // Garante 9 dígitos começando com 9
		return ddd + numero;
	}

	public static String generateDate() {
		// Gera uma data entre 1940 e 1996 como no original
		int year = randomInt(1940, 1996);
		LocalDate date = LocalDate.of(year, randomInt(1, 12), randomInt(1, 28));
		return date.format(DateTimeFormatter.ofPattern("ddMMyyyy"));
	}

	public static String generateDateRegisterPurchaseAtual() {
		return LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
	}

	public static String generateAddressPublicPlace() {
		String logradouros = "JOSE PAIVA/FALCOES/BENFICA/POUSO REDONDO/MONTEIRO LOBATO/SAO MIGUEL/ARAUJO/DAS PETUNIAS/MARGARIDA/FARIA LIMA/ASSUNCAO/SANTOS DUMMONT";
		return pickRandom(logradouros);
	}

	public static String generateNameProducts() {
		String products = "Televisao/Telefone/Impressora/Notebook/Celular/Roupas/Computador/Aspirador/Armario/Geladeira/Fogao";
		return pickRandom(products);
	}

	public static String generateNamesSurname() {
		String nomes = "ANDRE/DIEGO/DALVA/JOSE/MARIA/JOANA/RAFAEL/MILLENA/ALINE/GUILHERME/GUSTAVO/LUCAS/FERNANDA/FERNANDO";
		String sobrenomes = "CARVALHO/CARDOSO/SILVA/LIMA/COSTA/FERREIRA/SANTANA/SANTOS/SOUZA/BATISTA/SOARES";
		return pickRandom(nomes) + " " + pickRandom(sobrenomes);
	}

	// --- MÉTODOS DE CÁLCULO (Matemática pura para CPF/CNPJ) ---

	private static int calculateDigit(int[] digits, int[] weights) {
		int sum = 0;
		for (int i = 0; i < weights.length; i++) {
			sum += digits[i] * weights[i];
		}
		int remainder = sum % 11;
		return (remainder < 2) ? 0 : 11 - remainder;
	}

	private static int[] appendElement(int[] array, int element) {
		int[] newArray = new int[array.length + 1];
		System.arraycopy(array, 0, newArray, 0, array.length);
		newArray[array.length] = element;
		return newArray;
	}

	private static String formatArray(int[] array) {
		return IntStream.of(array).mapToObj(String::valueOf).collect(Collectors.joining(""));
	}

	// Métodos simples mantidos pela utilidade
	public static String generateNota() {
		return String.valueOf(randomInt(1, 9));
	}

	public static String generateNumberInt() {
		return String.valueOf(randomInt(1, 9999));
	}

	public static String generateEmail2() {

		String nomeEmail = "teste/reclameaqui/ra/reclame/robo/automation/regression/chapolin/chaves/magneto/wolverine/ciclops/tamandua_bandeira/churruminos/gui_triloko/fazourro/acaboujessica";
		String dominioEmail = "hotmail.com/yahoo.com/hotmail.com.br/yahoo.com.br/gmail.com/gmail.com.br/adasfa.com/bbbbb.com/kkkk.com.br/jjjjj.com/nuncaserao.com.br/xxx123.com/";
		String emailCompleto;
		int num;

		String[] nomesEmails = nomeEmail.split("/");
		String[] dominiosEmails = dominioEmail.split("/");

		Random random = new Random();

		int intervalo_randomnomeEmail = random.nextInt(nomesEmails.length);
		int intervalo_randomdominioEmail = random.nextInt(dominiosEmails.length);
		int intervaloNumericoEmail = random.nextInt(999999);

		emailCompleto = nomesEmails[intervalo_randomnomeEmail] + intervaloNumericoEmail + "@"
				+ dominiosEmails[intervalo_randomdominioEmail];

		String emailRandom = "mr.robot" + "+" + intervaloNumericoEmail + "@reclameaqui.com.br";

		return emailRandom;

	}

}