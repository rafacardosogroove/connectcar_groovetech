package commons.actions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import commons.start.LocalVariables;
import commons.start.StartParameters;

public class ValidateElementExistence {

	// ============================
	// NAME
	// ============================
	public static boolean verifyByName(StartParameters stp, LocalVariables lv) throws InterruptedException {
		return verifyWithHover(
				stp,
				By.name(lv.getRobotValueAtributte()),
				60,
				1000
		);
	}

	// ============================
	// PARTIAL LINK TEXT
	// ============================
	public static boolean verifyByPartialLinkText(StartParameters stp, LocalVariables lv) throws Throwable {
		return verifyWithHover(
				stp,
				By.partialLinkText(lv.getValueAttribute()),
				60,
				1000
		);
	}
	
	public static boolean verifyByCss(StartParameters stp, LocalVariables lv) throws Throwable {
		return verifyByCssSelector(stp, lv);
	}

	// ============================
	// LINK TEXT
	// ============================
	public static boolean verifyByLink(StartParameters stp, LocalVariables lv) throws Throwable {
		return verifyWithHover(
				stp,
				By.linkText(lv.getValueAttribute()),
				60,
				1000
		);
	}

	
	// ============================
	public static boolean verifyByClass(StartParameters stp, LocalVariables lv) throws Throwable {

		return verifyWithHover(
				stp,
				By.className(lv.getValueAttribute()),
				60,
				1000
		);
	}
	
	// ============================
	// LINK TEXT (ALIAS)
	// ============================
	public static boolean verifyByLinkText(StartParameters stp, LocalVariables lv) throws Throwable {
		return verifyByLink(stp, lv);
	}
	
	public static boolean verifyByTag(StartParameters stp, LocalVariables lv) throws Throwable {

		return verifyWithHover(
				stp,
				By.tagName(lv.getValueAttribute()),
				60,
				1000
		);
	}
	
	// ============================
	// CSS SELECTOR
	// ============================
	public static boolean verifyByCssSelector(StartParameters stp, LocalVariables lv) throws Throwable {
		return verifyWithHover(
				stp,
				By.cssSelector(lv.getValueAttribute()),
				60,
				500
		);
	}

	// ============================
	// XPATH (SEM HOVER – como no original)
	// ============================
	public static boolean verifyByXpath(StartParameters stp, LocalVariables lv) throws Throwable {
		return verifyWithoutHover(
				stp,
				By.xpath(lv.getRobotValueAtributte()),
				60,
				500
		);
	}

	// ============================
	// ID (MENOS TENTATIVAS – como no original)
	// ============================
	public static boolean verifyById(StartParameters stp, LocalVariables lv) throws Throwable {
		return verifyWithoutHover(
				stp,
				By.id(lv.getRobotValueAtributte()),
				5,
				1000
		);
	}

	// ======================================================
	// MÉTODOS INTERNOS (CORE DO VALIDATE)
	// ======================================================

	private static boolean verifyWithHover(
			StartParameters stp,
			By by,
			int attempts,
			long sleep
	) throws InterruptedException {

		for (int i = 0; i < attempts; i++) {
			try {
				WebElement element = stp.getDriver().findElement(by);
				new Actions(stp.getDriver()).moveToElement(element).perform();
				return true;
			} catch (Throwable e) {
				Thread.sleep(sleep);
			}
		}
		return false;
	}

	private static boolean verifyWithoutHover(
			StartParameters stp,
			By by,
			int attempts,
			long sleep
	) throws InterruptedException {

		for (int i = 0; i < attempts; i++) {
			try {
				stp.getDriver().findElement(by);
				return true;
			} catch (Throwable e) {
				Thread.sleep(sleep);
			}
		}
		return false;
	}
}
