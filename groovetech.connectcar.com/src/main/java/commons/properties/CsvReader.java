package commons.properties;

import java.io.FileNotFoundException;
import java.io.FileReader;

import com.opencsv.CSVReader;

import commons.start.StartParameters;

public class CsvReader {

	
	public static void readFileCsv(StartParameters sttp) throws FileNotFoundException {
		
		CSVReader reader = new CSVReader(new FileReader(sttp.getProps().getProperty("massaDados")), ';');
		

		sttp.setReader(reader);
		
		
		
		
	}
	
	
}
