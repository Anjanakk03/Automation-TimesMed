package PagepkgTimesMed;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PageClsTM 
{
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"body\"]/div/div[2]/div/div[1]/div/div[4]/div[2]/div/a") WebElement acc;
	@FindBy(xpath="//*[@id=\"body\"]/div/div[2]/div/div[1]/div/div[4]/div[2]/div/div/a[1]") WebElement reg;
	@FindBy(xpath="//*[@id=\"body\"]/section/section/div/div/div/div[2]/div/a")WebElement userchoose;
	@FindBy(xpath="/html/body/div[2]/div/div/div/div[1]/a[3]") WebElement reg2;
	@FindBy(xpath="//*[@id=\"Ltrigger\"]")WebElement userlg;
	@FindBy(id="normalmobile") WebElement user;
	@FindBy(id="normalpassword") WebElement pass;
	@FindBy(id="normallogin") WebElement lgbtn;
	@FindBy(xpath="/html/body/div[2]/div/div/div/div[1]/a[3]")WebElement registration;
	@FindBy(name="User_Name") WebElement name;
	@FindBy(name="Emailid")WebElement email;
	@FindBy(xpath="//*[@id=\"txtPhoneNo\"]") WebElement phno;
	@FindBy(xpath="//*[@id=\"User-Registration\"]/form/div[4]/input") WebElement age;
	@FindBy(xpath="//*[@id=\"User-Registration\"]/form/div[6]/input") WebElement passwd;
	@FindBy(xpath="//*[@id=\"User-Registration\"]/form/div[7]/input") WebElement ref;
	@FindBy(xpath="//*[@id=\"register_sumbmit\"]")WebElement regbtn;
	@FindBy(xpath="//*[@id=\"body\"]/div/div[2]/div/div[1]/div/div[1]/a") WebElement logo;
	@FindBy(xpath="/html/body/footer/div[1]/div/div/div/div[1]/div[2]/a[2]") WebElement aboutus;
	@FindBy(xpath="//*[@id=\"body\"]/div/div[2]/div/div[1]/div/div[1]/a/img") WebElement Lgimg;
	
	public PageClsTM(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public void accAction()
	{
		Actions a=new Actions(driver);
		a.moveToElement(acc).perform();
		reg.click();
		a.moveToElement(userchoose).click().perform();
        
	}
	public void lgoptclick() {
		userlg.click();
	}
	public void setval(String phno,String pw)
	{
		user.clear();
		user.sendKeys(phno);
		pass.clear();
		pass.sendKeys(pw);
	}
	public void lgClick()
	{
		lgbtn.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	public void clickreg()
	{
		registration.click();		
	}
	public void setMyac(String n,String mail,String pno,String a,String pwd,String r)
	{
	    name.sendKeys(n);
	    email.sendKeys(mail);
	    phno.sendKeys(pno);
	    age.sendKeys(a);
	    passwd.sendKeys(pwd);
	    ref.sendKeys(r);
	}
	public void regClick()
	{
		regbtn.click();
	}
	public boolean isRegistrationVisible()
	{
	    try {
	        return registration.isDisplayed();
	    } catch(Exception e) {
	        return false;
	    }
	}
    public void logoverify()
    {
    	if(logo.isDisplayed()==true)
    	{
    		System.out.println("Logo is present");
    	}
    	else
    	{
    		System.out.println("Logo not present");
    	}
    }
    public void scrolldown()
    {
    	driver.navigate().back();
    	JavascriptExecutor jc=(JavascriptExecutor)driver;
    	jc.executeAsyncScript("window.scrollBy(0,3000)", "");
    	Actions ac=new Actions(driver);
    	ac.moveToElement(aboutus).click(aboutus).perform();
    }
    public void screenshot() throws IOException 
    {
     File s=Lgimg.getScreenshotAs(OutputType.FILE);
     FileHandler.copy(s, new File("./screenshot/btnImg.png"));
    	
    }
	}

