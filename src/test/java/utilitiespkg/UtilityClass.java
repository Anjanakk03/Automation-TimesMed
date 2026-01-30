package utilitiespkg;

import java.io.File;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class UtilityClass {
	public static int getRowCounts(String xl, String sht) {
		try {
			File f = new File(xl);
			XSSFWorkbook w = new XSSFWorkbook(f);
			return w.getSheet(sht).getLastRowNum();
		} catch (Exception e) {
			return 0;
		}
	}

	public static String getCellcount(String xl,String sht,int r,int c)
  {
	  try
	  {
	  File f=new File(xl);
	  XSSFWorkbook w=new XSSFWorkbook(f);
	  XSSFCell cell=w.getSheet(sht).getRow(r).getCell(c);
	  if(cell.getCellType()==CellType.STRING)
	  {
		  return cell.getStringCellValue();
	  }
	  else
	  {
		  return cell.getRawValue();
	  }
	  }
	  catch(Exception e)
	  {
		  return "";
	  }
  }
}
