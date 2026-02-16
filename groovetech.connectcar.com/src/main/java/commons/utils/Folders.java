package commons.utils;

import commons.start.StartParameters;

import java.io.File;

public class Folders {

    /* =========================
       Pasta principal da execução
       ========================= */
    public static void createExecutionFolder(StartParameters params) {

        String basePath = params.getProps().getProperty("localPastaPrincipal");
        String executionDate = params.getDateExec();

        File executionDir = new File(basePath, executionDate);

        if (!executionDir.exists() && !executionDir.mkdirs()) {
            throw new IllegalStateException(
                    "Não foi possível criar a pasta principal: " + executionDir.getAbsolutePath()
            );
        }

        params.setDir(executionDir);
    }

    /* =========================
       Subpasta do cenário
       ========================= */
    public static void createTestCaseFolder(StartParameters params) {

        String testCaseName = params.getTableLine()[0];
        File testCaseDir = new File(params.getDir(), testCaseName);

        if (!testCaseDir.exists() && !testCaseDir.mkdirs()) {
            throw new IllegalStateException(
                    "Não foi possível criar a subpasta do teste: " + testCaseDir.getAbsolutePath()
            );
        }

        params.setDir2(testCaseDir);
    }
}
