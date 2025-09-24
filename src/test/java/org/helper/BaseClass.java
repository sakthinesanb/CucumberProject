package org.helper;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BaseClass {

	public static WebDriver driver;
	static Actions actions;
	static Robot robot;
	static JavascriptExecutor js;
	static Select s;
	static WebDriverWait wait;

	public static void launchUrl(String url) {
		driver.get(url);
	}

	public static void browserLaunch() {
		driver = new ChromeDriver();
	}

	public static void maxWindow() {
		driver.manage().window().maximize();

	}

	public static String currentUrl() {
		String s = driver.getCurrentUrl();
		return s;

	}

	public static void GetTitle() {
		String title = driver.getTitle();
		System.out.println(title);
	}

	public static void screenshot(String name) throws IOException {
		TakesScreenshot s = (TakesScreenshot) driver;
		File f = s.getScreenshotAs(OutputType.FILE);
		File destination = new File("C:\\Users\\imsan\\eclipse-workspace\\MavenPro\\screenshots\\" + name + ".png");
		FileUtils.copyDirectory(f, destination);
	}

	public static void hover(String xpath) {
		actions = new Actions(driver);
		WebElement element = driver.findElement(By.xpath(xpath));
		actions.moveToElement(element);
	}

	public static void contextClick() {
		actions.contextClick();
	}

	public static void doubleClick() {
		actions.doubleClick();
	}

	public static void copyFrom() throws AWTException {
		robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_C);

		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyRelease(KeyEvent.VK_C);

	}

	public static void pasteTo() throws AWTException {
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);

		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyRelease(KeyEvent.VK_V);

	}

	public static void undo() throws AWTException {
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_Z);

		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyRelease(KeyEvent.VK_Z);
	}

	public static void downArrow() throws AWTException {
		robot.keyPress(KeyEvent.VK_PAGE_DOWN);
		robot.keyRelease(KeyEvent.VK_PAGE_DOWN);
	}

	public static void click(String xpath) {
		js = (JavascriptExecutor) driver;
		WebElement element = driver.findElement(By.xpath(xpath));
		js.executeScript("arguments[0].click()", element);
	}

	public static void scrollDown(String xpath) {
		WebElement element = driver.findElement(By.xpath(xpath));
		js.executeScript("arguments[0].scrollIntoView('true')", element);
	}

	public static void scrollUp(String xpath) {
		WebElement element = driver.findElement(By.xpath(xpath));
		js.executeScript("arguments[0].scrollIntoView('false')", element);
	}

	public static void ismultiple(String id) {
		WebElement element = driver.findElement(By.id(id));
		s = new Select(element);
		boolean ismultiple = s.isMultiple();
		System.out.println(ismultiple);
	}

	public static void selectIndex(int index, WebElement element) {
		s = new Select(element);
		s.selectByIndex(index);
	}

	public static void getOptions(String id) {
		WebElement element = driver.findElement(By.id(id));
		s = new Select(element);
		List<WebElement> allOptions = s.getOptions();
		for (WebElement options : allOptions) {
			System.out.println(options.getText());
		}
	}

	public static void switchWindow(int windowId) {
		Set<String> handles = driver.getWindowHandles();
		List<String> l = new ArrayList<>();
		l.addAll(handles);
		String childId = l.get(windowId);
		driver.switchTo().window(childId);
	}

	public static String getData(String name, int rowNo, int cellNo) throws IOException {
		File f = new File("C:\\Users\\imsan\\eclipse-workspace\\MavenPro\\Excel\\Data.xlsx");
		FileInputStream fIn = new FileInputStream(f);
		Workbook book = new XSSFWorkbook(fIn);
		Sheet sheet = book.getSheet("Login");
		Row row = sheet.getRow(rowNo);
		Cell cell = row.getCell(cellNo);
		int type = cell.getCellType();
		name = "";
		if (type == 1) {
			name = cell.getStringCellValue();
		} else if (DateUtil.isCellDateFormatted(cell)) {
			Date date = cell.getDateCellValue();
			SimpleDateFormat sdate = new SimpleDateFormat("dd-MMMMM-yyyy");
			name = sdate.format(date);
		} else {
			double d = cell.getNumericCellValue();
			long l = (long) d;
			name = String.valueOf(l);
		}
		return name;

	}

	public static String getdatajs(String name) {
		js.executeScript(name);
		return name;
	}

	public static void implicitlywait(long time) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(time));

	}

	public static void explicitlywait(long time) {
		wait = new WebDriverWait(driver, Duration.ofSeconds(time));
	}

	public static void print(String txtString) {
		System.out.println(txtString);
	}

	public static void closeBrowser() {
		driver.close();
	}

	public static void quitBrowser() {
		driver.quit();
	}

}
