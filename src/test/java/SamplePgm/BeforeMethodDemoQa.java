package SamplePgm;


import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(ListenerPgm.ListenerEx.class)
public class BeforeMethodDemoQa {
	WebDriver driver;

	@BeforeClass
	public void OpenBrowser() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/");
	}

	@BeforeMethod
	public void ElementsPage() throws InterruptedException {
		Thread.sleep(2000);
		WebElement element = driver.findElement(By.xpath("//div[@class=\"card-body\"]//h5[text()=\"Elements\"]"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 500);");
		Thread.sleep(3000);
		element.click();
	}

	@Test(priority = 1, enabled = false)
	public void TextBox() throws InterruptedException {
		Thread.sleep(3000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, -400);");
		Thread.sleep(2000);

		driver.findElement(By.xpath("//span[text()=\"Text Box\"]")).click();
		Thread.sleep(3000);
		WebElement fullName = driver.findElement(By.id("userName"));
		js.executeScript("arguments[0].scrollIntoView(true);", fullName);
		fullName.sendKeys("ABC");
		driver.findElement(By.id("userEmail")).sendKeys("abc@gmail.com");
		driver.findElement(By.id("currentAddress")).sendKeys("Thane");
		driver.findElement(By.id("permanentAddress")).sendKeys("Thane");
		Thread.sleep(2000);
		WebElement submit = driver.findElement(By.id("submit"));
		js.executeScript("arguments[0].scrollIntoView(true);", submit);
		submit.click();
		Thread.sleep(3000);

	}

	@Test(priority = 2, enabled = false)
	public void CheckBox() throws InterruptedException {
		Thread.sleep(3000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, -400);");
		Thread.sleep(2000);
		WebElement CheckBox = driver.findElement(By.xpath("//span[text()=\"Check Box\"]"));
		CheckBox.click();
		Thread.sleep(3000);
		WebElement plusIcon = driver
				.findElement(By.xpath("//span[@class=\"rc-tree-switcher rc-tree-switcher_close\"]"));
		js.executeScript("arguments[0].scrollIntoView(true);", plusIcon);
		plusIcon.click();
		Thread.sleep(2000);
		List<WebElement> plusClick = driver
				.findElements(By.xpath("//span[@class=\"rc-tree-switcher rc-tree-switcher_close\"]"));
		System.out.println(plusClick.size());
		for (int i = 0; i < plusClick.size(); i++) {
			Thread.sleep(2000);
			plusClick.get(i).click();
			Thread.sleep(2000);
		}
		//// span[@class="rc-tree-node-content-wrapper
		//// rc-tree-node-content-wrapper-open"]
		/// //span[@class=\"rc-tree-checkbox\"]
		List<WebElement> checkBoxClick = driver.findElements(By.xpath(
				"//span[@class=\"rc-tree-node-content-wrapper rc-tree-node-content-wrapper-open\"]/ancestor::div[@role=\"treeitem\"]//span[@class=\"rc-tree-checkbox\"]"));
		System.out.println(checkBoxClick.size());
		for (int i = 1; i < checkBoxClick.size(); i++) {
			Thread.sleep(1000);
			checkBoxClick.get(i).click();
			Thread.sleep(1000);

		}
		/*
		 * plusIcon.click(); WebElement desktopSelect =
		 * driver.findElement(By.xpath("//span[@aria-label=\"Select Desktop\"]"));
		 * desktopSelect.click(); Thread.sleep(2000); WebElement plusIconDocuments =
		 * driver.findElement(By.
		 * xpath("(//span[@class=\"rc-tree-switcher rc-tree-switcher_close\"])[2]"));
		 * plusIconDocuments.click(); WebElement workspace =
		 * driver.findElement(By.xpath("//span[@aria-label=\"Select WorkSpace\"]"));
		 * workspace.click(); WebElement officePlusIcon = driver.findElement(By.
		 * xpath("(//span[@class=\"rc-tree-switcher rc-tree-switcher_close\"])[3]"));
		 * officePlusIcon.click(); WebElement office =
		 * driver.findElement(By.xpath("//span[@aria-label=\"Select Office\"]"));
		 * office.click(); WebElement downloads =
		 * driver.findElement(By.xpath("//span[@aria-label=\"Select Downloads\"]"));
		 * downloads.click(); Thread.sleep(3000);
		 */
	}

	@Test(priority = 3, enabled = false)
	public void RadioBox() throws InterruptedException {
		Thread.sleep(3000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, -400);");
		Thread.sleep(2000);
		WebElement RadioBox = driver.findElement(By.xpath("//span[text()=\"Radio Button\"]"));
		RadioBox.click();
		Thread.sleep(3000);
		WebElement Yesradio = driver.findElement(By.xpath("//label[@for=\"yesRadio\"]"));
		js.executeScript("arguments[0].scrollIntoView(true);", Yesradio);
		Yesradio.click();
		Thread.sleep(2000);
		WebElement Impressiveradio = driver.findElement(By.xpath("//label[@for=\"impressiveRadio\"]"));
		Impressiveradio.click();
		Thread.sleep(3000);

	}

	@Test(priority = 4, enabled = false)
	public void Buttons() throws InterruptedException {

		Thread.sleep(3000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement buttons = driver.findElement(By.xpath("//span[text()=\"Buttons\"]"));
		js.executeScript("arguments[0].scrollIntoView(true);", buttons);
		buttons.click();
		Thread.sleep(3000);
		WebElement dblClick = driver.findElement(By.id("doubleClickBtn"));
		js.executeScript("arguments[0].scrollIntoView(true);", dblClick);
		Actions action = new Actions(driver);
		action.doubleClick(dblClick).build().perform();
		Thread.sleep(3000);
		WebElement rightClick = driver.findElement(By.id("rightClickBtn"));
		action.contextClick(rightClick).build().perform();
		Thread.sleep(2000);
		WebElement clickMe = driver.findElement(By.xpath("//button[text()=\"Click Me\"]"));
		js.executeScript("arguments[0].scrollIntoView(true);", clickMe);
		clickMe.click();
		Thread.sleep(5000);

	}

	@Test(priority = 5, enabled = false)
	public void links() throws InterruptedException {
		Thread.sleep(3000);
		WebElement links = driver.findElement(By.xpath("//span[text()=\"Links\"]"));
		links.click();
		Thread.sleep(2000);
		WebElement homeLink = driver.findElement(By.id("simpleLink"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", homeLink);
		Thread.sleep(1000);
		homeLink.click();
		Thread.sleep(2000);

		Set<String> handle = driver.getWindowHandles();
		Iterator<String> its = handle.iterator();
		String parentId = its.next();
		String childId = its.next();

		driver.switchTo().window(childId);
		WebElement bannerImg = driver.findElement(By.xpath("//img[@class=\"banner-image\"]"));
		bannerImg.click();

		// driver.switchTo().window(childId);
		Thread.sleep(2000);
		driver.switchTo().window(parentId);
		Thread.sleep(2000);

	}
	
	

	@Test(priority = 6, enabled = false)
	public void uploadDownload() throws InterruptedException {
		Thread.sleep(2000);
		WebElement uploadDownload = driver.findElement(By.xpath("//span[text()=\"Upload and Download\"]"));
		uploadDownload.click();
		WebElement download = driver.findElement(By.id("downloadButton"));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", download);
		Thread.sleep(2000);
		download.click();
		WebElement upload = driver.findElement(By.id("uploadFile"));
		upload.sendKeys("C:\\Users\\Akash\\Downloads\\flowerimg.jpg");
		Thread.sleep(2000);
	}

	@Test(priority = 7, enabled = false)
	public void form() throws InterruptedException {
		Thread.sleep(2000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement form = driver.findElement(By.xpath("//div[text()=\"Forms\"]"));
		js.executeScript("arguments[0].scrollIntoView(true);", form);
		form.click();
		Thread.sleep(3000);
		WebElement practiceForm = driver.findElement(By.xpath("//span[text()=\"Practice Form\"]"));
		js.executeScript("arguments[0].scrollIntoView(true);", practiceForm);
		practiceForm.click();
		Thread.sleep(2000);
		// Student register form
		WebElement firstName = driver.findElement(By.id("firstName"));
		js.executeScript("arguments[0].scrollIntoView(true);", firstName);
		firstName.sendKeys("ABC");
		WebElement lastName = driver.findElement(By.id("lastName"));
		lastName.sendKeys("xyz");
		WebElement email = driver.findElement(By.id("userEmail"));
		email.sendKeys("abc@gmail.com");
		WebElement genderMale = driver.findElement(By.id("gender-radio-1"));
		genderMale.click();
		WebElement mobileNum = driver.findElement(By.id("userNumber"));
		mobileNum.sendKeys("1234567890");
		WebElement dob = driver.findElement(By.id("dateOfBirthInput"));
		dob.click();
		Thread.sleep(2000);
		WebElement year = driver.findElement(By.xpath("//select[@class=\"react-datepicker__year-select\"]"));
		Select selectYear = new Select(year);
		selectYear.selectByVisibleText("1990");
		Thread.sleep(1000);
		WebElement month = driver.findElement(By.xpath("//select[@class=\"react-datepicker__month-select\"]"));
		Select selectMonth = new Select(month);
		selectMonth.selectByVisibleText("August");

		List<WebElement> date = driver.findElements(By.xpath("//div[@role=\"gridcell\"]"));
		for (int i = 0; i < date.size(); i++) {
			if (date.get(i).getText().equalsIgnoreCase("15")) {
				date.get(i).click();
				break;
			}
		}
		Thread.sleep(3000);
		// Subject
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// 1️⃣ Click the Subjects container
		WebElement subjectsDropdown = wait.until(ExpectedConditions.elementToBeClickable(By.id("subjectsContainer")));
		subjectsDropdown.click();

		// 2️⃣ Type the subject in the input
		WebElement subjectsInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("subjectsInput")));
		subjectsInput.sendKeys("Maths");

		// 3️⃣ Click the visible option from dropdown
		WebElement subjectOption = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//div[contains(@class,'option') and text()='Maths']")));
		subjectOption.click();

		/*
		 * WebElement subject = driver.findElement(By.xpath(
		 * "//div[contains(@class,\"subjects-auto-complete__input-container\")]"));
		 * Thread.sleep(2000); subject.click(); Thread.sleep(2000); subject.clear();
		 * Thread.sleep(2000); subject.sendKeys("computer science");
		 */

		WebElement sportsCheckbox = driver.findElement(By.xpath("//label[text()=\"Sports\"]"));
		sportsCheckbox.click();
		WebElement musicCheckbox = driver.findElement(By.xpath("//label[text()=\"Music\"]"));
		musicCheckbox.click();

		WebElement uploadPicture = driver.findElement(By.id("uploadPicture"));
		uploadPicture.sendKeys("C:\\Users\\Akash\\Downloads\\flowerimg.jpg");

		driver.findElement(By.id("currentAddress")).sendKeys("Thane");

		Thread.sleep(2000);

		WebElement selectState = driver
				.findElement(By.xpath("//div[@class=\"css-hlgwow\"]//div[@class=\"css-19bb58m\"]"));

		js.executeScript("arguments[0].scrollIntoView(true);", selectState);
		/*
		 * WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 * wait.until(ExpectedConditions.elementToBeClickable(selectState));
		 * Thread.sleep(2000); selectState.click(); Thread.sleep(2000); List<WebElement>
		 * state = driver.findElements(By.xpath("//div[@class=\"css-1nmdiq5-menu\"]"));
		 * System.out.println(state.size()); Thread.sleep(1000);
		 * selectState.sendKeys("NCR"); Thread.sleep(3000);
		 */
		//
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// 1️⃣ Click the state dropdown container
		WebElement stateDropdown = wait.until(ExpectedConditions.elementToBeClickable(By.id("state")));
		stateDropdown.click();

		// 2️⃣ Type the state name into the input
		WebElement stateInput = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='state']//input[@role='combobox']")));
		stateInput.sendKeys("NCR");

		// 3️⃣ Click the visible option in the dropdown
		WebElement stateOption = wait.until(
				ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(@class,'option') and text()='NCR']")));
		stateOption.click();

		// 1️⃣ Click the city dropdown container
		WebElement cityDropdown = wait.until(ExpectedConditions.elementToBeClickable(By.id("city")));
		cityDropdown.click();

		// 2️⃣ Type the city name into the input
		WebElement cityInput = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='city']//input[@role='combobox']")));
		cityInput.sendKeys("Delhi");

		// 3️⃣ Click the visible option in the dropdown
		WebElement cityOption = wait.until(ExpectedConditions
				.elementToBeClickable(By.xpath("//div[contains(@class,'option') and text()='Delhi']")));
		cityOption.click();

		Thread.sleep(4000);

	}

	// Browser Windows from Alert frames and window
	@Test(priority = 8, enabled = false)
	public void Windows() throws InterruptedException {
		Thread.sleep(2000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement alertFrame = driver.findElement(By.xpath("//div[text()=\"Alerts, Frame & Windows\"]"));
		js.executeScript("arguments[0].scrollIntoView(true);", alertFrame);
		Thread.sleep(3000);
		alertFrame.click();
		Thread.sleep(3000);
		WebElement browserWindow = driver.findElement(By.xpath("//span[text()=\"Browser Windows\"]"));
		js.executeScript("arguments[0].scrollIntoView(true);", browserWindow);
		browserWindow.click();
		Thread.sleep(6000);

		//
		WebElement newTab = driver.findElement(By.id("tabButton"));
		js.executeScript("arguments[0].scrollIntoView();", newTab);
		Thread.sleep(3000);
		newTab.click();

		Set<String> ids = driver.getWindowHandles();
		Iterator<String> its = ids.iterator();
		String parentid = its.next();
		String childid = its.next();

		driver.switchTo().window(childid);
		Thread.sleep(3000);
		WebElement newTabText = driver.findElement(By.id("sampleHeading"));
		System.out.println(newTabText.getText());
		// System.out.println("New Tab "+ driver.getTitle());

		driver.switchTo().window(parentid);
		Thread.sleep(3000);

		WebElement newWindow = driver.findElement(By.id("windowButton"));
		js.executeScript("arguments[0].scrollIntoView();", newWindow);
		Thread.sleep(3000);
		newWindow.click();

		driver.switchTo().window(childid);
		Thread.sleep(2000);
		WebElement newWindowText = driver.findElement(By.id("sampleHeading"));
		System.out.println(newWindowText.getText());

		driver.switchTo().window(parentid);
		Thread.sleep(3000);
		/*
		 * WebElement newWindowMessage =
		 * driver.findElement(By.id("messageWindowButton"));
		 * js.executeScript("arguments[0].scrollIntoView();",newWindowMessage);
		 * Thread.sleep(3000); newWindowMessage.click();
		 * 
		 * Set<String> windowhandles =driver.getWindowHandles(); List<String> handles =
		 * new ArrayList<String>(); handles.addAll(windowhandles);
		 * System.out.println(handles.size());
		 * 
		 * driver.switchTo().window(handles.get(3)); Thread.sleep(4000);
		 * driver.manage().window().maximize(); WebElement newWindowMessageText =
		 * driver.findElement(By.xpath("//body"));
		 * System.out.println(newWindowMessageText.getText());
		 * //System.out.println("New Window message Text "+ driver.getTitle());
		 * 
		 * driver.switchTo().window(handles.get(0));
		 */
	}

	@Test(priority = 9, enabled = false)
	public void Alerts() throws InterruptedException {
		Thread.sleep(2000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement alertFrame = driver.findElement(By.xpath("//div[text()=\"Alerts, Frame & Windows\"]"));
		js.executeScript("arguments[0].scrollIntoView(true);", alertFrame);
		Thread.sleep(3000);
		alertFrame.click();
		Thread.sleep(3000);
		WebElement alert = driver.findElement(By.xpath("//span[text()=\"Alerts\"]"));
		js.executeScript("arguments[0].scrollIntoView(true);", alert);
		alert.click();
		Thread.sleep(3000);
		WebElement alertBtn = driver.findElement(By.id("alertButton"));
		js.executeScript("arguments[0].scrollIntoView(true);", alertBtn);
		alertBtn.click();
		Thread.sleep(2000);
		driver.switchTo().alert().accept();

		WebElement confirmBtn = driver.findElement(By.id("confirmButton"));
		confirmBtn.click();
		Thread.sleep(2000);
		String text = driver.switchTo().alert().getText();
		System.out.println(text);
		Thread.sleep(2000);
		driver.switchTo().alert().dismiss();

		WebElement promptBox = driver.findElement(By.id("promtButton"));
		promptBox.click();
		Thread.sleep(2000);
		driver.switchTo().alert().sendKeys("Test");
		Thread.sleep(5000);
		driver.switchTo().alert().accept();

	}

	@Test(priority = 10, enabled = false)
	public void Frame() throws InterruptedException {
		Thread.sleep(2000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement alertFrame = driver.findElement(By.xpath("//div[text()=\"Alerts, Frame & Windows\"]"));
		js.executeScript("arguments[0].scrollIntoView(true);", alertFrame);
		Thread.sleep(3000);
		alertFrame.click();
		Thread.sleep(3000);
		WebElement frames = driver.findElement(By.xpath("//span[text()=\"Frames\"]"));
		js.executeScript("arguments[0].scrollIntoView(true);", frames);
		frames.click();
		Thread.sleep(3000);

		WebElement frame1 = driver.findElement(By.id("frame1"));
		js.executeScript("arguments[0].scrollIntoView(true);", frame1);
		Thread.sleep(1000);
		driver.switchTo().frame(frame1);
		Thread.sleep(1000);
		WebElement frame1Text = driver.findElement(By.id("sampleHeading"));
		System.out.println(frame1Text.getText());

		driver.switchTo().defaultContent();

		WebElement frame2 = driver.findElement(By.id("frame2"));
		js.executeScript("arguments[0].scrollIntoView(true);", frame2);
		Thread.sleep(1000);
		driver.switchTo().frame(frame2);
		Thread.sleep(1000);
		WebElement frame2Text = driver.findElement(By.id("sampleHeading"));
		System.out.println(frame2Text.getText());

		driver.switchTo().defaultContent();
	}

	/*
	 * @Test(priority = 11, enabled = false) public void NestedFrame() throws
	 * InterruptedException { Thread.sleep(2000); JavascriptExecutor js =
	 * (JavascriptExecutor) driver; WebElement alertFrame =
	 * driver.findElement(By.xpath("//div[text()=\"Alerts, Frame & Windows\"]"));
	 * js.executeScript("arguments[0].scrollIntoView(true);", alertFrame);
	 * Thread.sleep(3000); alertFrame.click(); Thread.sleep(3000); WebElement
	 * nestedFrames =
	 * driver.findElement(By.xpath("//span[text()=\"Nested Frames\"]"));
	 * js.executeScript("arguments[0].scrollIntoView(true);", nestedFrames);
	 * nestedFrames.click(); Thread.sleep(3000);
	 * 
	 * WebElement outerFrame = driver.findElement(By.id("frame1"));
	 * js.executeScript("arguments[0].scrollIntoView(true);", outerFrame);
	 * Thread.sleep(2000); driver.switchTo().frame(outerFrame);
	 * System.out.println(outerFrame.getText());
	 * 
	 * Thread.sleep(2000);
	 * 
	 * 
	 * 
	 * 
	 * }
	 */
	// Widgets
	@Test(priority = 12, enabled = false)
	public void datePicker() throws InterruptedException {
		Thread.sleep(2000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement Widgets = driver.findElement(By.xpath("//div[text()=\"Widgets\"]"));
		js.executeScript("arguments[0].scrollIntoView(true);", Widgets);
		Thread.sleep(3000);
		Widgets.click();
		Thread.sleep(3000);
		WebElement datePicker = driver.findElement(By.xpath("//span[text()=\"Date Picker\"]"));
		js.executeScript("arguments[0].scrollIntoView(true);", datePicker);
		datePicker.click();
		Thread.sleep(6000);

		WebElement selectDate = driver.findElement(By.id("datePickerMonthYearInput"));
		js.executeScript("arguments[0].scrollIntoView(true);", selectDate);
		selectDate.click();
		WebElement year = driver.findElement(By.xpath("//select[@class=\"react-datepicker__year-select\"]"));
		Select selectYear = new Select(year);
		selectYear.selectByVisibleText("1994");
		Thread.sleep(1000);
		WebElement month = driver.findElement(By.xpath("//select[@class=\"react-datepicker__month-select\"]"));
		Select selectMonth = new Select(month);
		selectMonth.selectByVisibleText("March");

		List<WebElement> date = driver.findElements(By.xpath("//div[@role=\"gridcell\"]"));
		for (int i = 0; i < date.size(); i++) {
			if (date.get(i).getText().equalsIgnoreCase("20")) {
				date.get(i).click();
				break;
			}

		}
		Thread.sleep(2000);

		String expectedYear = "2021";
		String expectedMonth = "June";
		String expecteDate = "11";
		String expectedTime = "12:15";
		WebElement dateTime = driver.findElement(By.id("dateAndTimePickerInput"));
		dateTime.click();
		// WebElement actualYear =
		// driver.findElement(By.xpath("//span[@class=\"react-datepicker__year-read-view--selected-year\"]"));
		// actualYear.getText();
		// WebElement actualMonth =
		// driver.findElement(By.xpath("//span[@class=\"react-datepicker__month-read-view--selected-month\"]"));
		// actualMonth.getText();

		while (true) {
			String actualYear = driver
					.findElement(By.xpath("//span[@class=\"react-datepicker__year-read-view--selected-year\"]"))
					.getText();
			String actualMonth = driver
					.findElement(By.xpath("//span[@class=\"react-datepicker__month-read-view--selected-month\"]"))
					.getText();

			if (actualYear.equalsIgnoreCase(expectedYear) && (actualMonth.equalsIgnoreCase(expectedMonth))) {
				List<WebElement> dayList = driver
						.findElements(By.xpath("//div[contains(@class,\"react-datepicker__day \")]"));
				for (WebElement e : dayList) {
					String day = e.getText();
					if (day.equals(expecteDate)) {
						e.click();
						break;
					}
				}
				Thread.sleep(4000);
				break;
			} else {
				driver.findElement(By.xpath(
						"//button[contains(@class,\"react-datepicker__navigation react-datepicker__navigation--previous\")]"))
						.click();

			}
		}

		List<WebElement> time = driver.findElements(By.xpath("//ul[@class=\"react-datepicker__time-list\"]//li"));
		for (int i = 0; i < time.size(); i++) {

			if (time.get(i).getText().equalsIgnoreCase(expectedTime)) {
				time.get(i).click();
				break;
			}
		}

		Thread.sleep(8000);
	}
	
	//interactions from droppable
	@Test(priority = 13, enabled = true)
	public void droppable() throws InterruptedException {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		WebElement interaction = driver.findElement(By.xpath("//div[text()=\"Interactions\"]"));
		js.executeScript("arguments[0].scrollIntoView(true);", interaction);
		wait.until(ExpectedConditions.elementToBeClickable(interaction));
		interaction.click();
		WebElement droppable = driver.findElement(By.xpath("//span[text()=\"Droppable\"]"));
		js.executeScript("arguments[0].scrollIntoView(true);", droppable);
		wait.until(ExpectedConditions.elementToBeClickable(droppable));
		droppable.click();
		Actions action = new Actions(driver);
		WebElement drag = driver.findElement(By.id("draggable"));
		js.executeScript("arguments[0].scrollIntoView(true);", drag);
		WebElement drop = driver.findElement(By.id("droppable"));
		Thread.sleep(3000);
		action.dragAndDrop(drag, drop).build().perform();
		Thread.sleep(5000);
	}
	
	@Test(priority = 14, enabled = false)
	public void BrokenLinks(){
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		WebElement brokenLinks = driver.findElement(By.xpath("//span[text()=\"Broken Links - Images\"]"));
		js.executeScript("arguments[0].scrollIntoView(true);", brokenLinks);
		brokenLinks.click();
		WebElement properLinkClick = driver.findElement(By.xpath("//a[text()=\"Click Here for Valid Link\"]"));
		js.executeScript("arguments[0].scrollIntoView(true);", properLinkClick);
		String url = properLinkClick.getAttribute("href");
		
		 if (url == null || url.isEmpty()) {
            System.out.println("Skipped empty href");
            
        }
		 
		 try {
            HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
            connection.setConnectTimeout(5000);
            connection.connect();

            int responseCode = connection.getResponseCode();

            if (responseCode < 400) {
                System.out.println("✅ Valid Link: " + url + " --> " + responseCode);
            }

        } catch (Exception e) {
            System.out.println("⚠ Unable to check: " + url);
        }

		WebElement brokenLinkClick = driver.findElement(By.xpath("//a[text()=\"Click Here for Broken Link\"]"));
		js.executeScript("arguments[0].scrollIntoView(true);", brokenLinkClick);
		//brokenLinkClick.click();
		String urlbroken = brokenLinkClick.getAttribute("href");
		
		 if (urlbroken == null || urlbroken.isEmpty()) {
             System.out.println("Skipped empty href");
             
         }
		 
		 try {
             HttpURLConnection connection = (HttpURLConnection) new URL(urlbroken).openConnection();
             connection.setConnectTimeout(5000);
             connection.connect();

             int responseCode = connection.getResponseCode();

             if (responseCode >= 400) {
                 System.out.println("❌ Broken Link: " + urlbroken + " --> " + responseCode);
             } else {
                 System.out.println("✅ Valid Link:  " + urlbroken + " --> " + responseCode);
             }

         } catch (Exception e) {
             System.out.println("⚠ Error checking link: " + urlbroken);
         }
		
		
	}

	@AfterMethod
	public void backElements() throws InterruptedException {
		driver.navigate().back();
		driver.navigate().back();
		Thread.sleep(3000);
		Actions action = new Actions(driver);
		action.keyDown(Keys.HOME).build().perform();

	}

	@AfterClass
	public void close() {
		driver.quit();
	}

}
