package commons.pdf;

import java.io.FileOutputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import com.itextpdf.text.pdf.draw.LineSeparator;

import commons.start.LocalVariables;
import commons.start.StartParameters;

/**
 * Classe Pdf modernizada para relatórios de automação sofisticados.
 * Mantém compatibilidade total com as assinaturas de métodos originais.
 */
public class Pdf {

    /* =========================
       PALETA DE CORES PREMIUM
       ========================= */
    private static final BaseColor PRIMARY_COLOR = new BaseColor(28, 35, 43);     // Azul petróleo escuro
    private static final BaseColor ACCENT_COLOR = new BaseColor(66, 133, 244);    // Azul Google
    private static final BaseColor BACKGROUND_LIGHT = new BaseColor(245, 247, 250);
    private static final BaseColor BORDER_COLOR = new BaseColor(220, 225, 230);
    private static final BaseColor TEXT_COLOR = new BaseColor(55, 65, 81);

    private static final BaseColor SUCCESS_COLOR = new BaseColor(34, 197, 94);
    private static final BaseColor ERROR_COLOR = new BaseColor(239, 68, 68);
    private static final BaseColor WARNING_COLOR = new BaseColor(245, 158, 11);

    private static boolean LOG_HEADER_PRINTED = false;

    /* =========================
       FONTES MODERNAS
       ========================= */
    private static final Font FONT_TITLE =
            new Font(Font.FontFamily.HELVETICA, 26, Font.BOLD, PRIMARY_COLOR);

    private static final Font FONT_SUBTITLE =
            new Font(Font.FontFamily.HELVETICA, 14, Font.NORMAL, TEXT_COLOR);

