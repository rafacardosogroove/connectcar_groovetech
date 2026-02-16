package commons.start;

import com.itextpdf.text.Document;
import com.opencsv.CSVReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.io.File;
import java.net.URL;
import java.util.Properties;

public class StartParameters {

    /* =========================
       Selenium / Web
       ========================= */
    private WebDriver driver;

    /* =========================
       Mobile / Appium
       ========================= */
    private DesiredCapabilities capabilities;
    private URL urlAppiumServer;

    /* =========================
       Configurações
       ========================= */
    private Properties props;

    /* =========================
       Massa de dados (CSV)
       ========================= */
    private CSVReader reader;
    private String[] tableLine;
    private boolean firstLine;

    /* =========================
       Evidências / Arquivos
       ========================= */
    private File savePathEvidence;
    private File dir;
    private File dir2;
    private Document docPDF;

    /* =========================
       Informações de execução
       ========================= */
    private String nameTestCase;
    private String dateExec;
    private String dateNow;
    private String subtitle;
    private boolean condition;

    /* =========================
       Getters & Setters
       ========================= */

    public WebDriver getDriver() {
        return driver;
    }

    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }

    public DesiredCapabilities getCapabilities() {
        return capabilities;
    }

    public void setCapabilities(DesiredCapabilities capabilities) {
        this.capabilities = capabilities;
    }

    public URL getUrlAppiumServer() {
        return urlAppiumServer;
    }

    public void setUrlAppiumServer(URL urlAppiumServer) {
        this.urlAppiumServer = urlAppiumServer;
    }

    public Properties getProps() {
        return props;
    }

    public void setProps(Properties props) {
        this.props = props;
    }

    public CSVReader getReader() {
        return reader;
    }

    public void setReader(CSVReader reader) {
        this.reader = reader;
    }

    public String[] getTableLine() {
        return tableLine;
    }

    public void setTableLine(String[] tableLine) {
        this.tableLine = tableLine;
    }

    public boolean isFirstLine() {
        return firstLine;
    }

    public void setFirstLine(boolean firstLine) {
        this.firstLine = firstLine;
    }

    public File getSavePathEvidence() {
        return savePathEvidence;
    }

    public void setSavePathEvidence(File savePathEvidence) {
        this.savePathEvidence = savePathEvidence;
    }

    public File getDir() {
        return dir;
    }

    public void setDir(File dir) {
        this.dir = dir;
    }

    public File getDir2() {
        return dir2;
    }

    public void setDir2(File dir2) {
        this.dir2 = dir2;
    }

    public Document getDocPDF() {
        return docPDF;
    }

    public void setDocPDF(Document docPDF) {
        this.docPDF = docPDF;
    }

    public String getNameTestCase() {
        return nameTestCase;
    }

    public void setNameTestCase(String nameTestCase) {
        this.nameTestCase = nameTestCase;
    }

    public String getDateExec() {
        return dateExec;
    }

    public void setDateExec(String dateExec) {
        this.dateExec = dateExec;
    }

    public String getDateNow() {
        return dateNow;
    }

    public void setDateNow(String dateNow) {
        this.dateNow = dateNow;
    }

    public String getSubtitle() {
        return subtitle;
    }

    public void setSubtitle(String subtitle) {
        this.subtitle = subtitle;
    }

    public boolean isCondition() {
        return condition;
    }

    public void setCondition(boolean condition) {
        this.condition = condition;
    }
}
