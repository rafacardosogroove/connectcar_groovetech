package commons.browser;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import commons.start.StartParameters;
import java.time.Duration;
import java.util.List;

public class WaitingAction {

    /**
     * Aguarda até que o elemento esteja presente no DOM e visível na tela.
     * É o método mais seguro para páginas lentas.
     */
    public static void waitElementReady(StartParameters params, By locator) {
        // Aumentamos para 40 segundos por garantia
        WebDriverWait wait = new WebDriverWait(params.getDriver(), Duration.ofSeconds(40));
        
        // 1. Aguarda existir no HTML
        wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        
        // 2. Aguarda ser visível e clicável
        wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
    
    
    public static void acceptAllCookies(StartParameters params) {
        String[] cookieButtons = {
            "//button[contains(text(), 'Aceitar')]",
            "//button[contains(text(), 'Concordo')]",
            "//button[contains(text(), 'Accept all')]",
            "//button[@id='onetrust-accept-btn-handler']"
        };

        // Reduzimos o timeout drasticamente para a busca inicial
        params.getDriver().manage().timeouts().implicitlyWait(Duration.ofMillis(500));

        for (String xpath : cookieButtons) {
            List<WebElement> elements = params.getDriver().findElements(By.xpath(xpath));
            
            if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
                try {
                    elements.get(0).click();
                    System.out.println("Cookies aceitos via: " + xpath);
                    break; 
                } catch (Exception e) {
                    // Caso o elemento exista mas não seja clicável no momento
                }
            }
        }

        // IMPORTANTE: Volte o timeout padrão do seu robô após o loop
        params.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
    
    
}