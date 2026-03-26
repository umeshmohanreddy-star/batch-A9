package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pageLayers.addEmp;

public class BasePage {
WebDriver driver;
addEmp emp;
	public void setUp()
	{
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		emp=new addEmp(driver);
		emp.adEmp();
		emp.pim();
		emp.fName("virat");
		emp.lName("kohli");
		emp.save();
		
	}
}
