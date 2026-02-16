package navigation.simulacaofinanciamento;

import org.openqa.selenium.By;

import commons.actions.Evidence;
import commons.actions.SetValues;
import commons.browser.WaitingAction;
import commons.generators.Generators;
import commons.pdf.Pdf;
import commons.start.LocalVariables;
import commons.start.StartParameters;

public class Veiculo {

// ============================
// ELEMENTOS DA TELA
// ============================

	private static final String TXT_PLACA_DO_VEICULO = "placa"; // id
	private static final String CKB_NAO_TENHO_ACESSO_PLACA = "/html/body/div[4]/div/div/div[2]/div[1]/div[1]/div[1]/label/div/div/div/div/label/input"; // id
	private static final String BTN_PROXIMO_PASSO = "//button[contains(text(), 'Próximo passo')]"; // xpath

// ___________________________________

	public static void simulacaoFinanciamento(StartParameters params, LocalVariables lv) throws Throwable {

		Thread.sleep(3000);

		Pdf.insertCurrentUrl(params);

		WaitingAction.waitElementReady(params, By.id(TXT_PLACA_DO_VEICULO));

		lv.setRobotMessage("Tela Meus Dados");
		Evidence.evidenceResult(params, lv);

		// Lógica baseada na sua regra: S = Preenche Placa / N = Marca Checkbox
		if ("S".equalsIgnoreCase(params.getTableLine()[11])) {

		    // 1. Decisão do tipo de placa (Coluna 12)
		    if ("S".equalsIgnoreCase(params.getTableLine()[12])) {
		        lv.setRobotValueFild(Generators.generateMercosulPlate());
		    } 
		    else if ("N".equalsIgnoreCase(params.getTableLine()[12])) {
		        lv.setRobotValueFild(Generators.generateOldPlate());
		    } 
		    else {
		        lv.setRobotValueFild(params.getTableLine()[12]); // Valor customizado da massa
		    }

		    // 2. Preenchimento do campo de texto
		    SetValues.setValores(params, lv, "Placa do Veiculo", 
		            "id", 
		            TXT_PLACA_DO_VEICULO, 
		            lv.getRobotValueFild(), 
		            "sendKeys", 
		            "Falha ao localizar o elemento");

		} else {
		    // Se a Coluna 11 for "N", ele ignora a placa e marca o Checkbox
		    SetValues.setValores(params, lv, "CheckBox não tenho acesso...", 
		            "xpath", 
		            CKB_NAO_TENHO_ACESSO_PLACA, 
		            "Clique efetuado com sucesso", 
		            "click", 
		            "Falha ao localizar o elemento");
		}

		// Mensagem informando que o login foi executado com sucesso
		lv.setRobotMessage("Tela Veiculo preenchida");

		// Captura evidência após a tentativa de login
		Evidence.evidenceResult(params, lv);

		// Marca o checkbox não tenho acesso a placa do veiculo
		SetValues.setValores(params, lv, "Próximo Passo", // Descrição funcional do campo
				"xpath", // Tipo de identificador
				BTN_PROXIMO_PASSO, // Identificador do elemento
				"Clique efetuado com sucesso", // Valor a ser digitado
				"click", // Ação executada
				"Falha ao localizar o elemento");

		// Seta valor legenda imagem tela Endereço
		lv.setRobotMessage("Tela Endereço");

		// Captura evidência após a tentativa de login
		Evidence.evidenceResult(params, lv);

	}
}