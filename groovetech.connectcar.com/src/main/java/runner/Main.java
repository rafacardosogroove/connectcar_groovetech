package runner;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import commons.browser.playTransformationSound;
import commons.generators.Generators;
import commons.properties.SetupProperties;
import commons.start.LocalVariables;
import commons.start.StartParameters;
//import commons.utils.Generators;

public class Main {
	
	
	// Subir aulas ao GIT - Termino 

	public static void main(String[] args) throws Throwable {

		
	//	playTransformationSound.playTransformationSound();

		
		String teste = Generators.generateBirthDate();
		teste = Generators.generateEmail2();
		
		System.out.println(teste);
		
		StartParameters sttp = new StartParameters();
		LocalVariables lv = new LocalVariables();

		SetupProperties.setConfig(sttp);

		Manager.managerExecution(sttp,lv);

		
		
	}

}
