package commons.actions;

import commons.pdf.Pdf;
import commons.start.LocalVariables;
import commons.start.StartParameters;
import commons.utils.CaptureScreen;

public class Evidence {

	public static void evidenceResult(StartParameters sttp, LocalVariables lv)
			throws Throwable {

//Esse

		if (sttp.isCondition()) {

			Pdf.addTitlePage(sttp);
			lv.pathEvidence = CaptureScreen.capturePage(sttp, lv);

			Pdf.addReportImage(sttp, lv);

		} else {

			lv.setPathEvidence(CaptureScreen.capturePage(sttp, lv));

			Pdf.addReportImage(sttp, lv);

		}

	}

}
