package DataProviderAnotation;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

import org.apache.poi.ss.usermodel.*;

public class remDup {

    public static void main(String[] args) throws IOException {

        FileInputStream fs = new FileInputStream("C:\\Users\\harsh\\Desktop\\ExcelRead.xlsx");
        Workbook wf = WorkbookFactory.create(fs);
        Sheet sh = wf.getSheet("Sheet2");

        int row = sh.getPhysicalNumberOfRows();
        int col = sh.getRow(0).getPhysicalNumberOfCells();

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {

                String str = sh.getRow(i).getCell(j).toString();

                /*boolean[] b = new boolean[str.length()];
                String result = "";

                for (int k = 0; k < str.length(); k++) {

                    if (b[k]) 
                    	continue; 

                    char ch = str.charAt(k);
                    result += ch;

                    for (int l = k + 1; l < str.length(); l++) {
                        if (ch == str.charAt(l)) {
                            b[l] = true; 
                        }
                    }
                }*/
                
                
                
                Set set = new HashSet();
                set.add(str);
                
                System.out.print(set +"   ");
                
            }
           
        }

     
    }
}