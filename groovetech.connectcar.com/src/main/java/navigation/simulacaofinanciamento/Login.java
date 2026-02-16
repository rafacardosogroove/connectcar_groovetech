package navigation.simulacaofinanciamento;

import org.openqa.selenium.By;

import commons.actions.Evidence;
import commons.actions.SelectAction;
import commons.actions.SetValues;
import commons.browser.WaitingAction;
import commons.browser.playTransformationSound;
import commons.pdf.Pdf;
import commons.start.LocalVariables;
import commons.start.StartParameters;

public class Login {

	// ============================
	// ELEMENTOS DA TELA
	// ============================

	private static final String TXT_USERNAME = "firstname";
	private static final String TXT_EMAIL = "email";
	private static final String BTN_AVANCAR = "//*[@id=\"hsForm_651ebbdc-ab26-4064-940a-c7e33e24d7d0_form\"]/div[4]/div[2]/input";
	
	

	// ___________________________________

	public static void preencheLogin(StartParameters params, LocalVariables lv) throws Throwable {

		
		WaitingAction.acceptAllCookies(params);
//
//		WaitingAction.waitElementReady(params, By.name(TXT_USERNAME));
//		
		Pdf.insertCurrentUrl(params);
		
		

		
		// Opcional: Aguardar um elemento chave aparecer (ex: o campo Username)

		lv.setRobotMessage("Pagina carregada com sucesso");
		Evidence.evidenceResult(params, lv);

		// Preenche o campo de usuário
		SetValues.setValores(
				params,
				lv,
				"Nome", // Descrição funcional do campo
				"name",                 // Tipo de identificador
				TXT_USERNAME,         // Identificador do elemento
				params.getTableLine()[4],        // Valor a ser digitado
				"sendKeys",           // Ação executada
				"Falha ao localizar o elemento"
		);

		
		
		
		// Preenche o campo de EMAIL
		SetValues.setValores(
				params,
				lv,
				"Email", // Descrição funcional do campo
				"name",                 // Tipo de identificador
				TXT_EMAIL,         // Identificador do elemento
				params.getTableLine()[5],        // Valor a ser digitado
				"sendKeys",           // Ação executada
				"Falha ao localizar o elemento"
		);
		
		
		// Preenche o campo de usuário
		SetValues.setValores(
				params,
				lv,
				"Avançar", // Descrição funcional do campo
				"xpath",                 // Tipo de identificador
				BTN_AVANCAR,         // Identificador do elemento
				params.getTableLine()[4],        // Valor a ser digitado
				"click",           // Ação executada
				"Falha ao localizar o elemento"
		);

		
		
		
		
		
		
				// Mensagem informando que o login foi executado com sucesso
				lv.setRobotMessage("Login realizado com sucesso");

				// Captura evidência após a tentativa de login
				Evidence.evidenceResult(params, lv);
			}
		}
