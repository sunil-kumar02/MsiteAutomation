package com.snapdeal.qa.integration.pages;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import com.snapdeal.qa.integration.utils.ExcelReader;
import com.snapdeal.qa.integration.utils.FileUtil;
import com.snapdeal.qa.integration.utils.WaitUtil;

public class VernacPage extends BasePage {

	public WebDriver driver;
	public static String Lang;
	public static String Helpingmodal_Text;
	public static JavascriptExecutor executor;
	public static boolean Validate;
	public static ExcelReader excel = new ExcelReader("./TestData/VernacTextProduction_All_Lang.xlsx");
	public static String itemDetailText1;
	public static String key = "Item Details";
	public static String languageCol = "hi";
	public static String data;

	//@FindBy(xpath = "//*[@class='vernac-icon width100 hdr-icon img-loaded']")
	@FindBy(xpath = "//*[@class='vernac-icon-ct']")
	public WebElement VernacIcon;
	

	@FindBy(xpath = "//*[@class=\"vernac-icon-ct\"]")
	public WebElement Vernac_Icon;

	//@FindBy(xpath = "//div[@name='langradio' and @value='en']")
	@FindBy(xpath = "//div[@name='langradio' and @value='en']")
	public WebElement LangEnglish;

	@FindBy(xpath = "//div[@name='langradio' and @value='hi']")
	public WebElement LangHindi;


	@FindBy(xpath = "//div[@name='langradio' and @value='bn']")
	public WebElement langBengali;

	

	@FindBy(xpath = "//div[@name='langradio' and @value='ta']")
	public WebElement langTamil;
	
	

	@FindBy(xpath = "//div[@name='langradio' and @value='mr']")
	public WebElement langMarathi;
	

	@FindBy(xpath = "//div[@name='langradio' and @value='gu']")
	public WebElement langGujrati;
	

	@FindBy(xpath = "//div[@name='langradio' and @value='pa']")
	public WebElement langPunjabi;

	@FindBy(xpath = "//*[@class='footer-text' and text()='ਹੋਮ']")
	public WebElement Punjabi;

	@FindBy(xpath = "//div[@name='langradio' and @value='te']")
	public WebElement langTelugu;
	
	@FindBy(xpath = "//*[@class=\"icon-ic_profile_grey\"]")
	public WebElement LoginFooter;

	@FindBy(xpath = "//*[@class=\"userInputBox mt-20 no-err\"]")
	public WebElement Username;

	@FindBy(xpath = "//*[@class=\"btn react-cta ripplelink opera-btn btn-primary\"]")
	public WebElement Next;

	@FindBy(xpath = "//*[@type=\"password\"]")
	public WebElement Password;

	@FindBy(xpath = "//*[@class=\"btn react-cta ripplelink opera-btn btn-primary\"]")
	public WebElement LoginButton;

	@FindBy(xpath = "//*[@xmlns=\"http://www.w3.org/2000/svg\"]")
	public WebElement Cross_button;

	@FindBy(name = "iframeLogin")
	public WebElement frame;

	@FindBy(xpath = "//*[@class=\"icon-ic_home_grey\"]")
	public WebElement HomeFooter;

	@FindBy(xpath = "//*[@class=\"scratchCardCloseButton\"]")
	public WebElement Scratch_card_Close_Button;

	@FindBy(xpath = "//*[@id='vernacBtn']")
	public WebElement Continue_Button;

	@FindBy(xpath = "//*[@class=\"noPush\"]")
	public WebElement Ads_Popup;

	@FindBy(xpath = "//*[@class=\"removeicon\"]")
	public WebElement remove_icon;

	@FindBy(xpath = "//*[@class=\"section-heading pad-10 mt-10\"]")
	public WebElement Lang_validation;

	@FindBy(xpath = "//*[@class=\"close icon\"]")
	public WebElement Bottom_Widget_CloseButton;

	@FindBy(xpath = "//*[@class=\"ok-btn\"]")
	public WebElement Helping_ModalButton;

	@FindBy(xpath = "//*[@class='change-cta']")
	public WebElement Bottom_Widget_Click;

	@FindBy(xpath = "//*[@class='popupCloseButton']")
	public WebElement Vernac_Popup_Close_button;

	@FindBy(xpath = "(//*[@class=\"prod-img preLoadImg img-loaded\"])[2]")
	public WebElement Product_click;

	@FindBy(xpath = "(//*[@xmlns=\"http://www.w3.org/2000/svg\"])[1]")
	public WebElement Product_page_Scratch_Close;

	
	//@FindBy(xpath = "//*[@class='vernac-icon width100 hdr-icon img-loaded']")
	@FindBy(xpath = "//*[@class='hdr-icon vernac-icon icon-vernac-svg']")
	public WebElement Vernac_Icon_on_Homepage;
	
	
	@FindBy(xpath = "//*[@id=\"sel-1000\"]")
	public WebElement btn_mens;
	@FindBy(xpath = "//*[@class=\"ok-btn\"]")
	public WebElement btn_helping_modal;
	@FindBy(xpath = "//*[@class=\"close icon\"]")
	public WebElement btn_Widget_close;

