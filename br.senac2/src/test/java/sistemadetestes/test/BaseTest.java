package sistemadetestes.test;

import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public abstract class BaseTest{
	
	protected static WebDriver driver;
//	private static final String URL_BASE = "https://www.google.com";
	private static final String URL_BASE = "C:\\Users\\36129382024.1n\\Desktop\\selenium-lab-main\\sistema\\produtos.html";
	private static final String PATH_DRIVE = "C:\\Users\\36129382024.1n\\Desktop\\br.senac2\\src\\test\\resources\\chromedriver14207444.exe";
	
	@BeforeClass
	public static void iniciar() {
		System.setProperty("webdriver.chrome.driver", PATH_DRIVE);
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(URL_BASE);
	}
	
	@AfterClass
	public static void finalizar() {
		driver.quit();
	}
	
}