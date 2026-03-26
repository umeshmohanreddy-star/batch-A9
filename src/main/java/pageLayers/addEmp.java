package pageLayers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class addEmp {

	private WebDriver driver;
	private By pim=By.xpath("//a[.='PIM']");
	private By adEmp=By.xpath("//a[.='Add Employee']");
	private By fNmae=By.name("firstName");
	private By lName=By.name("lastName");
	private By save=By.xpath("//button[@type='submit']");
	
	public addEmp(WebDriver driver)
	{
		this.driver=driver;
	}
	public void pim()
	{
		driver.findElement(pim).click();
		
	}
	public void adEmp()
	{
		driver.findElement(adEmp).click();
		
	}
	public void fName(String text)
	{
		driver.findElement(fNmae).sendKeys("virat");
	}
	public void lName(String text)
	{
		driver.findElement(lName).sendKeys("kohli");
	}
	public void save()
	{
		driver.findElement(save).click();
	}
}
