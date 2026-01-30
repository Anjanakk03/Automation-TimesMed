package testpkgTimesMed;

import org.testng.annotations.Test;
import PagepkgTimesMed.PageClsTM;
import basepkgTimesMed.BaseClsTM;
import utilitiespkg.UtilityClass;

public class TestClsTM extends BaseClsTM 
{
  @Test(priority=1)
  public void testTm() throws InterruptedException
  {
	  test=extent.createTest("DataDriven Test");
	 PageClsTM ob= new PageClsTM(driver);
	 String xl="C:\\Users\\User\\OneDrive\\Documents\\BookTimes.xlsx";
	 String sht="Sheet1";
	 int rowcount=UtilityClass.getRowCounts(xl, sht);
	 ob.logoverify();
	 for(int i=1;i<=rowcount;i++)
	 {  	 
		 ob.accAction();
		 ob.lgoptclick();
		 String phno=UtilityClass.getCellcount(xl, sht, i, 0);
		 System.out.println(phno);
		 String pw=UtilityClass.getCellcount(xl, sht, i, 1);
		 System.out.println(pw);
		 ob.setval(phno, pw);
		 ob.lgClick();
		 Thread.sleep(500);
		 if(ob.isRegistrationVisible())
		 {
		 ob.clickreg();
		 ob.setMyac("hjkghjh", "caghs@gmail.com", "2325346050", "44", "6578@gjh", "yy");
		 Thread.sleep(500);
		 ob.regClick();
		 }
	 }
  }
//  
}
