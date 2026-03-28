package DataProviderAnotation;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Rev {

public static void main(String[] args) throws EncryptedDocumentException, IOException {
	
	 FileInputStream fs = new FileInputStream("C:\\Users\\harsh\\Desktop\\ExcelRead.xlsx");
     Workbook wf = WorkbookFactory.create(fs);
     Sheet sh = wf.getSheet("Sheet2");

     int row = sh.getPhysicalNumberOfRows();
     int col = sh.getRow(0).getPhysicalNumberOfCells();

   
     Object[][] obj = new Object[row][col];

   
     for (int i = 0; i < row; i++) {
    	 String rev = "";
         for (int j = 0; j < col; j++) {
            String str = sh.getRow(i).getCell(j).toString(); 
            
            for (int k = str.length()-1; k>=0; k--) {
				rev+=str.charAt(k);
			}
            System.out.println(rev+ "   ");   
         }
      }
   
     
     
     
   

}
}