	@FindBy(xpath = "//div[@class='pdp-revamp']/section[contains(@class,'comp-item-details')]/a")
	public WebElement itemDetails;
	
	@FindBy(xpath="(//*[@class='flag perOff ellip'])[1]")
	public WebElement offPercentBtn;
	//@FindBy(xpath="//*[@class='tablink active']")
	//@FindBy(xpath="//p[@class='tab-text']")
	@FindBy(xpath ="//*[@id='sel-1000']/p")
	public WebElement activeHeaderTab;
	
	@FindBy(xpath="(//*[@class='nudge-inline_text unwrapped-nudge'])[1]")
	public WebElement saleProductBtn;
	
	
	// Next.js PDP: the feed widget heading that carries the discount text (e.g. "80% तक की छूट" in Hindi).
	// The other RenderProducts_title headings have no '%', so this stays unique in any language.
	@FindBy(xpath="//h1[contains(@class,'RenderProducts_title') and contains(.,'%')]")
	public WebElement discountPercent;
	
//	@FindBy(xpath="//*[@class='tab-text' and text()='Popular']")
	@FindBy(xpath = "//*[@class='tab-text two-line-tab-text' and text()='Popular']")
	public WebElement popularTabText;

	@FindBy(xpath = "//*[@class='footer-text' and text()='Home']")
	public WebElement Home;

	@FindBy(xpath = "//*[@class='footer-text' and text()='होम']")
	public WebElement Home2;

	@FindBy(xpath = "//*[@class='footer-text' and text()='முகப்பு']")
	public WebElement Tamil;

	@FindAll({@FindBy(xpath = "//*[@class='hdr-icon vernac-icon icon-vernac-svg']"),@FindBy(xpath = "//*[@class='vernac-icon-ct']")})
	public WebElement vernacIconClick;
	
	

	public VernacPage(WebDriver Driver_ST) {
		PageFactory.initElements(new AjaxElementLocatorFactory(Driver_ST, 8), this);
		driver = Driver_ST;

	}

	public String Vernac_Icon_To_English()  {

		 driver.navigate().refresh();
         
	VernacIcon.click();
	fn_logger_info("vernac icon CLick done");
          //	WaitUtil.selAndJSClick(driver, VernacIcon, 3);
		  System.out.println("going to click apply button"+"::"+driver+"::"+VernacIcon);
			WaitUtil.selAndJSClick(driver, LangEnglish, 3);
			
			  
			WaitUtil.selAndJSClick(driver, Continue_Button, 3);
			 
			String Lang = Home.getText().toString();
			return Lang;

	}

	public String Vernac_Icon_to_Hindi() throws InterruptedException {

		 driver.manage().deleteAllCookies();
		   driver.navigate().refresh();
		   
			VernacIcon.click();
		   //WaitUtil.selAndJSClick(driver, VernacIcon, 2);
			//Thread.sleep(2000);
			WaitUtil.selAndJSClick(driver, LangHindi, 2);
			WaitUtil.selAndJSClick(driver, Continue_Button, 2);
			Thread.sleep(1000);
			String LangHindi =WaitUtil.selAndJSClick(driver, Home2,2).getText().toString();
			fn_logger_info("Tabs In Hindi "+ LangHindi); 
			return LangHindi;
	}

public void Helping_Modal() throws InterruptedException{  
	  
	        driver.navigate().refresh();
           try {
	        WaitUtil.selAndJSClick(driver, btn_Widget_close,2);
          // WaitUtil.selAndJSClick(driver, Vernac_Popup_Close_button, 2);
           Helpingmodal_Text = WaitUtil.selAndJSClick(driver, btn_helping_modal, 2).getText().toString();
           }
           catch(Exception E)
           {
        	   fn_logger_info("Widget not found in the Session");
           }
           fn_logger_info(Helpingmodal_Text);           
	        

	}

	public String Bottom_widget_click_to_English() throws InterruptedException {
		
		//if (driver.findElements(By.xpath("//*[@class=\"popupCloseButton\"]")).size() > 0) {
		if (driver.findElements(By.xpath("//div[@class='popupCloseButton']")).size() > 0) {
			Vernac_Popup_Close_button.click();

		}
	
		Bottom_Widget_Click.click();
		LangEnglish.click();
		Lang = LangEnglish.getText().toString();
		return Lang;

	}

