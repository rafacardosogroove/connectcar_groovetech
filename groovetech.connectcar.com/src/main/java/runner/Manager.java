package runner;

import commons.browser.Browser;
import commons.pdf.Pdf;
import commons.properties.CsvReader;
import commons.start.LocalVariables;
import commons.start.StartParameters;
import commons.utils.CapturaData;
import commons.utils.Folders;
import navigation.simulacaofinanciamento.Endereco;
import navigation.simulacaofinanciamento.Financeiro;
import navigation.simulacaofinanciamento.Login;
import navigation.simulacaofinanciamento.MeusDados;
import navigation.simulacaofinanciamento.Veiculo;

import java.io.IOException;

import com.itextpdf.text.DocumentException;

public class Manager {

	public static void managerExecution(StartParameters params, LocalVariables lv) throws Throwable {

		initializeExecution(params);
		processCsvData(params, lv);

		params.getDocPDF().close();

		finalizeExecution(params);
	}

	/*
	 * ========================= Inicialização =========================
	 */
	private static void initializeExecution(StartParameters params) throws IOException {
		CsvReader.readFileCsv(params);
		CapturaData.captureExecutionDate(params);

		Browser.startChromedriver();
		Browser.setupAutomationChrome(params);

		params.setFirstLine(true);
	}

	/*
	 * ========================= Processamento da massa =========================
	 */
	private static void processCsvData(StartParameters params, LocalVariables lv) throws Throwable {

		String[] line;

		while ((line = params.getReader().readNext()) != null) {
			params.setTableLine(line);

			if (params.isFirstLine()) {
				Folders.createExecutionFolder(params);
				params.setFirstLine(false);
				continue;
			}

			executeTestCase(params, lv);
		}
	}

	/*
	 * ========================= Execução do cenário =========================
	 */
	private static void executeTestCase(StartParameters params, LocalVariables lv) throws Throwable {

		Folders.createTestCaseFolder(params);

		/*
		 * ========================= Orquestrador =========================
		 */		
		orquestrador(params, lv);
		
		//_________________________


		
			//Classes de Navegação SolAgora
		
		Browser.openUrl(params);
		Login.preencheLogin(params, lv);
		MeusDados.preencheFormMeusDados(params, lv);
		Veiculo.preencheFormVeiculo(params, lv);
		Endereco.preencherEndereco(params, lv);
		Financeiro.simulacaoFinanceiro(params, lv);
		
	
	}

	/*
	 * ========================= Finalização =========================
	 */
	private static void finalizeExecution(StartParameters params) {
        // params.getDriver().quit();
    }

	public static void orquestrador(StartParameters params, LocalVariables lv) throws DocumentException
    {
        Folders.createTestCaseFolder(params);

        Pdf.generatePDF(params);
        Pdf.addHeaderReport(params);
        Pdf.insertSummary(params);
        Pdf.insertDescriptionExecution(params);
        Pdf.insertDateMobileDescription(params);
    	
    	
    	
    }
}
