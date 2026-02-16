package commons.start;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import commons.start.StartParameters;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Utils {

	public static void capturaPrintTela(StartParameters sttp, String nomePrint) {

		try {
			File screenShot = ((TakesScreenshot) sttp.getDriver()).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(screenShot, new File("C:\\Treinamento Selenium\\" + nomePrint + ".jpg"));

			System.out.println("Captura de tela realizada com sucesso");

		} catch (Exception e) {
			System.out.println("Ocorreu um erro ao capturar o print de tela");
		}

	}

	public static void generator() {

	}

	public static void capturaDataAtual(StartParameters sttp) {

		DateFormat dataFormatada = new SimpleDateFormat("yyyy_MM_dd_HH_mm");
		Date date = new Date();

		sttp.setDateExec(dataFormatada.format(date));

		System.out.println(sttp.getDateExec());

	}

}
