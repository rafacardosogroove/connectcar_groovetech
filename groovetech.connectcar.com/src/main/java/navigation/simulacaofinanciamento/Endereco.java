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
    private static final String TXT_CEP = "cep"; // id
    private static final String TOGGLE_NAO_SEI_CEP = "//label[contains(., 'Não sei o meu CEP')]"; // xpath
    private static final String TXT_RUA = "logradouro"; // id (ajustar conforme inspecionar)
    private static final String TXT_BAIRRO = "bairro"; // id
    private static final String TXT_CIDADE = "cidade"; // id
    private static final String TXT_ESTADO = "uf"; // id
    private static final String TXT_NUMERO = "numero"; // id
    private static final String TXT_COMPLEMENTO = "complemento"; // id
    private static final String BTN_PROXIMO_PASSO = "//button[contains(text(), 'Próximo passo')]"; // xpath

    public static void preencherEndereco(StartParameters params, LocalVariables lv) throws Throwable {

        Thread.sleep(3000);
        Pdf.insertCurrentUrl(params);
        WaitingAction.waitElementReady(params, By.id(TXT_CEP));

        lv.setRobotMessage("Tela Endereço");
        Evidence.evidenceResult(params, lv);

        // COLUNA 13: S = Clicar em "Não sei o meu CEP" / N = Usar CEP normal
        if ("S".equalsIgnoreCase(params.getTableLine()[13])) {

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
            if ("S".equalsIgnoreCase(params.getTableLine()[14])) {
                lv.setRobotValueFild(Generators.generateCEP());
            } else {
                lv.setRobotValueFild(params.getTableLine()[14]);
            }

            SetValues.setValores(params, lv, "Campo CEP", "id", TXT_CEP, lv.getRobotValueFild(), "sendKeys", "Erro CEP");
            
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
        SetValues.setValores(params, lv, "Número", "id", TXT_NUMERO, lv.getRobotValueFild(), "sendKeys", "Erro Número");

        // Complemento (Coluna 16)
        SetValues.setValores(params, lv, "Complemento", "id", TXT_COMPLEMENTO, params.getTableLine()[16], "sendKeys", "Erro Complemento");

        lv.setRobotMessage("Endereço preenchido com sucesso");
        Evidence.evidenceResult(params, lv);

        // Botão Próximo Passo
        SetValues.setValores(params, lv, "Próximo Passo", "xpath", BTN_PROXIMO_PASSO, "Clique efetuado", "click", "Erro ao avançar");
    }
}