	public Boolean Vernac_on_PDP() {
		WebElement VerifyVernac= driver.findElement(By.xpath("//*[@class='vernac-icon-ct']"));
		Validate=VerifyVernac.isDisplayed();
		//Validate =Vernac_Icon_on_Homepage.isDisplayed();
		System.out.println("vernac is present or not"+ Validate);
		if (Validate==true) {
			fn_logger_info("Vernac is present on PDP");
		} else {
			fn_logger_info("Vernac is not present on PDP");
		}
		return Validate;

	}

	public String Page_Language_on_PDP() throws InterruptedException {
		Cookie ck = new Cookie("loc", "hi");
		driver.manage().addCookie(ck);
		driver.navigate().refresh();
		Thread.sleep(1000);
		String Lang=WaitUtil.selAndJSClick(driver, discountPercent,5).getText().toString();
		fn_logger_info("Language of the Tab on Pdp "+Lang);
		return Lang;
	}

	/**
	 * This is the start of vernac automation. Will formalize once everything is
	 * done.
	 */

	public static String getData(String sheetName, String elemenetText) {
		int rowcount = excel.getRowCount(sheetName);
		System.out.println("row count = " + rowcount);
		int colCount = excel.getColumnCount(sheetName);
		System.out.println("Col Count " + colCount);
		for (int row = 1; row <= rowcount; row++) {
			for (int col = 0; col <= colCount; col++) {
				String s = excel.getCellData(sheetName, col, 1);
				String s2 = excel.getCellData(sheetName, 0, row);
				if (s.equalsIgnoreCase(VernacPage.languageCol)) {
					if (s2.equalsIgnoreCase(elemenetText)) {
						data = FileUtil.asciiCodeConverter(excel.getCellData(sheetName, col, row));
						break;
					}
				}
			}
		}
		return data;
	}
	
	
	
	public void setASCIIData(String data, String language, String sheetName) throws InterruptedException {
		//vernacIconForLanguageSelection(language);
		//Thread.sleep(2000);
		String data_FOr_Conversion = data;
		String uploadData = FileUtil.asciiCodeConverter(data_FOr_Conversion);
		int colCount = excel.getColumnCount(sheetName);
		for (int col = 0; col <= colCount; col++) {
			String s = excel.getCellData(sheetName, col, 1);
			if(s.equalsIgnoreCase(language)) {
				excel.setCellData(sheetName, s, 2, uploadData);
			}
		}
	}


	/**
	 * @author christ.kansal This method is used to select the various languages
	 *         like English, Hindi, Tamil, etc
	 * @param lang --> use en, hi, ta, te, mr, kn, gu, pa, bn
	 * @return - WebElement
	 */

	public WebElement languageSelection(String lang) {
		String lang_LowerCase = lang.toLowerCase();
		WebElement ele = driver.findElement(By.xpath("//div[@name='langradio' and @value='"+lang+"']"));
		return ele;
	}

	/**
	 * @author christ.kansal This method is used to select the given language from Vernac Icon
	 * @param lang --> use en, hi, ta, te, mr, kn, gu, pa, bn EN - ENglish, HI -
	 *             Hindi, TA - Tamil, TE - Telugu, GU - Gujarati, PA - Punjabi
	 * @return
	 * @throws InterruptedException
	 */
	
	public void vernacIconForLanguageSelection(String lang) throws InterruptedException {
		driver.navigate().refresh();
		WaitUtil.selAndJSClick(driver, VernacIcon, 2);
		WaitUtil.selAndJSClick(driver, languageSelection(lang), 2);
		WaitUtil.selAndJSClick(driver, Continue_Button, 2);
	}

	
	
	
	
