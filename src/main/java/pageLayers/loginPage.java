package pageLayers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class loginPage {

	private By un=By.name("username");
	private By pwd=By.name("password");
	private By loginbtn=By.xpath("//button[.=' Login ']");
	private WebDriver driver;
	

public loginPage(WebDriver driver)
{
	this.driver=driver;
}
public void enterUsn(String text)
{
	driver.findElement(loginbtn).sendKeys(text);
}
public void entPwd(String text)
{
	driver.findElement(loginbtn).sendKeys(text);
}
public void lgnBtn()
{
	driver.findElement(loginbtn).click();
}
}
