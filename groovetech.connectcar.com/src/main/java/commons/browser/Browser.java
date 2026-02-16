package commons.browser;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import commons.start.StartParameters;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Browser {

	public static void startChromedriver() {
	    // Isso substitui o System.setProperty e baixa o driver correto automaticamente
		WebDriverManager.chromedriver().browserVersion("stable").setup();	    // Agora você já pode instanciar o driver
	    // driver = new ChromeDriver();
	}
	public static void setupAutomationChrome(StartParameters sttp) {

		
		
		// Inicializa o chromedriver
		sttp.setDriver(new ChromeDriver());
		
		

	}
	
public static void setupAutomationFireFox(StartParameters sttp) {

		
		
		// Inicializa o chromedriver
		sttp.setDriver(new FirefoxDriver());
		
		

	}

	public static void openUrl(StartParameters sttp) {

		// Abre a url da aplicação de acordo com a url que está no arquivo
		// automation.properties
	
		
		System.out.println(sttp.getProps().getProperty("url"));
		sttp.getDriver().get(sttp.getProps().getProperty("url"));

		// Maximiza a janela do navegador
		sttp.getDriver().manage().window().maximize();

	}
}
