package commons.actions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import commons.pdf.Pdf;
import commons.start.LocalVariables;
import commons.start.StartParameters;

public class ExecutionAction {

	public static boolean executionAction(StartParameters sttp, LocalVariables lv) throws Throwable {

		By by = resolveBy(lv);
		boolean elementExists = validateElement(sttp, lv);

		if (!elementExists) {
			lv.setStatus("erro");
			Pdf.createParagraphEntry(sttp, lv);
			Evidence.evidenceResult(sttp, lv);
			return false;
		}

		Thread.sleep(200);
		executeAction(sttp, lv, by);

		lv.setStatus("pass");
		Pdf.createParagraphEntry(sttp, lv);
		return true;
	}

	// ============================
	// IDENTIFICADORES (TODOS)
	// ============================
	private static By resolveBy(LocalVariables lv) {

		switch (lv.getTypeIndetifier()) {
			case "id":
				return By.id(lv.getRobotValueAtributte());
			case "name":
				return By.name(lv.getRobotValueAtributte());
			case "xpath":
				return By.xpath(lv.getRobotValueAtributte());
			case "css":
				return By.cssSelector(lv.getRobotValueAtributte());
			case "class":
				return By.className(lv.getRobotValueAtributte());
			case "tag":
				return By.tagName(lv.getRobotValueAtributte());
			case "linkText":
				return By.linkText(lv.getRobotValueAtributte());
			case "partialLinkText":
				return By.partialLinkText(lv.getRobotValueAtributte());
			default:
				throw new IllegalArgumentException(
					"Identificador não suportado: " + lv.getTypeIndetifier());
		}
	}

	// ============================
	// VALIDAÇÃO DE EXISTÊNCIA
	// ============================
	private static boolean validateElement(StartParameters sttp, LocalVariables lv) throws Throwable {

		switch (lv.getTypeIndetifier()) {
			case "id":
				return ValidateElementExistence.verifyById(sttp, lv);
			case "name":
				return ValidateElementExistence.verifyByName(sttp, lv);
			case "xpath":
				return ValidateElementExistence.verifyByXpath(sttp, lv);
			case "css":
				return ValidateElementExistence.verifyByCss(sttp, lv);
			case "class":
				return ValidateElementExistence.verifyByClass(sttp, lv);
			case "tag":
				return ValidateElementExistence.verifyByTag(sttp, lv);
			case "linkText":
				return ValidateElementExistence.verifyByLinkText(sttp, lv);
			case "partialLinkText":
				return ValidateElementExistence.verifyByPartialLinkText(sttp, lv);
			default:
				return false;
		}
	}

	// ============================
	// EXECUÇÃO DAS AÇÕES
	// ============================
	private static void executeAction(StartParameters sttp, LocalVariables lv, By by) {

		WebElement element;

		switch (lv.getTypeAction()) {

			// -------- BÁSICOS --------
			case "sendKeys":
				sttp.getDriver()
					.findElement(by)
					.sendKeys(Keys.chord(lv.getRobotValueFild()));
				break;

			case "click":
				sttp.getDriver().findElement(by).click();
				break;

			case "clear":
				sttp.getDriver().findElement(by).clear();
				break;

			case "submit":
				sttp.getDriver().findElement(by).submit();
				break;

			case "getText":
				String text = sttp.getDriver().findElement(by).getText();
				lv.setCaptureText(text);
				lv.setRobotValueFild(text);
				break;

			// -------- SELECT --------
			case "selectByValue":
				element = sttp.getDriver().findElement(by);
				new Select(element)
					.selectByValue(lv.getRobotValueFild());
				break;

			case "selectByIndex":
				element = sttp.getDriver().findElement(by);
				new Select(element)
					.selectByIndex(Integer.parseInt(lv.getRobotValueFild()));
				break;

			case "selectByVisibleText":
				element = sttp.getDriver().findElement(by);
				new Select(element)
					.selectByVisibleText(lv.getRobotValueFild());
				break;

			case "deselectAll":
				element = sttp.getDriver().findElement(by);
				new Select(element).deselectAll();
				break;

			case "deselectByValue":
				element = sttp.getDriver().findElement(by);
				new Select(element)
					.deselectByValue(lv.getRobotValueFild());
				break;

			case "deselectByIndex":
				element = sttp.getDriver().findElement(by);
				new Select(element)
					.deselectByIndex(Integer.parseInt(lv.getRobotValueFild()));
				break;

			case "deselectByVisibleText":
				element = sttp.getDriver().findElement(by);
				new Select(element)
					.deselectByVisibleText(lv.getRobotValueFild());
				break;

			// -------- FUTURO --------
			case "validation":
				// Mantido propositalmente vazio
				break;

			default:
				throw new IllegalArgumentException(
					"Ação não suportada: " + lv.getTypeAction());
		}
	}
}