    private static final Font FONT_SECTION =
            new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD, ACCENT_COLOR);

    private static final Font FONT_LABEL =
            new Font(Font.FontFamily.HELVETICA, 10, Font.BOLD, PRIMARY_COLOR);

    private static final Font FONT_VALUE =
            new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL, TEXT_COLOR);

    private static final Font FONT_FOOTER =
            new Font(Font.FontFamily.HELVETICA, 8, Font.NORMAL, BaseColor.GRAY);

    private static final String PDF_NAME = "Relatorio_Execucao_Premium.pdf";

    /* =========================
       INICIALIZAÇÃO DO PDF
       ========================= */
    public static void generatePDF(StartParameters sttp) {
        try {
            Document doc = new Document(PageSize.A4, 40, 40, 60, 60);
            String path = sttp.getDir2() + "/" + PDF_NAME;

            OutputStream os = new FileOutputStream(path);
            PdfWriter writer = PdfWriter.getInstance(doc, os);

            writer.setPageEvent(new PdfPageEventHelper() {
                @Override
                public void onEndPage(PdfWriter writer, Document document) {
                    PdfContentByte cb = writer.getDirectContent();
                    Phrase footer = new Phrase(
                            "Relatório de Automação | Página " + writer.getPageNumber(),
                            FONT_FOOTER
                    );

                    ColumnText.showTextAligned(
                            cb,
                            Element.ALIGN_RIGHT,
                            footer,
                            document.right(),
                            document.bottom() - 20,
                            0
                    );
                }
            });

            doc.open();
            sttp.setDocPDF(doc);
            LOG_HEADER_PRINTED = false;

        } catch (Exception e) {
            throw new RuntimeException("Erro ao inicializar o PDF Premium", e);
        }
    }

    /* =========================
       CAPA MODERNA
       ========================= */
    public static void addTitlePage(StartParameters sttp) throws DocumentException {
        Document doc = sttp.getDocPDF();

        String nomeProjeto = sttp.getProps().getProperty("nomeProjeto", "Projeto de Automação");

        doc.add(new Paragraph(" "));

        Paragraph title = new Paragraph(nomeProjeto.toUpperCase(), FONT_TITLE);
        title.setAlignment(Element.ALIGN_CENTER);
        title.setSpacingBefore(180);
        doc.add(title);

        LineSeparator ls = new LineSeparator(1.5f, 40, ACCENT_COLOR, Element.ALIGN_CENTER, -5);
        doc.add(new Chunk(ls));

        Paragraph subtitle = new Paragraph("RELATÓRIO DE EXECUÇÃO TÉCNICA", FONT_SUBTITLE);
        subtitle.setAlignment(Element.ALIGN_CENTER);
        subtitle.setSpacingBefore(25);
        doc.add(subtitle);

        Paragraph date = new Paragraph(
                "Gerado em: " + new SimpleDateFormat("dd/MM/yyyy 'às' HH:mm").format(new Date()),
                FONT_FOOTER
        );
        date.setAlignment(Element.ALIGN_CENTER);
        date.setSpacingBefore(60);
        doc.add(date);

        doc.newPage();
    }

    /* =========================
       HEADER PROFISSIONAL
       ========================= */
    public static void addHeaderReport(StartParameters sttp) throws DocumentException {
        Document doc = sttp.getDocPDF();

        PdfPTable header = new PdfPTable(3);
        header.setWidthPercentage(100);
        header.setWidths(new float[]{2, 6, 2});
        header.setSpacingAfter(20);

        header.addCell(createLogoCell(sttp.getProps().getProperty("capaProjetoLogo"), "PROJETO"));

        PdfPCell titleCell = new PdfPCell(new Phrase(
                sttp.getProps().getProperty("nomeProjeto", "AUTOMAÇÃO"),
                FONT_SECTION
        ));
        titleCell.setBorder(Rectangle.NO_BORDER);
        titleCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        titleCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
        header.addCell(titleCell);

        header.addCell(createLogoCell(sttp.getProps().getProperty("capaConsultoriaLogo"), "CONSULTORIA"));

        doc.add(header);
    }

    private static PdfPCell createLogoCell(String path, String fallback) {
        try {
            Image img = Image.getInstance(path);
            img.scaleToFit(100, 40);
            PdfPCell cell = new PdfPCell(img);
            cell.setBorder(Rectangle.NO_BORDER);
            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
            return cell;
        } catch (Exception e) {
            PdfPCell cell = new PdfPCell(new Phrase(fallback, FONT_LABEL));
            cell.setBorder(Rectangle.NO_BORDER);
            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
            cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
            return cell;
        }
    }

    /* =========================
       SUMÁRIO EM ESTILO CARD
       ========================= */
    public static void insertSummary(StartParameters sttp) throws DocumentException {
        Document doc = sttp.getDocPDF();

        Paragraph title = new Paragraph("RESUMO DA EXECUÇÃO", FONT_SECTION);
        title.setSpacingAfter(10);
        doc.add(title);

        PdfPTable table = new PdfPTable(2);
        table.setWidthPercentage(100);

        addSummaryRow(table, "Projeto", sttp.getProps().getProperty("nomeProjeto", "N/A"));
        addSummaryRow(table, "URL Base", sttp.getProps().getProperty("url", "N/A"));
        addSummaryRow(table, "Ambiente Operacional", System.getProperty("os.name"));
        addSummaryRow(table, "Executor", System.getProperty("user.name"));

        doc.add(table);
        doc.add(new Paragraph(" "));
    }

    /* =========================
       INFRAESTRUTURA
       ========================= */
    public static void insertDateMobileDescription(StartParameters sttp) throws DocumentException {
        Document doc = sttp.getDocPDF();

        PdfPTable table = new PdfPTable(2);
        table.setWidthPercentage(100);

        PdfPCell header = new PdfPCell(new Phrase("INFRAESTRUTURA DE TESTE", FONT_LABEL));
        header.setColspan(2);
        header.setBackgroundColor(PRIMARY_COLOR);
        header.setPadding(8);
        header.setHorizontalAlignment(Element.ALIGN_LEFT);
        table.addCell(header);

        addSummaryRow(table, "Plataforma", sttp.getProps().getProperty("platformName", "N/A"));
        addSummaryRow(table, "Dispositivo/Browser", sttp.getProps().getProperty("deviceName", "N/A"));
        addSummaryRow(table, "Versão", sttp.getProps().getProperty("platformVersion", "N/A"));

        doc.add(table);
        doc.add(new Paragraph(" "));
    }

    /* =========================
       DETALHES DO CENÁRIO
       ========================= */
    public static void insertDescriptionExecution(StartParameters sttp) throws DocumentException {
        Document doc = sttp.getDocPDF();

        PdfPTable table = new PdfPTable(1);
        table.setWidthPercentage(100);

        PdfPCell header = new PdfPCell(new Phrase("DETALHAMENTO DO CENÁRIO", FONT_LABEL));
        header.setBackgroundColor(ACCENT_COLOR);
        header.setPadding(8);
        header.setHorizontalAlignment(Element.ALIGN_LEFT);
        header.setBorder(Rectangle.NO_BORDER);
        table.addCell(header);

        String[] line = sttp.getTableLine();

        addDetailRow(table, "Requisito:", get(line, 1));
        addDetailRow(table, "Objetivo:", get(line, 2));
        addDetailRow(table, "Caso de Teste:", get(line, 3));

        doc.add(table);
        doc.add(new Paragraph(" "));
    }

    /* =========================
       LOG DE AÇÕES
       ========================= */
    public static void createParagraphEntry(StartParameters sttp, LocalVariables lv) throws DocumentException {
        Document doc = sttp.getDocPDF();

        String action  = lv.getTypeAction() != null ? lv.getTypeAction() : "N/A";
        String element = lv.getRobotNameElement() != null ? lv.getRobotNameElement() : "N/A";
        String message = lv.getMessage() != null ? lv.getMessage() : "";
        String status  = lv.getStatus() != null ? lv.getStatus().toUpperCase() : "UNKNOWN";

        if ("PASS".equals(status)) {
            message = "Executado com sucesso";
        }

        String value = "—";
        try {
            if (lv.getRobotValueFild() != null && !lv.getRobotValueFild().isEmpty()) {
                value = lv.getRobotValueFild();
            }
        } catch (Exception ignored) {}

        BaseColor statusColor;
        BaseColor textColor = BaseColor.WHITE;

        switch (status) {
            case "PASS": statusColor = SUCCESS_COLOR; break;
            case "WARN": statusColor = WARNING_COLOR; break;
            case "FAIL":
            case "ERROR": statusColor = ERROR_COLOR; break;
            default:
                statusColor = BaseColor.LIGHT_GRAY;
                textColor = BaseColor.BLACK;
        }

        PdfPTable table = new PdfPTable(new float[]{2.5f, 3.5f, 3f, 6f, 2f});
        table.setWidthPercentage(100);

        if (!LOG_HEADER_PRINTED) {
            table.addCell(createHeaderCell("AÇÃO"));
            table.addCell(createHeaderCell("ELEMENTO"));
            table.addCell(createHeaderCell("VALOR"));
            table.addCell(createHeaderCell("MENSAGEM / LOG"));
            table.addCell(createHeaderCell("STATUS"));
            LOG_HEADER_PRINTED = true;
        }

        table.addCell(createBodyCell(action));
        table.addCell(createBodyCell(element));
        table.addCell(createBodyCell(value));

        PdfPCell msgCell = createBodyCell(message);
        if (!"PASS".equals(status)) {
            msgCell.setPhrase(new Phrase(message, new Font(Font.FontFamily.HELVETICA, 9, Font.ITALIC, ERROR_COLOR)));
        }
        table.addCell(msgCell);

        PdfPCell statusCell = new PdfPCell(new Phrase(status, new Font(Font.FontFamily.HELVETICA, 9, Font.BOLD, textColor)));
        statusCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        statusCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
        statusCell.setBackgroundColor(statusColor);
        statusCell.setBorderColor(BORDER_COLOR);
        statusCell.setPadding(6);
        table.addCell(statusCell);

        doc.add(table);
    }

    private static PdfPCell createHeaderCell(String text) {
        PdfPCell cell = new PdfPCell(new Phrase(text, new Font(Font.FontFamily.HELVETICA, 9, Font.BOLD, BaseColor.WHITE)));
        cell.setBackgroundColor(PRIMARY_COLOR);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setPadding(8);
        cell.setBorderColor(BaseColor.WHITE);
        return cell;
    }

    private static PdfPCell createBodyCell(String text) {
        PdfPCell cell = new PdfPCell(new Phrase(text, FONT_VALUE));
        cell.setPadding(8);
        cell.setBackgroundColor(BaseColor.WHITE);
        cell.setBorderColor(BORDER_COLOR);
        return cell;
    }

    /* =========================
       EVIDÊNCIAS
       ========================= */
    public static void addReportImage(StartParameters sttp, LocalVariables lv) throws Exception {
        Document doc = sttp.getDocPDF();

        PdfPTable table = new PdfPTable(1);
        table.setWidthPercentage(100);
        table.setSpacingBefore(15);

        PdfPCell msg = new PdfPCell(new Phrase("EVIDÊNCIA: " + lv.getRobotMessage(), FONT_LABEL));
        msg.setBackgroundColor(BACKGROUND_LIGHT);
        msg.setHorizontalAlignment(Element.ALIGN_LEFT);
        msg.setPadding(8);
        msg.setBorderColor(BORDER_COLOR);
        table.addCell(msg);

        Image img = Image.getInstance(lv.getPathEvidence());
        img.scaleToFit(doc.getPageSize().getWidth() - 80, doc.getPageSize().getHeight() - 250);

        PdfPCell imgCell = new PdfPCell(img);
        imgCell.setPadding(5);
        imgCell.setBorderColor(BORDER_COLOR);
        imgCell.setHorizontalAlignment(Element.ALIGN_CENTER);
        table.addCell(imgCell);

        doc.add(table);
    }

    public static void insertCurrentUrl(StartParameters sttp) throws DocumentException {
        if (sttp == null || sttp.getDriver() == null) return;

        String url;
        try {
            url = sttp.getDriver().getCurrentUrl();
        } catch (Exception e) {
            return;
        }

        if (url == null || url.trim().isEmpty()) return;

        Document doc = sttp.getDocPDF();
        PdfPTable table = new PdfPTable(1);
        table.setWidthPercentage(100);
        table.setSpacingBefore(10);

        PdfPCell header = new PdfPCell(new Phrase("URL DE EXECUÇÃO", FONT_LABEL));
        header.setBackgroundColor(BACKGROUND_LIGHT);
        header.setPadding(6);
        header.setBorder(Rectangle.BOTTOM);
        header.setBorderColor(BORDER_COLOR);
        table.addCell(header);

        PdfPCell value = new PdfPCell(new Phrase(url, new Font(Font.FontFamily.HELVETICA, 9, Font.NORMAL, ACCENT_COLOR)));
        value.setPadding(8);
        value.setBorder(Rectangle.NO_BORDER);
        table.addCell(value);

        doc.add(table);
    }

    /* =========================
       FECHAR PDF
       ========================= */
    public static void closePDF(StartParameters sttp) {
        if (sttp.getDocPDF() != null && sttp.getDocPDF().isOpen()) {
            sttp.getDocPDF().close();
        }
    }

    /* =========================
       HELPERS
       ========================= */
    private static void addSummaryRow(PdfPTable table, String label, String value) {
        PdfPCell l = new PdfPCell(new Phrase(label, FONT_LABEL));
        PdfPCell v = new PdfPCell(new Phrase(value, FONT_VALUE));
        l.setPadding(8);
        v.setPadding(8);
        l.setBackgroundColor(BACKGROUND_LIGHT);
        v.setBackgroundColor(BaseColor.WHITE);
        l.setBorderColor(BORDER_COLOR);
        v.setBorderColor(BORDER_COLOR);
        table.addCell(l);
        table.addCell(v);
    }

    private static void addDetailRow(PdfPTable table, String label, String value) {
        Paragraph p = new Paragraph();
        p.add(new Chunk(label + " ", FONT_LABEL));
        p.add(new Chunk(value, FONT_VALUE));
        PdfPCell cell = new PdfPCell(p);
        cell.setPadding(8);
        cell.setBackgroundColor(BaseColor.WHITE);
        cell.setBorderColor(BORDER_COLOR);
        table.addCell(cell);
    }

    private static String get(String[] arr, int idx) {
        return arr != null && arr.length > idx ? arr[idx] : "N/A";
    }
}
