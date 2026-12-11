package runningdinnergipssolution.runner;

import runningdinnermetamodel.CsvToModel;
import runningdinnermetamodel.XmiToCsv;
import runningdinnermetamodel.GIPSSolutionValidationTest;

public class RunAll {

    public static void main(String[] args) throws Exception {
    		String folder = "example1";
    		
    		System.out.println("CsvToModel started");
        CsvToModel.main(new String[] {folder,"1","1"});
        
        System.out.println("Runner started");
        Runner.main(new String[] {folder});
        
        System.out.println("XmiToCsv started");
        XmiToCsv.main(new String[] {folder});
        
        System.out.println("GIPSSolutionValidationTest started");
        GIPSSolutionValidationTest.main(new String[] {folder});
        
        System.out.println("Alle Schritte fertig.");
    }
}