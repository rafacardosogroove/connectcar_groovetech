package navigation.simulacaofinanciamento;

import org.openqa.selenium.By;
import commons.actions.Evidence;
import commons.actions.SetValues;
import commons.browser.WaitingAction;
import commons.generators.Generators;
import commons.pdf.Pdf;
import commons.start.LocalVariables;
import commons.start.StartParameters;

public class Endereco {

    // ELEMENTOS DA TELA
    private static final String TXT_CEP = "//input[@type='tel' and @maxlength='9']"; // id
    private static final String TOGGLE_NAO_SEI_CEP = "//label[contains(., 'Não sei o meu CEP')]"; // xpath
    private static final String TXT_RUA = "logradouro"; // id (ajustar conforme inspecionar)
    private static final String TXT_BAIRRO = "bairro"; // id
    private static final String TXT_CIDADE = "cidade"; // id
    private static final String TXT_ESTADO = "uf"; // id
    private static final String TXT_NUMERO = "//input[@placeholder='Digite seu número']"; // id
    private static final String TXT_COMPLEMENTO = "//input[@placeholder='Ex: Casa 2']"; // id
    private static final String BTN_PROXIMO_PASSO = "//button[contains(text(), 'Próximo passo')]"; // xpath

    public static void preencherEndereco(StartParameters params, LocalVariables lv) throws Throwable {

        Thread.sleep(3000);
        Pdf.insertCurrentUrl(params);
       // WaitingAction.waitElementReady(params, By.xpath(TXT_CEP));

        lv.setRobotMessage("Tela Endereço");
        Evidence.evidenceResult(params, lv);

        // COLUNA 13: S = Clicar em "Não sei o meu CEP" / N = Usar CEP normal
        if ("S".equalsIgnoreCase(params.getTableLine()[12])) {

            // Ativa o modo manual via SetValues (Ação de clique)
            SetValues.setValores(params, lv, "Toggle Não sei meu CEP", "xpath", TOGGLE_NAO_SEI_CEP, 
                    "Clique efetuado", "click", "Falha ao clicar no toggle");

            Thread.sleep(2000); // Aguarda a transição da tela

            // Preenchimento manual dos campos que apareceram
            SetValues.setValores(params, lv, "Rua/Avenida", "id", TXT_RUA, "Rua Teste de Automação", "sendKeys", "Erro Rua");
            SetValues.setValores(params, lv, "Bairro", "id", TXT_BAIRRO, "Bairro Teste", "sendKeys", "Erro Bairro");
            SetValues.setValores(params, lv, "Cidade", "id", TXT_CIDADE, "São Paulo", "sendKeys", "Erro Cidade");
            SetValues.setValores(params, lv, "Estado", "id", TXT_ESTADO, "SP", "sendKeys", "Erro Estado");

        } else {
            // Fluxo Normal: CEP
            // Se a coluna 14 for 'S' gera aleatório, se não usa o valor da massa
            if ("S".equalsIgnoreCase(params.getTableLine()[13])) {
                lv.setRobotValueFild(Generators.generateCEP());
            } else {
                lv.setRobotValueFild(params.getTableLine()[13]);
            }

            SetValues.setValores(params, lv, "Campo CEP", "xpath", TXT_CEP, "Clique efetuado", "click", "Erro CEP");

            System.out.println(lv.getRobotValueFild());
            SetValues.setValores(params, lv, "Campo CEP", "xpath", TXT_CEP, "11740508", "sendKeys", "Erro CEP");
            
            // Pausa para o carregamento automático do endereço (ViaCEP/API interna)
            Thread.sleep(3000);
        }

        // --- CAMPOS COMUNS (Sempre preenchidos) ---

        // Número (Coluna 15)
        if ("S".equalsIgnoreCase(params.getTableLine()[15])) {
            lv.setRobotValueFild(String.valueOf(Generators.randomInt(1, 9999)));
        } else {
            lv.setRobotValueFild(params.getTableLine()[15]);
        }
        SetValues.setValores(params, lv, "Número", "xpath", TXT_NUMERO, lv.getRobotValueFild(), "sendKeys", "Erro Número");

        // Complemento (Coluna 16)
        SetValues.setValores(params, lv, "Complemento", "xpath", TXT_COMPLEMENTO, params.getTableLine()[16], "sendKeys", "Erro Complemento");

        lv.setRobotMessage("Endereço preenchido com sucesso");
        Evidence.evidenceResult(params, lv);

//        // Botão Próximo Passo
//        SetValues.setValores(params, lv, "Próximo Passo", "xpath", BTN_PROXIMO_PASSO, "Clique efetuado", "click", "Erro ao avançar");
//        
        
        
    	// Marca o checkbox não tenho acesso a placa do veiculo
		SetValues.setValores(params, lv, "Próximo Passo", // Descrição funcional do campo
				"xpath", // Tipo de identificador
				BTN_PROXIMO_PASSO, // Identificador do elemento
				"Clique efetuado com sucesso", // Valor a ser digitado
				"click", // Ação executada
				"Falha ao localizar o elemento");

		// Seta valor legenda imagem tela Endereço
		lv.setRobotMessage("Tela Financeiro");

		// Captura evidência após a tentativa de login
		Evidence.evidenceResult(params, lv);

        
        
        
        
        
    }
}