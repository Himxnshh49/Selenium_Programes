package DataProviderAnotation;
import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.*;

public class ReverseExcel {

    public static void main(String[] args) throws Exception {

      
        FileInputStream fs = new FileInputStream("C:\\Users\\harsh\\Desktop\\ExcelRead.xlsx");
        Workbook wf = WorkbookFactory.create(fs);
        Sheet sh = wf.getSheet("Sheet1");

        int row = sh.getPhysicalNumberOfRows();
        int col = sh.getRow(0).getPhysicalNumberOfCells();

      
        Object[][] obj = new Object[row][col];

      
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
               String str = sh.getRow(i).getCell(j).toString(); 
                String at=str.replace(".0","");
                int num = Integer.parseInt(at);
                if (num%2==0) {
					System.out.println("its evven num "+num);
				} else {
					
					System.out.println("its odd num "+num);
				}
                
               boolean isboolean = true;
               if(num<2)
           		isboolean = false;
                for(int i1 = 2;i1<num/2;i1++)
                {
                	if(num/i1==0)
                		isboolean = false;	
                }
                if (isboolean) {
					System.out.println("its primme number "+num);
				}else System.out.println("its not primme number "+num);
        }

        }
    }
}