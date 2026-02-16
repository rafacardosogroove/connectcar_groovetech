package commons.utils;

import commons.start.StartParameters;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CapturaData {

    private static final DateTimeFormatter EXECUTION_DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd_MM_yyyy_HH_mm");

    public static void captureExecutionDate(StartParameters params) {
        String executionDate = LocalDateTime.now().format(EXECUTION_DATE_FORMAT);
        params.setDateExec(executionDate);
    }
}
