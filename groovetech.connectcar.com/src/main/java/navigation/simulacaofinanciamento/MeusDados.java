package navigation.simulacaofinanciamento;

import org.openqa.selenium.By;

import commons.actions.Evidence;
import commons.actions.SelectAction;
import commons.actions.SetValues;
import commons.browser.WaitingAction;
import commons.pdf.Pdf;
import commons.start.LocalVariables;
import commons.start.StartParameters;
import commons.generators.Generators;

public class MeusDados {

	// ============================
	// ELEMENTOS DA TELA
	// ============================

	private static final String TXT_CPF_CNPJ = "documento"; // id
	private static final String TXT_DATA_DE_NASCIMENTO = "dataNascimento"; // name
	private static final String TXT_NUMERO_CELULAR = "celular"; // id
	private static final String TXT_NOME_COMPLETO_MAE = "nomeMae"; // name
	private static final String BTN_PROXIMO_PASSO = "//button[contains(text(), 'Próximo passo')]"; // XPATH

	// ___________________________________

	public static void preencheFormMeusDados(StartParameters params, LocalVariables lv) throws Throwable {

		
		Thread.sleep(3000);



		
		Pdf.insertCurrentUrl(params);
		
		WaitingAction.waitElementReady(params, By.id(TXT_CPF_CNPJ));

		

		lv.setRobotMessage("Tela Meus Dados");
		Evidence.evidenceResult(params, lv);

		// System.out.println(params.getDriver().findElement(By.xpath("//*[@id=\"root\"]/div[2]/div[2]/h1")).getText());

		WaitingAction.acceptAllCookies(params);

		
		
		// Preenche oCPF
		SetValues.setValores(params, lv, "CPF", // Descrição funcional do campo
				"id", // Tipo de identificador
				TXT_CPF_CNPJ, // Identificador do elemento
				Generators.geradorCPF(), // Valor a ser digitado
				"sendKeys", // Ação executada
				"Falha ao localizar o elemento");

		// Clique Data de Nascimento
		SetValues.setValores(params, lv, "CPF", // Descrição funcional do campo
				"name", // Tipo de identificador
				TXT_DATA_DE_NASCIMENTO, // Identificador do elemento
				"19", // Valor a ser digitado
				"click", // Ação executada
				"Falha ao localizar o elemento");

		// Preenche Data de Nascimento
		SetValues.setValores(params, lv, "Data de Nascimento", // Descrição funcional do campo
				"name", // Tipo de identificador
				TXT_DATA_DE_NASCIMENTO, // Identificador do elemento
				Generators.generateBirthDate(), // Valor a ser digitado
				"sendKeys", // Ação executada
				"Falha ao localizar o elemento");

		// PreencheNumero Celular
		SetValues.setValores(params, lv, "Celular", // Descrição funcional do campo
				"id", // Tipo de identificador
				TXT_NUMERO_CELULAR, // Identificador do elemento
				Generators.generateTel(), // Valor a ser digitado
				"sendKeys", // Ação executada
				"Falha ao localizar o elemento");

		// Preenche Nome da Mae
		SetValues.setValores(params, lv, "Nome completo da mãe", // Descrição funcional do campo
				"name", // Tipo de identificador
				TXT_NOME_COMPLETO_MAE, // Identificador do elemento
				Generators.generateMotherName(), // Valor a ser digitado
				"sendKeys", // Ação executada
				"Falha ao localizar o elemento");

		// Mensagem informando que o login foi executado com sucesso
		lv.setRobotMessage("Formulário Meus dados preenchido com sucesso");

		// Captura evidência após a tentativa de login
		Evidence.evidenceResult(params, lv);

		
		
		
		
		
		
		
		
		
		// CliquePróximo Passo
		SetValues.setValores(params, lv, "Próximo Passo", // Descrição funcional do campo
				"xpath", // Tipo de identificador
				BTN_PROXIMO_PASSO, // Identificador do elemento
				Generators.generateMotherName(), // Valor a ser digitado
				"click", // Ação executada
				"Falha ao localizar o elemento");

		// Mensagem informando que o login foi executado com sucesso
		lv.setRobotMessage("Tela Veiculo");

		// Captura evidência após a tentativa de login
		Evidence.evidenceResult(params, lv);

	}
}
