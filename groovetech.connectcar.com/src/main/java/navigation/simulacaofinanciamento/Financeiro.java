//package navigation.simulacaofinanciamento;
//
//import org.openqa.selenium.By;
//import commons.actions.Evidence;
//import commons.actions.SetValues;
//import commons.browser.WaitingAction;
//import commons.generators.Generators;
//import commons.pdf.Pdf;
//import commons.start.LocalVariables;
//import commons.start.StartParameters;
//
//public class Financeiro {
//
//    // Seletores das Opções de Pagamento (Exemplos de XPath)
//    private static final String OPT_CARTAO = "//input[@value='credit_card']"; 
//    private static final String OPT_PIX    = "//input[@value='pix']";
//    private static final String OPT_BOLETO = "//input[@value='boleto']";
//
//    // IDs dos campos de Cartão
//    private static final String TXT_NUMERO_CARTAO = "card_number";
//    private static final String TXT_NOME_TITULAR  = "card_holder";
//    private static final String TXT_VALIDADE      = "expiration_date";
//    private static final String TXT_CVV           = "security_code";
//
//    private static final String BTN_FINALIZAR = "//button[contains(text(), 'Finalizar')]";
//
//    public static void simulacaoFinanceiro(StartParameters params, LocalVariables lv) throws Throwable {
//
//        Thread.sleep(3000);
//        Pdf.insertCurrentUrl(params);
//        
//        // Aguarda a tela carregar (pode ser por qualquer um dos botões de opção)
//        WaitingAction.waitElementReady(params, By.xpath(OPT_CARTAO));
//
//        lv.setRobotMessage("Tela Financeiro");
//        Evidence.evidenceResult(params, lv);
//
//        // COLUNA 17: Indica a forma de pagamento (CARTAO, PIX ou BOLETO)
//        String formaPagamento = params.getTableLine()[17].toUpperCase();
//
//        if (formaPagamento.equals("CARTAO")) {
//            executarFluxoCartao(params, lv);
//        } 
//        else if (formaPagamento.equals("PIX")) {
//            executarFluxoPix(params, lv);
//        } 
//        else if (formaPagamento.equals("BOLETO")) {
//            executarFluxoBoleto(params, lv);
//        }
//
//        // Finalização Comum
//        SetValues.setValores(params, lv, "Botão Finalizar", "xpath", BTN_FINALIZAR, 
//                "Clique efetuado", "click", "Erro ao finalizar pedido");
//        
//        lv.setRobotMessage("Pedido Finalizado - Forma: " + formaPagamento);
//        Evidence.evidenceResult(params, lv);
//    }
//
//    // --- MÉTODOS AUXILIARES PARA CADA TELA ---
//
//    private static void executarFluxoCartao(StartParameters params, LocalVariables lv) throws Throwable {
//        // Seleciona a opção Cartão
//        SetValues.setValores(params, lv, "Selecionar Cartão", "xpath", OPT_CARTAO, "Selecionado", "click", "Erro Opção");
//
//        // Preenche os campos usando os geradores (que faremos a seguir)
//        SetValues.setValores(params, lv, "Número do Cartão", "id", TXT_NUMERO_CARTAO, Generators.generateDynamicCard("VISA"), "sendKeys", "Erro Número");
//        SetValues.setValores(params, lv, "Nome Titular", "id", TXT_NOME_TITULAR, "NOME DO TESTE ROBOT", "sendKeys", "Erro Nome");
//        SetValues.setValores(params, lv, "Validade", "id", TXT_VALIDADE, Generators.generateCardExpiration(), "sendKeys", "Erro Validade");
//        SetValues.setValores(params, lv, "CVV", "id", TXT_CVV, Generators.generateCVV(), "sendKeys", "Erro CVV");
//    }
//
//    private static void executarFluxoPix(StartParameters params, LocalVariables lv) throws Throwable {
//        SetValues.setValores(params, lv, "Selecionar Pix", "xpath", OPT_PIX, "Selecionado", "click", "Erro Opção");
//        // Normalmente não há campos adicionais para Pix nesta tela
//    }
//
//    private static void executarFluxoBoleto(StartParameters params, LocalVariables lv) throws Throwable {
//        SetValues.setValores(params, lv, "Selecionar Boleto", "xpath", OPT_BOLETO, "Selecionado", "click", "Erro Opção");
//        // Se pedir CPF, você já tem o Generators.geradorCPF() pronto
//    }
//}