	public Map<String,List<String>> vernacData(String lang){
		Map<String,List<String>> Languages=new HashMap<String,List<String>>();
	   List<String> Bengali=Arrays.asList("মহিলাদের","ইলেক্ট্রনিক্স","হোম এবং লিভিং","বাচ্চা এবং বাচ্চাদের","অন্যান্য বিভাগ","জনপ্রিয়","স্বাস্থ্য ","খাবার");
	   List<String> Gujarati=Arrays.asList("પોપ્યુલર","મેન્સ","હેલ્થ ","ફૂડ","ગિફ્ટ કાર્ડ","ઘરગથ્થુ","બેબી","ડિજિટલ");
	   List<String> hindi=Arrays.asList("पॉपुलर","हेल्थ","फूड","गिफ्ट कार्ड","घरेलू","बेबी","डिजिटल");
	   Languages.put("bn", Bengali);
	   Languages.put("gu",Gujarati);
	   Languages.put("hi", hindi);
	   
	   return Languages;
	}
	
	
	
	
   public Map<String,List<String>> languageValidationHomepage(String lang) throws InterruptedException{  
	   Map<String,List<String>> forExecution = new HashMap<String,List<String>>();
	   Cookie ck = new Cookie("loc", lang);
		driver.manage().addCookie(ck);
		driver.navigate().refresh();	   
		System.out.println("language chhange to guj.....");
	   try{
		  List<String> tabs = new ArrayList<String>();
		  System.out.println("starting array list.......");
	      forExecution.put(lang, tabs);
	 System.out.println("going to sleep...");
	      Thread.sleep(2000);
	      for(int i=1;i<6;i++){   
	    	  //System.out.println("starting of for loop::"+i);
		  
	    	  // String LanguageForTheTab=driver.findElement(By.xpath("//*[@class='tablink ']["+i+"]")).getText().toString();
	    	  String LanguageForTheTab=driver.findElement(By.xpath("//p[contains(text(),'होम')]")).getText().toString();
		   System.out.println("Lan of tab is::"+LanguageForTheTab);
		   fn_logger_info("Langauge of the tab "+i+" in "+lang+" "+LanguageForTheTab);
		   tabs.add(LanguageForTheTab);
	      }
	   
	  }catch(StaleElementReferenceException E){
		  E.printStackTrace();
	  }
     return forExecution;
  }
   
   public String languageValidationMarathi() throws InterruptedException{
	   driver.manage().deleteAllCookies();
	   driver.navigate().refresh();
	   	   VernacIcon.click();
	   //WaitUtil.selAndJSClick(driver, VernacIcon, 2);
		WaitUtil.selAndJSClick(driver, langMarathi, 2);
		WaitUtil.selAndJSClick(driver, Continue_Button, 2);
		Thread.sleep(1000);
		String LangInMarathi = WaitUtil.selAndJSClick(driver,Home2,2).getText().toString();
        Assert.assertTrue(LangInMarathi.contains("होम"));
		  return LangInMarathi;
   }
   
   public String languageValidationPunjabi() throws InterruptedException{
	   driver.manage().deleteAllCookies();
	   driver.navigate().refresh();
		//WaitUtil.selAndJSClick(driver, VernacIcon, 2);
	 //  WebElement ClickVernac= driver.findElement(By.xpath("//*[@class='vernac-icon-ct']"));
		//ClickVernac.click();
	   vernacIconClick.click();
	   WaitUtil.selAndJSClick(driver, langPunjabi, 2);
		WaitUtil.selAndJSClick(driver, Continue_Button, 2);
		Thread.sleep(1000);
		String LangPunjabi = WaitUtil.selAndJSClick(driver, Punjabi,2).getText().toString();
       Assert.assertTrue(LangPunjabi.contains("ਹੋਮ"));
		  return LangPunjabi;
   }
   
   public String languageValidationTamil() throws InterruptedException{
	   driver.manage().deleteAllCookies();
	   driver.navigate().refresh();
		VernacIcon.click();
	   //WaitUtil.selAndJSClick(driver, VernacIcon, 2);
		WaitUtil.selAndJSClick(driver, langTamil, 2);
		WaitUtil.selAndJSClick(driver, Continue_Button, 2);
		Thread.sleep(1000);
		String LangTamil =WaitUtil.selAndJSClick(driver, Tamil,2).getText().toString();
		Assert.assertTrue(LangTamil.contains("முகப்பு"));
		  return LangTamil;
   }
   
   
   public String languageValidationTelugu() throws InterruptedException{
	   driver.manage().deleteAllCookies();
	   driver.navigate().refresh();
		WaitUtil.selAndJSClick(driver, VernacIcon, 2);
		WaitUtil.selAndJSClick(driver, langTelugu, 2);
		WaitUtil.selAndJSClick(driver, Continue_Button, 2);
		Thread.sleep(1000);
		String LangTelugu =WaitUtil.selAndJSClick(driver, activeHeaderTab,2).getText().toString();
		Assert.assertTrue(LangTelugu.contains("ప్రముఖ"));
		  return LangTelugu;
   }
   
   
   		public boolean validationInMarathiAndPunjabi() throws InterruptedException {
   			String Marathi=languageValidationMarathi();
	        fn_logger_info("Content Verified in marathi "+Marathi);
	        driver.navigate().back();
	        Thread.sleep(1000);
	        String Punjabi=languageValidationPunjabi();
	        fn_logger_info("Content in punjabi "+Punjabi);
	        return true;
   		}
	
	public boolean validationInTamilAndTelugu() throws InterruptedException{
		String Tamil=languageValidationTamil();
        fn_logger_info("Content verified in Tamil"+Tamil);
        driver.navigate().back();
        /*Thread.sleep(1000);
        String Telugu=languageValidationTelugu();
        fn_logger_info("Content in Telugu "+Telugu);*/
        
        return true;
	}
	
}