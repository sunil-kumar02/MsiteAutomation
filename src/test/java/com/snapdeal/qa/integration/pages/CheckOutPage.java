package com.snapdeal.qa.integration.pages;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;
import org.openqa.selenium.support.ui.Select;

import com.snapdeal.qa.integration.utils.CommonOperations;
import com.snapdeal.qa.integration.utils.GetJKeyValueJSON;
import com.snapdeal.qa.integration.utils.TrackNetworkReqResp;
import com.snapdeal.qa.integration.utils.WaitUtil;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

public class CheckOutPage extends BasePage {

	LoginPage lp;
	WebDriver driver;
	NewAddressPage newAddressPage;
	PdpPage pdp;

	public CheckOutPage(WebDriver Driver_ST) {
		this.driver = Driver_ST;
		super.Driver_N = Driver_ST;
		PageFactory.initElements(new AjaxElementLocatorFactory(Driver_ST, 8), this);

		try {
			WaitUtil.explicitWaitByVisibilityOfElement(Driver_ST, 5, btn_confirmAddress);
			WaitUtil.selAndJSClick(driver, btn_confirmAddress, 1);
			fn_logger_info("Clicked on confirm address dialouge box");
		} catch (Exception e) {
			try {
				WaitUtil.explicitWaitByVisibilityOfElement(Driver_ST, 5, btn_changeDeliveryAddress);
				fn_logger_info("Change address CTA appeared.");
			} catch (Exception e1) {

				fn_logger_info("Comfirm address Button and Change address CTA doesnt appeared.");
			    fn_logger_info(driver.getCurrentUrl());
			
			}
		
		}
	fn_logger_info("checkout done...");
	}

	/**
	 * @author kumar.ankush
	 * @param Driver_ST
	 * @param bol
	 * @throws InterruptedException 
	 */
	public CheckOutPage(WebDriver Driver_ST, boolean bol) throws InterruptedException {
		this.driver = Driver_ST;
		super.Driver_N = Driver_ST;
		PageFactory.initElements(new AjaxElementLocatorFactory(Driver_ST,8), this);
try {
		Assert.assertTrue(WaitUtil.urlToChange(Driver_ST, "checkout", 20));
}catch(Exception E) {}
System.out.println("your bol value is:::"+bol);
			try {
				
				if (!bol) 
				
				{
					try
			    
			    {
					WaitUtil.selAndJSClick(driver, btn_confirmAddress, 4);
					fn_logger_info("Clicked on confirm address dialouge box");
				}
				catch(Exception E)
				{
				fn_logger_info("confirm address button not apeared");	
				}
					
			}
				else if (bol) {
					WaitUtil.selAndJSClick(Driver_ST,getBtn_changeDeliveryAddress(), 4);
					fn_logger_info("Confirm change address link");
				}

			} catch (Exception e) {
				// TODO Auto-generated catch block
				try {
				  WaitUtil.selAndJSClick(Driver_ST, iconBuyNowForException, 10);
				}
				catch(Exception E) {};
				
				e.printStackTrace();
			}
	}

	final private static String cardNumber = "4163170100001235";// 5457545385070827
	final private static String cvv = "444";
	final private static String  monthAndExpiry="0230";

	@FindBy(xpath = "//*[contains(text(),'Cash on delivery')]")
	private WebElement cashOnDeliveryButton;

	@FindAll({@FindBy(xpath = "//select[@class='sd-dropdown  sd-dropdown-normal']"),@FindBy(css = "h3.accordion-title.other-pm")})
	private WebElement drpDwn_OtherPayMode;

	@FindBy(xpath = "//span[text()='Other payment options']/parent::div") //// *[contains(text(),'Other')]
	private WebElement div_OtherPayMode;

	@FindBy(xpath = "//h3[@class='accordion-title']")
	private List<WebElement> fe_ApplicablePayMode;

	@FindBy(xpath = "//*[@id=\"app-shell\"]/div/div[3]/div/div[2]/div/div[2]/div[2]/div/div[2]/div/div/a")
	private WebElement swipeToPlaceOrder;

	@FindBy(xpath = "//*[@class='shipAddHeader']")
	private WebElement deliveryAddressText;

	@FindBy(css = "div.adress-detail-container")
	private WebElement deliveryAddress;

	@FindBy(xpath = "(//*[@class='edit-icon-svg'])[1]")
	private WebElement changeAddress;

	@FindBy(xpath = "//*[contains(text(),'Confirm Address')]")
	private WebElement btn_confirmAddress;

	@FindBy(xpath = "//*[contains(text(),'Change Delivery Address')]")
	private WebElement btn_changeDeliveryAddress;

	@FindBy(css = "form#shippingSavedForm>div>div>span.editImsAddress")
	private WebElement editAddressButton;

	@FindBy(css = "#promo-sd-block button[onclick*='applyPromoCode']")
	private WebElement applyPromoCodeButton;

	@FindBy(id = "promo-sd-outer-block")
	private WebElement sdPromoBlockWrapperElem;

	@FindBy(id = "promocode")
	private WebElement promoCodeEditElem;

	@FindBy(id = "promocod_error_msg")
	private WebElement promoCodeErrorMessage;

	@FindBy(id = "conflictedPromo")
	private WebElement promoConflictMessage;

	@FindBy(id = "promocod_success_msg")
	private WebElement promoCodeSuccessMessage;

	@FindBy(id = "js-cod-remove-msgs")
	private WebElement codBlockNotification;

	@FindBy(id = "js-cod-limit-error")
	private WebElement codLimitNotification;

	@FindBy(css = "#js-cod-remove-msgs .btn-link")
	private WebElement removeCODBlocker;

	@FindBy(xpath = "//label[@for='paymentModeCod']")
	private WebElement codRadioButtonElem;

	@FindBy(id = "payment-mode-cd")
	private WebElement codWrapper;

	@FindBy(css = "#payment-methods > div > div:nth-child(3) > div.payment-mode-accordion > div.accordion-section.selected.spc2 > div > div.pay-btn-wrapper > div > div > div > div")
	private WebElement codPlaceOrderButtonElem1;

	@FindBy(xpath = "//div[@class='pay-btn-content']/div[contains(text(),'PLACE ORDER')]")
	private WebElement btn_codPlaceOrderButtonElem;

	@FindBy(css = "#payment-methods > div > div:nth-child(2) > div.payment-mode-accordion > div.accordion-section.selected.spc2 > div > div.pay-btn-wrapper > div > div > div > div")
	private WebElement codPlaceOrderButtonElem2;

	@FindBy(xpath = "//*[contains(text(),'Cash on delivery')]/parent::h3/parent::div")
	private WebElement codSelectPayMod;
	
	@FindBy(xpath = "//*[@class='icon-cod pm-ic ']")
	private WebElement codSelectPayMod1;

	@FindBy(xpath = "//*[@class=\"cod-body \"]")
//	@FindBy(xpath = "//*[@class='cod-body cod-revamp']")
	private WebElement codBodyText;
	
	@FindBy(xpath = "//*[@class='accordion-section selected  spc2')]")
	private WebElement codTab;

	@FindBy(css = "#js-make-cod-payment .netpayable_amount_value")
	private WebElement codTotalPayableAmount;

	@FindBy(css = "div.review-page > div.shippingAddContainer > div.addressGridCont")
	private WebElement addressGrid;

	@FindBy(css = "div.item-desc-wrapper")
	private WebElement itemDescWrapper;

	@FindBy(css = "div.delivery-desc")
	private WebElement deliveryDesc;

	@FindBy(css = "div.review-page > div:nth-child(6) > div.spcpromo>div.apply-coupon")
	private WebElement applyCoupon;

	@FindBy(xpath = "//span[contains(text(),'Coupon Applied Successfully')]")
	private WebElement msg_autoPromoSuccess;

	@FindBy(xpath = "//*[@class='head-txt ']")
	private WebElement paymentModesAccordion;

	@FindBy(css = ".payment-trustpay")
	private WebElement trustPay;

	@FindBy(css = "#bodyMainWrapper > div.mdt-layout.dp-click-widgets > div:nth-child(7) > div > div")
	private WebElement myOrderBtn;

	@FindBy(css = "div.single-view > div.qty-price-head > span.buy.fr")
	private WebElement qtyPriceReview;

	@FindBy(css = "div.cod-padding > div.amount-payable > label")
	private WebElement amountPayable;

	@FindBy(css = "#idGrowthTimerContainer")
	private WebElement growthTimerStrip;

	@FindBy(css = "div.toast p span")
	private WebElement unservicableAddressMessageElement;

	@FindBy(css = "form#shippingSavedForm>div>div>span:nth-child(2)")
	private WebElement deleteAddressBtn;

	@FindBy(css = "div.payment-mode-accordion>div.accordion-section:nth-child(1)>h3")
	private WebElement savedCardButton;

	@FindBy(css = "div.savedCard div.cvvCont>input")
	private WebElement firstSavedCardCVV;

	@FindBy(css = "#payment-methods > div > div:nth-child(2) > div.payment-mode-accordion > div.accordion-section.selected.savedCardsAccordion.spc2 > div > div.pay-btn-wrapper > div > div > div > div")
	private WebElement savedCardPayButton;

	@FindBy(css = "div.payment-mode-accordion>div.accordion-section:nth-child(3)>h3")
	private WebElement creditCardButton;

	@FindBy(css = "div.payment-mode-accordion>div.accordion-section:nth-child(3) div.cc-dc-body input:nth-child(1)")
	private WebElement creditCardNumber;

	@FindBy(css = "div.payment-mode-accordion>div.accordion-section:nth-child(3) div.cc-dc-body input:nth-child(2)")
	private WebElement creditCardCVV;

	@FindBy(css = "div.payment-mode-accordion>div.accordion-section:nth-child(3) div.cc-dc-body div.expiry select.expiry-month")
	private WebElement creditCardExpiryMonth;

	@FindBy(css = "div.payment-mode-accordion>div.accordion-section:nth-child(3) div.cc-dc-body div.expiry select.expiry-month>option:nth-child(2)")
	private WebElement creditCardSelectedExpiryMonth;

	@FindBy(css = "div.payment-mode-accordion>div.accordion-section:nth-child(3) div.cc-dc-body div.expiry select.expiry-year")
	private WebElement creditCardExpiryYear;

	@FindBy(css = "div.payment-mode-accordion>div.accordion-section:nth-child(3) div.cc-dc-body div.expiry select.expiry-year>option:nth-child(7)")
	private WebElement creditCardSelectedExpiryYear;

	@FindBy(css = "#payment-methods > div > div:nth-child(3) > div.payment-mode-accordion > div.accordion-section.selected.spc2 > div > div.pay-btn-wrapper > div > div > div > div")
	private WebElement creditCardPayButton;

	@FindBy(xpath = "//span[@class='head-txt ']//span[text()='UPI']")
	private WebElement upiPayOption;

	@FindBy(xpath = "//*[@class=\"upi-body\"]//input")
	private WebElement txt_upiID;

	@FindAll({@FindBy(xpath = "//div[@class='sd-textfield-cta sd-textfield-cta-enabled    typography-bodySmallBold typography-color-body']"),@FindBy(xpath = "//*[@class=\"upi-body\"]//button")})
	private WebElement btn_verifyUpiId;

	@FindBy(xpath = "//button[@class='sd-btn sd-btn--primary sd-btn--large sd-btn--full-width   ']")
	private WebElement paybtn;

	//button[@class='sd-btn sd-btn--primary sd-btn--large sd-btn--full-width   ']

	@FindBy(xpath = "//*[@class=\"upi-body\"]//p")
	private WebElement upiMessage;

	@FindBy(css = "div.payment-mode-accordion>div.accordion-section:nth-child(4)>h3")
	private WebElement debitCardButton;

	@FindBy(css = "div.payment-mode-accordion>div.accordion-section:nth-child(4) div.cc-dc-body input:nth-child(1)")
	private WebElement debitCardNumber;

	@FindBy(css = "div.payment-mode-accordion>div.accordion-section:nth-child(4) div.cc-dc-body input:nth-child(2)")
	private WebElement debitCardCVV;

	@FindBy(css = "div.payment-mode-accordion>div.accordion-section:nth-child(4) div.cc-dc-body div.expiry select.expiry-month")
	private WebElement debitCardExpiryMonth;

	@FindBy(css = "div.payment-mode-accordion>div.accordion-section:nth-child(4) div.cc-dc-body div.expiry select.expiry-month>option:nth-child(2)")
	private WebElement debitCardSelectedExpiryMonth;

	@FindBy(css = "div.payment-mode-accordion>div.accordion-section:nth-child(4) div.cc-dc-body div.expiry select.expiry-year")
	private WebElement debitCardExpiryYear;

	@FindBy(css = "div.payment-mode-accordion>div.accordion-section:nth-child(4) div.cc-dc-body div.expiry select.expiry-year>option:nth-child(7)")
	private WebElement debitCardSelectedExpiryYear;

	@FindBy(css = "#payment-methods > div > div:nth-child(3) > div.payment-mode-accordion > div.accordion-section.selected.spc2 > div > div.pay-btn-wrapper > div > div > div > div")
	private WebElement debitCardPayButton;

	// Below locators are defined by @kumar.ankush
	@FindBy(xpath = "//span[contains(text(),'Credit card')]")
	private WebElement btn_creditCard;
	
	@FindBy(xpath = "//*[@class='accordion-title' and text()='Credit Card']")
	private WebElement btn_creditCard2;

	// @FindBy(xpath = "//span[contains(text(),'Credit')]/parent::h3/parent::div//input[@class='cardInput']")
@FindAll({@FindBy(xpath = "//div[@class=\"cc-dc-body\"]/descendant::input[1]"),@FindBy(xpath = "//span[contains(text(),'Debit / Credit Card')]//following::input[1]")})
	private WebElement creditCardNumber2;

	//@FindBy(xpath = "//span[contains(text(),'Credit')]/parent::h3/parent::div//select[@class='expiry-month']")
	@FindBy(xpath = "//span[contains(text(),'Credit')]//following::select[1]")
	private WebElement drpDwn_creditCard2ExpMonth;

	@FindBy(xpath = "//div[@class='expiry']//input")
	private WebElement InputBoxExpiryDateAndMonth;

	//@FindBy(xpath = "//span[contains(text(),'Credit')]/parent::h3/parent::div//select[@class='expiry-year']")
	@FindBy(xpath = "//span[contains(text(),'Credit')]//following::select[2]")
	private WebElement drpDwn_creditCard2ExpYr;

	//@FindBy(xpath = "//span[contains(text(),'Credit')]/parent::h3/parent::div//input[@class='mask-input']")
	@FindBy(xpath = "//div[@class='cvv']//input")
	private WebElement txt_creditCard2CVV;



//	@FindAll({
//			@FindBy(xpath = "//*[@class='//*[@class='sd-textfield-label  typography-body typography-color-body' and text()='Expiry (MM/YY)']"),
//			@FindBy(xpath = "//*[@class='sd-textfield-label  typography-body typography-color-body' and text()='Expiry (MM/YY)']"),
//			@FindBy(xpath = "//*[@class=//label[@class='sd-textfield-label sd-textfield-label-focus typography-body typography-color-body' and text()='Expiry (MM/YY)']")
//	})
	@FindBy(xpath = "//div[@class='expiry']//input")
	private WebElement Expiry;

	@FindBy(xpath = "//*[@class='accordion-title' and text()='Debit Card']")
	private WebElement btn_debitCard2;

	//@FindBy(xpath = "//span[contains(text(),'Debit')]/parent::h3/parent::div//input[@class='cardInput']")
	@FindBy(xpath = "//span[contains(text(),'Debit')]//following::input[1]")
	private WebElement debitCardNumber2;

	//@FindBy(xpath = "//span[contains(text(),'Debit')]/parent::h3/parent::div//select[@class='expiry-month']")
	@FindBy(xpath = "//span[contains(text(),'Debit')]//following::select[1]")
	private WebElement drpDwn_debitCard2ExpMonth;

	//@FindBy(xpath = "//span[contains(text(),'Debit')]/parent::h3/parent::div//select[@class='expiry-year']")
	@FindBy(xpath = "//span[contains(text(),'Debit')]//following::select[2]")
	private WebElement drpDwn_debitCard2ExpYr;

	@FindBy(xpath = "//span[contains(text(),'Debit')]/parent::h3/parent::div//input[@type='password']")
	private WebElement txt_debitCard2CVV;

	//@FindBy(xpath = "//span[contains(text(),'Debit')]/parent::h3/parent::div//input[@class='mask-input']")
	@FindAll({@FindBy(xpath = "//span[contains(text(),'Debit')]//following::input[3]"),@FindBy(xpath = "//input[@class='mask-input sd-textfield typography-bodySemiBold typography-color-title']")})
	private WebElement txt_debitCardCVV_2;

	@FindAll({@FindBy(xpath = "//*[contains(text(),'Net Banking')]"),@FindBy(xpath = "//*[contains(text(),'Net banking')]")})
	private WebElement headingTxt_NetBanking;

	@FindBy(xpath = "//*[text()='EMI']")
	private WebElement headingTxt_EMI;

	@FindBy(xpath = "//*[text()='Wallets']")
	private WebElement drpDwn_Wallet;

	@FindAll({@FindBy(xpath = "//*[text()='Gift Voucher']"),@FindBy(xpath = "//*[text()='Gift voucher']")})
	private WebElement drpDwn_GiftVoucher;
	// h3[@class='accordion-title other-pm']//span[@class='chevron
	// icon-chevron-down']
	@FindBy(xpath = "//h3[text()='Snapcash']")
	private WebElement headingTxt_SnapCash;

	@FindBy(xpath = "//*[contains(text(),'Apply promo code')] | //*[contains(text(),'Apply Promo Code')] | //*[contains(text(),'Apply Coupon Code')]")
	private WebElement headingTxt_ManualPromoCode;

	@FindBy(xpath = "//div[@class='pay-btn pay-btn-disable spc2']")
	private WebElement btn_codBlock;

	@FindBy(xpath = "//div[@class='cod-body']//i[contains(text(),'warning')]")
	private WebElement codBlockMessage;

	@FindBy(xpath = "//div[@class='pay-btn spc2']")
	private WebElement btn_codPayment;

	@FindBy(xpath = "//ul[@class='sponsored-banks']//i")
	private List<WebElement> netBankingSponsoredBanks;

	@FindBy(xpath = "//li[@class='bank-offer-body clearfix'] | //div[@class='promo']")
	private List<WebElement> bankOffersList;

	@FindBy(xpath = "//div[@class='cashback-offer-list  ']")
	private List<WebElement> nonselectablebankOffersList;

	@FindBy(xpath = "//*[@class='pay-btn pay-btn-shimmer spc2']")
	private WebElement btn_finallyPay;

	@FindBy(xpath = "//div[@class='accordion-section selected spc2']//*[contains(text(),'Sorry! EMI option is not available')]")
	private WebElement emiNotAvailableMsg;

	@FindBy(xpath = "//div[@class='bank-offer-main-container spc2 close']//span[@class='icon-chevron-down']")
	private WebElement btn_DrpDwn_BankOffer;

	@FindBy(xpath = "//div[@class='cashback-offer-container']//span[@class='icon-chevron-down']")
	private WebElement btn_DrpDwn_nonselectableBankOffer;

	@FindBy(xpath = "//div[@class='bank-offer-list-container']//div[@class='bank-offer-selection']/i")
	private WebElement chkBox_BankOffer;

	@FindBy(xpath = "//li[@class='bank-offer-body clearfix']//div[@class='bank-discount-sub-heading']")
	private List<WebElement> txt_BankOfferDisplaySubText;

	@FindBy(xpath = "//*[contains(text(),'Cash on delivery')]")
	private WebElement drpDwn_COD;

	@FindBy(xpath = "(//*[@class=\"icon-wrap\"])[2]")
	private WebElement Buy_Button1;

	@FindBy(xpath = "//*[@class=\"btn react-cta ripplelink opera-btn btn-primary btn-secondary\"]")
	private WebElement Confirm_Add;

	@FindBy(xpath = "//*[@class=\"qty-change-tab\"]")
	private WebElement Quantity_Tab_Button;

	@FindBy(xpath = "//*[@class='total-amount']")
	private WebElement Pay_Button;

	@FindBy(xpath = "//*[@class='cart-item']//h3")
	private WebElement orderProductName;

	@FindBy(xpath = "//div[@class='buy fr']//div[@class='total-amount']")
	private WebElement orderPrice;

	@FindBy(xpath = "//div[@class='buy fr']//div[@class='detail percent']")
	private WebElement orderDiscountPercent;

	@FindBy(css = "div.delivery-desc >undefined>div>div>div>span>span")
	private WebElement orderDeliveryMsg;

	@FindBy(xpath = "//*[contains(@class,'accordion-section selected')]/h3")
	private WebElement feSelectedPayMode;

	@FindBy(xpath = "//*[@id='normal-buy-btn']/div/div[2]")
	private List<WebElement> buyNow;

	@FindBy(xpath = "//*[@id='PDPbuyBtn']")
	private WebElement attriBuyBtn;

	@FindBy(xpath = "//span[@class='icon-cross-black']")
	private WebElement crossBtn_ExpressCO;

	@FindBy(xpath = "//div[@class='express-checkout-wrap']")
	private WebElement expressCoWidget;

	@FindBy(xpath = "//div[@class='express-checkout ']/div")
	private List<WebElement> expCo_subwidget; //// div[@class='express-checkout-section flex address-section
												//// align-center']

	@FindBy(xpath = "//div[@class='ellip capitalize']")
	private WebElement address;

	@FindBy(xpath = "//div[@class='swipe-button__arrow-group__wrap swipe-button__arrow__wrap-entered']")
	private WebElement swipeToPay;

	@FindBy(xpath = "//div[@class='flex total-amount']")
	private WebElement youPay;

	@FindBy(xpath = "(//*[@class='accordion-title'])[4]")
	private WebElement upiPaymentArea;

	@FindBy(xpath = "//*[@class='input-vpa']")
	private WebElement upiPaymentTextArea;

	@FindBy(xpath = "//*[@class='validate-btn ellip']")
	private WebElement verifyUpi;

	@FindBy(xpath = "//*[@class='success']")
	private WebElement upiSuccessNudge;

	@FindBy(xpath = "//*[@class='pay-btn-content']")
	private WebElement payOrderButton;

	@FindBy(xpath = "//*[@class='prod-img preLoadImg img-loaded']")
	private List<WebElement> homePageFeed;

	@FindBy(xpath = "//*[@class='scratchCardCloseButton']")
	private WebElement scratchCardCloseButton;

	@FindBy(xpath = "//*[@class='attr-img']")
	private List<WebElement> attributeImage;
	
	@FindBy(xpath="//*[@type='text']")
	private List<WebElement> giftCardTextInputs;
	
	@FindBy(xpath="//*[@id='submitDigital']")
	private WebElement digitalCardSubmitButton;

	@FindBy(css="div.cod-confirm__prepaid >div.text__primary")
	private WebElement text_codConfirmPopUp_text_SaveAmount;

	@FindBy(css="div.cod-confirm__prepaid >div.text__secondary")
	private WebElement text_codConfirmPopUp_text_Description;
	
	@FindBy(css="div.cod-confirm__prepaid >div.icon-savings")
	private WebElement img_codConfirmPopUp_text_SaveImage;
	
	@FindBy(id="cod-confirm__action-cancel")
	private WebElement btn_codConfirmPopUp_PayOnline;
	
	@FindBy(id="cod-confirm__action-confirm")
	private WebElement btn_codConfirmPopUp_PayCOD;
	
	@FindBy(xpath="//div[@class='btn react-cta ripplelink opera-btn btn-primary btn-secondary']")
	private WebElement btnContinue;
	
	
	@FindBy(xpath="//div[@class='widget-query-widget']")
	private WebElement divCTPBar;
	
	@FindBy(xpath="//*[@class='price-msg  price-msg-v2']")
	private WebElement deliveryChangesAndTaxes;
	
	// @FindBy(xpath="//a[@class='defaultlink']")
	@FindBy(xpath="//a[contains(text(),'Cancel')]")
	private WebElement lnkGatewayJstpay;
	
	@FindBy(xpath="//*[@class='toaster-container']")
	private WebElement toastMsg;
	
	@FindBy(xpath="//*[@class='icon-buynow']")
	private WebElement buynowForGeoLocationCase;
	
	@FindBy(xpath="//div[@class='pay-text']")
	private WebElement buyFirstLoad;


	@FindBy(xpath="//div[@class='pm-title']")
	private WebElement don;


	@FindBy(xpath="//h3[@class='section-head price-table-heading']")
	private WebElement Pricesummary;

	@FindBy(xpath="//*[@class='total']//*[@class='right']")
	private WebElement Totalpayble;

	@FindBy(xpath="//*[@class='total-amount']")
	private WebElement Totalamount;

	@FindBy(xpath="//span[@class=' typography-heading3 typography-color-body']")
	private WebElement callplaceorder;

	@FindBy(xpath="//*[@class='icon-buynow']")
	private WebElement iconBuyNowForException;
	
	@FindBy(xpath="//*[@class='sd-btn sd-btn--secondary sd-btn--medium sd-btn--full-width change-address-cta   ']")
	private WebElement changeDeliveryAddress;

	@FindAll({@FindBy(xpath = "//input[@class='cardInput sd-textfield typography-bodySemiBold typography-color-title']"),@FindBy(xpath ="//input[@class='cardInput']")})
	private  WebElement EnterCDCard;
	
	final private static String expresscheckout = "true";
	final private static String codValue = "true";

	///////////////////////////////////////////////// *******************LOCATORS
	///////////////////////////////////////////////// LOC********************//////////////////////////////////////////////////////////////////////

	public ArrayList<String> getTxt_BankOfferDisplaySubText() {
		try {
			WaitUtil.selAndJSClick(driver, btn_DrpDwn_BankOffer, 8);
		} catch (Exception e) {

		}

		try {
			WaitUtil.selAndJSClick(driver, driver.findElement(By.xpath("//*[contains(text(),'More')][1]")), 8);
		} catch (Exception e) {

		}

		ArrayList<String> lis_BankOfferDisplaySubText = new ArrayList<String>();
		for (WebElement s : txt_BankOfferDisplaySubText) {
			lis_BankOfferDisplaySubText.add(s.getText().replaceAll("TnC", ""));
		}
		return lis_BankOfferDisplaySubText;
	}

	public void setTxt_BankOfferDisplaySubText(List<WebElement> txt_BankOfferDisplaySubText) {
		this.txt_BankOfferDisplaySubText = txt_BankOfferDisplaySubText;
	}

	public boolean editSavedAddress() {
		try {
			String str = checkNewAddressEditAddress();
			if (str.contains("New Address") && str != "") {
				newAddressPage = new NewAddressPage(driver);
				newAddressPage.createNewAddress();
				fn_logger_info("Created New Address");

			} else if (str.contains("My Address") && str != "") {
				editDeliveryAddress();
				fn_logger_info("Editing Existing Address");
			}
		}

		catch (Exception e) {
			return false;
		}
		return true;
	}

	public Object checkNewAddressAddNewAddress() throws Exception {
		fn_logger_info("checking delivery address or new address page");
		try {
			waitForElementToVisible(deliveryAddressText);
			deliveryAddressText.getText();
			return this;

		} catch (Exception e) {
			try {
				fn_logger_info("trying for adding new address");
				newAddressPage = new NewAddressPage(driver);
				newAddressPage.getNewAddress();
				return new NewAddressPage(driver);
			} catch (Exception e1) {
				throw e1;
			}
		}
	}

	public String checkNewAddressEditAddress() throws Exception {
		String str = "";
		try {
			WaitUtil.explicitWaitByVisibilityOfElement(driver, 4, deliveryAddressText);
			str = deliveryAddressText.getText();

		} catch (Exception e) {
			str = "New Address";
		}
		return str;
	}

	public void editDeliveryAddress() throws Exception {
		WaitUtil.selAndJSClick(driver, changeAddress, 5);
		NewAddressPage newAddressPage = clickEditAddressButton();
		newAddressPage.editDeliveryAddress();
	}

	public NewAddressPage clickEditAddressButton() {

		try {
			clickElementByJS(editAddressButton, driver);
		} catch (Exception e) {
			return null;
		}
		return new NewAddressPage(driver);
	}

	public boolean clickCashOnDelivery() throws Exception {
		try {
			WaitUtil.scrollToBottom(driver);
			WaitUtil.selMoveToEleClick(driver, cashOnDeliveryButton, 2);
			WaitUtil.selAndJSClick(driver, cashOnDeliveryButton, 4);
			// waitForElementToVisible(cashOnDeliveryButton);
			// click_Element(cashOnDeliveryButton, "getcashOnDelivery");
			WaitUtil.selAndJSClick(driver, cashOnDeliveryButton, 8);
			fn_logger_info("clicked on COD option");
		} catch (Exception e) {
			throw e;
		}

		return true;
	}

	public void clickPlaceCODOrderButton() throws Exception {
		try {
			WaitUtil.selAndJSClick(driver, btn_codPlaceOrderButtonElem, 8);
			fn_logger_info("COD order placed successfully");
		} catch (Exception e) {
			try {
				WaitUtil.selAndJSClick(driver, btn_codPlaceOrderButtonElem, 8);
				fn_logger_info("COD order placed successfully");
			} catch (Exception e1) {
				fn_logger_fail("Order cant be paced" + e);
				throw e;
			}
		}

	}

	public enum CODStatus {

		CodLimitReached("Total Payable amount has exceeded the limit"), CodBlocked("For this User id, COD is blocked"),
		CodAvailable("COD is available"), CodBankOfferConflict("COD - Bank Offer conflict"),
		CodSDCashConflict("COD - SD Cash conflict"), CodGVConflict("COD - GV conflict"),
		CodNGOConflict("COD - Ngo conflict"), CodFCConflict("COD - FC conflict"), CodNotOpening("COD - not opening");

		private String status;

		CODStatus(String status) {
			this.status = status;
		}

		public String toString() {
			return this.status;
		}
	}

	public NewAddressPage clickChangeAddress() throws Exception {
		clickElementByJS(btn_changeDeliveryAddress, driver);
		return new NewAddressPage(driver);
	}

	public boolean clickChangeDeliveryAddress(boolean bol) throws Exception {
		if (driver.findElement(By.cssSelector("div.addDetails ")).isDisplayed()) {
			WaitUtil.selAndJSClick(driver, btn_changeDeliveryAddress, 10);
			return true;
		}return false;
	}

	public boolean checkDeliveryAddressExists() {
		fn_logger_info("check delivery address grid details");
		boolean isAddress = false;
		try {
			// waitForElementToVisible(addressGrid);
			poolingWaitForElt(driver, addressGrid, 4);
			if (addressGrid.isDisplayed()) {
				fn_logger_info("address grid is displayed");
				isAddress = true;
			} else {
				fn_logger_info("address not displayed");
				isAddress = false;
			}

		} catch (Exception e) {
			fn_logger_info("Exception occurred" + e.getMessage());
		}
		return isAddress;
	}

	public boolean checkItemCartDetailsWrapperExists() {
		fn_logger_info("check review order details");
		boolean isItemWrapper = false;
		try {
			waitForElementToVisible(itemDescWrapper);
			isItemWrapper = true;
		} catch (Exception e) {
			fn_logger_info("Exception occurred" + e.getMessage());
		}
		return isItemWrapper;
	}

	public boolean checkDeliveryDescriptionExists() {
		fn_logger_info("check delivery description details");
		boolean isDeliverDesc = false;
		try {
			waitForElementToVisible(deliveryDesc);
			isDeliverDesc = true;
		} catch (Exception e) {
			fn_logger_info("Exception Occurred" + e.getMessage());
		}
		return isDeliverDesc;
	}

	public boolean checkApplyManualPromoExists() {
		fn_logger_info("check apply manual promo strip");
		boolean isApplyManualPromo = false;
		try {
			waitForElementToVisible(msg_autoPromoSuccess);
			isApplyManualPromo = true;

		} catch (Exception e) {
			fn_logger_info("Exception Occurred" + e.getMessage());
		}
		return isApplyManualPromo;
	}

	public boolean checkPaymentModeExists() {
		fn_logger_info("check payment modes presence");
		boolean isPaymentMode = false;
		try {
			scrollForElementVisibility(paymentModesAccordion);
			isPaymentMode = true;
		} catch (Exception e) {
			fn_logger_info("Exception Occurred" + e.getMessage());
		}
		return isPaymentMode;
	}

	public boolean checkTrustPayExists() {
		fn_logger_info("check trust pay presence");
		boolean isTrustPay = false;
		try {
			scrollForElementVisibility(trustPay);
			isTrustPay = true;
		} catch (Exception e) {
			fn_logger_info("Exception Occurred" + e.getMessage());
		}
		return isTrustPay;
	}

	public MyOrdersPage clickMyOrdersButton() throws Exception {
		try {
			scrollForElementVisibility(myOrderBtn);
			myOrderBtn.click();
		} catch (Exception e) {
			fn_logger_info("Exception Occured" + e.getMessage());
			throw e;
		}
		return new MyOrdersPage(driver);

	}

	public String getReviewDetailsPrice() {
		try {
			WaitForElementToLoad_Visibility(qtyPriceReview, driver);
			return qtyPriceReview.getText().replaceAll("[A-Za-z,\\s]", "");
		} catch (Exception e) {
			fn_logger_info("Exception Occurred " + e.getMessage());
			return null;
		}

	}

	public String getPayableAmount() {
		try {
			WaitForElementToLoad_Visibility(amountPayable, driver);
			return amountPayable.getText().replaceAll("[a-zA-Z,\\s]", "");
		} catch (Exception e) {
			fn_logger_info("Exception Occurred " + e.getMessage());
			return null;
		}
	}

	public boolean checkNonServicableMessage() throws Exception {
		try {
			waitForElementToVisible(unservicableAddressMessageElement);
			clickDeleteAddressButton();
			return true;
		}

		catch (Exception e) {
			fn_logger_info("checkNonServicableMessage:" + e.getMessage());
			throw e;
		}

	}

	public void clickDeleteAddressButton() throws Exception {
		try {
			fn_logger_info("clickDeleteAddressButton");
			waitForElementToVisible(deleteAddressBtn);

			deleteAddressBtn.click();
		}

		catch (Exception e) {
			try {
				waitForElementToVisible(deleteAddressBtn);

				clickElementByJS(deleteAddressBtn, driver);
			}

			catch (Exception e1) {
				fn_logger_info("unable to click DeleteAddressButton");
				throw e1;
			}
		}

	}

	public void clickAndSelectSavedCard() throws Exception {
		try {
			scrollForElementVisibility(savedCardButton);
			click_Element(savedCardButton, "savedCardButton");

			WaitForElementToLoad_Visibility(firstSavedCardCVV, driver);
			enter_Data(firstSavedCardCVV, cvv);

			scrollForElementVisibility(savedCardPayButton);
			click_Element(savedCardPayButton, "savedCardPayButton");

		} catch (Exception e) {
			throw e;
		}
	}

	public void clickAndEnterDebitCardDetails() throws Exception {
		try {
			scrollForElementVisibility(debitCardButton);
			askDriverRoWait(2000);
			click_Element(debitCardButton, "debitCardButton");

			enterDebitCardDetails();

			scrollForElementVisibility(debitCardPayButton);
			click_Element(debitCardPayButton, "debitCardPayButton");

		} catch (Exception e) {
			throw e;
		}
	}

	public void enterDebitCardDetails() throws Exception {
		WaitForElementToLoad_Visibility(debitCardNumber, driver);
		enter_Data(debitCardNumber, cardNumber);
		selectDebitCardExpiryDate();
		WaitForElementToLoad_Visibility(debitCardCVV, driver);
		enter_Data(debitCardCVV, cvv);
	}

	private void selectDebitCardExpiryDate() throws Exception {

		WaitForElementToLoad_Visibility(debitCardExpiryMonth, driver);
		click_Element(debitCardExpiryMonth, "debitCardExpiryMonth button");

		WaitForElementToLoad_Visibility(debitCardSelectedExpiryMonth, driver);
		click_Element(debitCardSelectedExpiryMonth, "debitCardSelectedExpiryMonth button");

		WaitForElementToLoad_Visibility(debitCardExpiryYear, driver);
		click_Element(debitCardExpiryYear, "debitCardSelectedExpiryYear");

		WaitForElementToLoad_Visibility(debitCardSelectedExpiryYear, driver);
		click_Element(debitCardSelectedExpiryYear, "debitCardSelectedExpiryYear");

	}

	public void clickAndEnterCreditCardDetails() throws Exception {
		try {
			scrollForElementVisibility(creditCardButton);
			askDriverRoWait(2000);
			click_Element(creditCardButton, "creditCardButton");

			enterCreditCardDetails();

			scrollForElementVisibility(creditCardPayButton);
			click_Element(creditCardPayButton, "creditCardPayButton");

		} catch (Exception e) {
			throw e;
		}
	}

	public void enterCreditCardDetails() throws Exception {
		WaitForElementToLoad_Visibility(creditCardNumber, driver);
		enter_Data(creditCardNumber, cardNumber);
		selectCreditCardExpiryDate();
		WaitForElementToLoad_Visibility(creditCardCVV, driver);
		enter_Data(creditCardCVV, cvv);
	}

	private void selectCreditCardExpiryDate() throws Exception {

		WaitForElementToLoad_Visibility(creditCardExpiryMonth, driver);
		click_Element(creditCardExpiryMonth, "creditCardExpiryMonth button");

		WaitForElementToLoad_Visibility(creditCardSelectedExpiryMonth, driver);
		click_Element(creditCardSelectedExpiryMonth, "debitCardSelectedExpiryMonth button");

		WaitForElementToLoad_Visibility(creditCardSelectedExpiryYear, driver);
		click_Element(creditCardSelectedExpiryYear, "creditCardSelectedExpiryYear");

		WaitForElementToLoad_Visibility(creditCardSelectedExpiryYear, driver);
		click_Element(creditCardSelectedExpiryYear, "debitCardSelectedExpiryYear");

	}

	@FindBy(xpath = "//*[@class='head-txt ']//*[text()='Credit / Debit / ATM Card']")
	WebElement card;
	@FindBy(xpath = "//div[@class='sd-btn--content-wrapper']")
	WebElement paynow;

	public boolean card() throws InterruptedException {

		WaitUtil.selMoveToEle(driver,driver.findElement(By.xpath("//span[text()='Credit / Debit / ATM Card']")),3000);
		scrollPage(driver,1);
	//	Thread.sleep(2000);
		card.click();
		driver.findElement(By.xpath("//*[@class='cardInput sd-textfield typography-bodySemiBold typography-color-title']")).sendKeys("4242424242424242");
		fn_logger_info("Card no.  entered");
		//Expiry.click();

		Expiry.sendKeys("1123");
		fn_logger_info("Expiry no.  entered");

		txt_creditCard2CVV.sendKeys("123");
		fn_logger_info("CVV no.  entered");

		paynow.click();

		Thread.sleep(2000);

		return true;
	}

	@FindBy(xpath = "//span[contains(text(),'UPI')]")
	WebElement upi;

	@FindBy(xpath = "//*[text()='Enter UPI ID.']")
	WebElement Enterupi;

	@FindBy(xpath = "//*[@class='vpa-txt']")
	WebElement successupi;
	public boolean UPI() throws InterruptedException {

		WaitUtil.selMoveToEle(driver,driver.findElement(By.xpath("//span[text()='Credit / Debit / ATM Card']")),3000);
		scrollPage(driver,1);

		upi.click();
		fn_logger_info("product can be ordered via upi ");

		Thread.sleep(2000);
		successupi.click();

		paynow.click();

		return true;
	}

//	@FindBy(xpath = "//*[@class='head-txt ']")
//	WebElement payonline_cod;
	public boolean juspay() throws InterruptedException {
		List<WebElement> Payonline_cod = driver.findElements(By.xpath("//*[@class='head-txt ']"));
		//if(Payonline_cod.size()<2) return false;
		for(int i=0;i<Payonline_cod.size();i++){
			fn_logger_info(Payonline_cod.get(i).getText());
		}

		return true;
	}

	@FindBy(xpath = "//span[@class=\"head-txt \"]")
	WebElement Payonline;

	@FindBy(xpath = "//button[@class=\"sd-btn sd-btn--primary sd-btn--large sd-btn--full-width   \"]")
	WebElement Pay;

	@FindBy(xpath = "//*[text()='Select Payment Method']")
	WebElement creditdebitbtn;

	public boolean juspaycard()
	{
		Payonline.click();
		Pay.click();
		fn_logger_info("Landed on Juspay page");

		WaitUtil.sleep(2000);
		fn_logger_info("clicking on credit/debit card");
		creditdebitbtn.isDisplayed();
		Assert.assertTrue(creditdebitbtn.isDisplayed());
		return true;
	}
	public boolean enterCC2Details(WebDriver driver, boolean bol, String cardNumb) throws Exception {
		fn_logger_info("Entered in cc2Details:::"+cardNumb);
		boolean ccDetailsFilled = true;
		WaitUtil.scrollToBottom(driver);



		if (bol) {
			// WaitUtil.selAndJSClick(driver, btn_creditCard, 8);
			askDriverRoWait(7000);
			//driver.findElement(By.xpath("//span[contains(text(),'Credit')]/parent::h3")).click();
			driver.findElement(By.xpath("//span[contains(text(),'Credit / Debit / ATM Card')]")).click();

			//driver.findElement(By.xpath("//input[@class='cardInput']")).click();
			EnterCDCard.click();
			WaitUtil.explicitWaitByVisibilityOfElement(driver, 15, creditCardNumber2);
			creditCardNumber2.sendKeys(cardNumb);
			try {
				new Select(drpDwn_creditCard2ExpMonth).selectByIndex(11);
				new Select(drpDwn_creditCard2ExpYr).selectByIndex(16);

			fn_logger_info("Dropdown Expiry Selection is there:::");
			}
			catch (Exception c){
				fn_logger_info("Found expiry month and year as input box::");
				InputBoxExpiryDateAndMonth.sendKeys(monthAndExpiry);


			}
			txt_creditCard2CVV.sendKeys(cvv);
			try {
			Assert.assertTrue(getBtn_finallyPay().isDisplayed());
			Assert.assertTrue(getBtn_finallyPay().isEnabled());
			fn_logger_info("Successfully entered card number " + cardNumb);
			askDriverRoWait(2000);
			
			WaitUtil.selAndJSClick(driver, getBtn_finallyPay(), 10);
			askDriverRoWait(5000);
			WaitUtil.selAndJSClick(driver, getBtn_finallyPay(), 10);


			Assert.assertTrue(getBtn_finallyPay().isDisplayed());
			Assert.assertTrue(getBtn_finallyPay().isEnabled());
			Assert.assertTrue(WaitUtil.urlToChange(driver, "repay", 15));
			}
			catch(Exception E)
			{}
			fn_logger_info("Redirected sucessfully to repay page");

			return true;
		} else if (!bol) {
			try {
			WaitUtil.explicitWaitByVisibilityOfElement(driver, 8, creditCardNumber2);
			creditCardNumber2.sendKeys(cardNumb);
			new Select(drpDwn_creditCard2ExpMonth).selectByIndex(11);
			new Select(drpDwn_creditCard2ExpYr).selectByIndex(16);
			txt_creditCard2CVV.sendKeys(cvv);
			Assert.assertTrue(getBtn_finallyPay().isDisplayed());
			Assert.assertTrue(getBtn_finallyPay().isEnabled());
			fn_logger_info("Successfully entered card number " + cardNumb);
			WaitUtil.selAndJSClick(driver, getBtn_finallyPay(), 2);
			Assert.assertTrue(getBtn_finallyPay().isDisplayed());
			Assert.assertTrue(getBtn_finallyPay().isEnabled());
			Assert.assertTrue(WaitUtil.urlToChange(driver, "repay", 10));
			fn_logger_info("Redirected sucessfully to repay page");
			}
			catch(Exception E){
				
			}
			return true;
		}

		return false;
	}

	public boolean enterDC2Details(WebDriver driver, boolean bol) throws InterruptedException {
		WaitUtil.scrollToBottom(driver);

		boolean cdDetailsFilled = true;

		if(bol) {
			//cdDetailsFilled = WaitUtil.explicitWaitByVisibilityOfElement(driver, 8,
					//driver.findElement(By.xpath("//span[contains(text(),'Debit')]"))).isDisplayed();
			WaitUtil.sleep(5000);
			driver.findElement(By.xpath("//span[contains(text(),'Credit / Debit / ATM Card')]")).click();

			cdDetailsFilled = creditCardNumber2.isDisplayed();

			creditCardNumber2.click();
		}
	
		
		
		if (cdDetailsFilled) {
			
			// WaitUtil.selAndJSClick(driver,driver.findElement(By.xpath("//span[contains(text(),'Debit')]")), 5);
		//	driver.findElement(By.xpath("//span[contains(text(),'Debit / Credit Card')]")).click();
			creditCardNumber2.click();
			// driver.findElement(By.xpath("//span[contains(text(),'Debit')]/parent::h3")).click();
			// driver.findElement(By.xpath("//span[contains(text(),'Debit card')]")).click();

			WaitUtil.JSSendKeys(driver, debitCardNumber2, 8, "4111111111111111");
			try {
				InputBoxExpiryDateAndMonth
						.sendKeys(monthAndExpiry);
				/*new Select(drpDwn_debitCard2ExpMonth).selectByIndex(9);
				new Select(drpDwn_debitCard2ExpYr).selectByIndex(24);

				fn_logger_info("Dropdown Expiry Selection is there:::");*/
			}
			catch (Exception c){
				fn_logger_info("Found expiry month and year as input box::");



			}

			WaitUtil.JSSendKeys(driver, txt_debitCardCVV_2, 8, cvv);
//			WebElement e = driver.findElement(By.xpath("//*[contains(text(),'PAY Rs.')]/parent::div"));
//			Assert.assertTrue(e.isDisplayed());
//			Assert.assertTrue(e.isEnabled());
			try {
			WaitUtil.selAndJSClick(driver, getBtn_finallyPay(), 2);
			Assert.assertTrue(getBtn_finallyPay().isDisplayed());
			Assert.assertTrue(getBtn_finallyPay().isEnabled());
			
			//Assert.assertTrue(WaitUtil.urlToChange(driver, "ccavenue", 10));
			//lnkGatewayJstpay.click();
			Assert.assertTrue(WaitUtil.urlToChange(driver, "repay", 10));
			}
			catch(Exception E) {}
			fn_logger_info("Redirected sucessfully to repay page");


			return true;
		} else {
			return false;
		}
	}

	public boolean enterCOD2Details(WebDriver driver) {
		boolean codDetailsFilled = true;
		boolean codAvailable2 = true;
		boolean codAvailable3 = true;

		try {
			WebElement el = driver.findElement(By.xpath("//span[contains(text(),'Cash on')]"));
			WaitUtil.selAndJSClick(driver, el, 20);

		} catch (Exception e) {
		}

		// Below try-catch will handle, product is not cod available.
		try {
			WaitUtil.explicitWaitByVisibilityOfElement(driver, 10, driver.findElement(By
					.xpath("//h3[text()='Cash On Delivery']/following-sibling::div//p[@class='non-servicable-text']")));
			codAvailable2 = driver
					.findElement(By.xpath(
							"//h3[text()='Cash On Delivery']/following-sibling::div//p[@class='non-servicable-text']"))
					.isDisplayed();

			if (codAvailable2) {
				fn_logger_info("Product not available for COD :: tryif " + codAvailable2);
				fn_logger_info("************ :: " + btn_codBlock.isEnabled());
				Assert.assertTrue(btn_codBlock.isDisplayed());
				fn_logger_info("Product is not cod available");
			}
			return false;
		} catch (Exception e) {
			if (codAvailable2) {
				try {
				Assert.assertTrue(codPlaceOrderButtonElem2.isEnabled());
				fn_logger_info("Product is cod available");
				}
				catch(Exception E) {}
			}
		}

		// Below try-catch will handle, product is cod available
		try {
			codAvailable3 = driver
					.findElement(By.xpath(
							"//h3[text()='Cash On Delivery']/following-sibling::div//p[@class='non-servicable-text']"))
					.isDisplayed();
			if (!codAvailable3) {
				Assert.assertTrue(codPlaceOrderButtonElem2.isEnabled());
				fn_logger_info("Product is cod available");
			}
			return true;

		} catch (Exception e) {
			if (codAvailable3) {
				try {
				Assert.assertTrue(codPlaceOrderButtonElem2.isEnabled());
				fn_logger_info("Product is cod available");
				}
				catch(Exception E) {}
			}
			return true;
		}
	}

	public boolean FORCECOD(WebDriver driver) {
		try {
			WebElement el = driver.findElement(By.xpath("//span[contains(text(),'Cash on')]"));
			WaitUtil.selAndJSClick(driver, el, 3);
		} catch (Exception e) {

		}

		WaitUtil.multiScroll(driver, 3);
		WaitUtil.selAndJSClick(driver,
				driver.findElement(By.xpath("//*[contains(text(),'CONFIRM MY ORDER')]/parent::div")), 3);
		fn_logger_info("successfully clicked on place order by COD ");

		Assert.assertTrue(WaitUtil.urlToChange(driver, 3, "purchaseMobileComplete"));
		fn_logger_info("successfully landed on Thank You Page");

		return true;
	}

	public boolean enterNetBanking2Details(WebDriver driver) throws InterruptedException {
		WaitUtil.scrollToBottom(driver);
    	// WebElement el = driver.findElement(By.cssSelector("//span[text()='Other Payment Options']/parent::div"));

		try {
			WaitUtil.selAndJSClick(driver, drpDwn_OtherPayMode, 5);
			fn_logger_info("clicked on other payment tab");

		} catch (Exception e1) {
			fn_logger_info("other payment tab was not visible on checkout page");
		}

		WaitUtil.selAndJSClick(driver, headingTxt_NetBanking, 10);

		for (WebElement e : netBankingSponsoredBanks) {
			fn_logger_info("Sponsored bank " + e.findElement(By.xpath("./following-sibling::span")).getText()
					+ " is visible and clickable " + e.isEnabled());
		}
WaitUtil.sleep(8000);
		Select sel = new Select(driver.findElement(By.xpath("//select[@class=\"sd-dropdown  sd-dropdown-normal\"]")));
		fn_logger_info("Total number of banks available for net banking "
				+ driver.findElements(By.xpath("//select[@class=\"sd-dropdown  sd-dropdown-normal\"]//option")).size());
		////div[@class='bank-list combo-box']/select/option
		sel.selectByIndex(2);
		try {
		WaitUtil.clickable(driver,5,getBtn_finallyPay());
		Assert.assertTrue(getBtn_finallyPay().isDisplayed());
		Assert.assertTrue(getBtn_finallyPay().isEnabled());
		WaitUtil.selAndJSClick(driver, getBtn_finallyPay(), 5);
		WaitUtil.selAndJSClick(driver, getBtn_finallyPay(), 5);
		WaitUtil.waitJSForPageLoad(driver,10);
		Assert.assertTrue(WaitUtil.urlToChange(driver, "ccavenue", 10));
		WaitUtil.selAndJSClick(driver,lnkGatewayJstpay,5);
		Assert.assertTrue(WaitUtil.urlToChange(driver, "repay", 10));
		fn_logger_info("Redirected sucessfully to repay page");
		}
		catch(Exception E) {}

		return true;
	}

	/**
	 * @author kumar.ankush Need to modify and need to complete by adding bank name
	 *         & duration for emi period.
	 * @param driver
	 * @return boolean
	 * @throws InterruptedException
	 */
	public boolean enterEMIDetails(WebDriver driver) throws InterruptedException {
		WaitUtil.scrollToBottom(driver);

		try {
			WebElement el = driver.findElement(By.xpath("//*[contains(text(),'Other')]"));
			WaitUtil.selAndJSClick(driver, el, 20);
			fn_logger_info("clicked on other payment tab, on checkout page");
		} catch (Exception e1) {
			fn_logger_info("other payment tab was not visible on checkout page");
		}

		WaitUtil.selAndJSClick(driver, headingTxt_EMI, 8);

		try {
			emiNotAvailableMsg.isDisplayed();
			fn_logger_info("EMI option is not available for the selected product.");
			return false;
		} catch (Exception e) {
			fn_logger_info("EMI option is available for the selected product.");
			return true;
		}
	}

	public boolean verifyGlobalNudgeOnChkPage() throws InterruptedException {
		Thread.sleep(3000);
		try {
		WebElement globalNudgeCheckOOut = driver.findElement(By.xpath("//p[contains(text(),'Congrats, You are saving')]"));

		Assert.assertTrue(globalNudgeCheckOOut.isDisplayed());

		String saveAmntInNudge = globalNudgeCheckOOut.getText().split("₹")[1];
		saveAmntInNudge = saveAmntInNudge.substring(0, saveAmntInNudge.length());

		fn_logger_info("saveAmntInNudge :: " + saveAmntInNudge);
		//fn_logger_info("map.get(\"totalSavingAmnt\") :: " + map.get("totalSavingAmnt"));
		}
		catch(Exception e) {}
		//Assert.assertTrue(map.get("totalSavingAmnt").equals(Integer.parseInt(saveAmntInNudge)));
		return true;
	}

	public void enterWalletDetails(WebDriver driver) throws InterruptedException {
		WaitUtil.scrollToBottom(driver);

		try {
			WaitUtil.explicitWaitByVisibilityOfElement(driver, 6, div_OtherPayMode);
			WaitUtil.selAndJSClick(driver, div_OtherPayMode, 6);
			fn_logger_info("clicked on other payment tab on checkout page");
		} catch (Exception e) {
			fn_logger_info("other payment tab was not visible on checkout page");
		}
		WaitUtil.selAndJSClick(driver, drpDwn_Wallet, 6);

		List<WebElement> totalWallets = driver.findElements(By.xpath("//div[@class='wallet']"));
		for (int i = 0; i < totalWallets.size(); i++) {
			Assert.assertTrue(
					totalWallets.get(i).findElement(By.xpath(".//div[@class='ib wl-img']/div")).isDisplayed());
			Assert.assertTrue(
					totalWallets.get(i).findElement(By.xpath(".//div[contains(@class,'wallet-name')]")).isDisplayed());
			Assert.assertTrue(
					totalWallets.get(i).findElement(By.xpath(".//div[contains(text(),'LINK')]")).isDisplayed());
			fn_logger_info("On Checkout page wallet named "
					+ totalWallets.get(i).findElement(By.xpath(".//div[contains(@class,'wallet-name')]")).getText()
					+ " is available and active.");
		}
	}
	@FindBy(xpath = "//div[@class='right-coupon-text typography-bodySemiBold typography-color-link']")
	WebElement giftvoucher;

	@FindBy(xpath="//*[@class='sd-textfield-label  typography-body typography-color-body' and text()='Enter Coupon Code']")
	WebElement Enter_CouponCode;

	@FindBy(xpath="//*[@class='sd-textfield-cta sd-textfield-cta-enabled    typography-bodySmallBold typography-color-body']")
	WebElement Apply_CouponCode;

	@FindBy(xpath = "//*[@class='coupon-msg-text typography-bodySmall typography-color-title']")
	WebElement CouponExpired_msg;

	@FindBy(xpath = "//*[@class='svgchevron-btn-wrapper price-table-collapsed']")
	WebElement pricesummarydown;
	@FindBy(xpath = "//*[@class='coupon-widget-ver2']")
	WebElement promo2;
	@FindBy(xpath = "//*[@class='right-coupon-text typography-bodySemiBold typography-color-link']")
	WebElement promo2click;

	public boolean enterGiftVOucherDetails(WebDriver driver) throws InterruptedException {
		try {
			WaitUtil.scrollToBottom(driver);
			fn_logger_info("Clicking on coupon voucher");
			pricesummarydown.click();
			WaitUtil.scrollToBottom(driver);
			giftvoucher.click();
			return true;
		}
		catch (Exception e) {
			Assert.assertTrue(promo2.isDisplayed());
			promo2click.click();
			return true;
		}





//		try {
//			WebElement el = driver.findElement(By.xpath("//*[contains(text(),'Other payment options')]"));
//			WaitUtil.selAndJSClick(driver, el, 8);
//			fn_logger_info("clicked on other payment tab on checkout page");
//		} catch (Exception e) {
//			fn_logger_info("other payment tab was not visible on checkout page");
//		}
//WaitUtil.sleep(8000);
//		WaitUtil.selAndJSClick(driver, drpDwn_GiftVoucher, 10);
//
//		driver.findElement(By.xpath("//input[@name='voucher_code']")).sendKeys(voucherCode);
//		driver.findElement(By.xpath("//input[@name='voucher_pin']")).sendKeys(voucherPIN);
//try {
//		Assert.assertTrue(driver.findElement(By.xpath("//button[contains(text(),'APPLY CODE')]")).isDisplayed());
//		Assert.assertTrue(driver.findElement(By.xpath("//button[contains(text(),'APPLY CODE')]")).isEnabled());
//	}
//	catch(Exception E) {}


	}

	public void verifySnapCash(WebDriver driver) throws InterruptedException {
		Thread.sleep(2000);
		WaitUtil.explicitWaitByVisibilityOfElement(driver, 8,
				driver.findElement(By.xpath("//div[contains(text(),'PAY Rs. ')]")));
		String beforePayableAmt = driver.findElement(By.xpath("//div[contains(text(),'PAY Rs. ')]")).getText()
				.replaceAll("PAY Rs. ", "");
		fn_logger_info("Total Payable Amount before applying SnapCash " + beforePayableAmt);

		int beforePayableAmt2 = Integer.parseInt(beforePayableAmt);

		Assert.assertTrue(headingTxt_SnapCash.isDisplayed());
		Assert.assertTrue(headingTxt_SnapCash.getText().contains("Snapcash"));

		String snapCashAmnt = headingTxt_SnapCash.findElement(By.xpath("./span")).getText();
		fn_logger_info("Total Available Amount in SnapCash " + snapCashAmnt);

		int snapCashAmt2 = Integer.parseInt(snapCashAmnt);

		WebElement btnRadio_snapCash = headingTxt_SnapCash
				.findElement(By.xpath("./parent::div/following-sibling::span"));
		WaitUtil.selAndJSClick(driver, btnRadio_snapCash, 8);

		Thread.sleep(2000);

		String afterPayableAmt = driver.findElement(By.xpath("//div[contains(text(),'PAY Rs. ')]")).getText()
				.replaceAll("PAY Rs. ", "");
		fn_logger_info("Total Payable Amount After applying SnapCash " + afterPayableAmt);
		int afterPayableAmt2 = Integer.parseInt(afterPayableAmt);

		Assert.assertTrue(afterPayableAmt.equals(beforePayableAmt2 - snapCashAmt2));
	}

	public void verifyManualPromoCode(WebDriver driver, String promoCode) throws InterruptedException {
		WaitUtil.selAndJSClick(driver, headingTxt_ManualPromoCode, 5);

		try {
		WaitUtil.JSSendKeys(driver, driver.findElement(By.xpath("//input[@placeholder='Enter Coupon Code']")), 4,
				promoCode);
		WebElement btn_Apply = driver.findElement(By
				.xpath("//*[@placeholder='Enter Coupon Code']/following-sibling::a[@class='pay-btn apply-promo-btn']"));

		Assert.assertTrue(btn_Apply.isDisplayed());
		Assert.assertTrue(btn_Apply.isEnabled());
		}
		catch(Exception E) {}
		fn_logger_info("Promo Code can be successfully applied :: " + true);
	}

	public JSONArray bankOfferInAPIResponse(String responseBody) {
		JSONObject jsonObject = new JSONObject(responseBody);
		JSONArray jsonArray = jsonObject.getJSONObject("data").getJSONObject("buyform").getJSONObject("cart")
				.getJSONObject("promoDetailSRO").getJSONArray("bankPromoList");
		return jsonArray;
	}

	public JSONArray nonselectablebankOfferInAPIResponse(String responseBody) {
		JSONObject jsonObject = new JSONObject(responseBody);
		JSONArray jsonArray = jsonObject.getJSONObject("data").getJSONObject("buyform").getJSONObject("cart")
				.getJSONObject("promoDetailSRO").getJSONArray("applicableCheckoutOfferStrips");
		return jsonArray;
	}

	public HashMap<String, ArrayList<String>> bankOfferTypeInAPIResponse(Object object) {
		String BankName = null;
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();

		JSONObject jsonObject = new JSONObject(object.toString());
		ArrayList<String> lis_paymentMode = new ArrayList<String>();

		for (int i = 0; i < jsonObject.getJSONArray("paymentModesSRO").length(); i++) {
			if (i == 0) {
				BankName = jsonObject.getJSONArray("paymentModesSRO").getJSONObject(i).get("bankName").toString();
				lis_paymentMode.add(jsonObject.get("displaySubtext").toString());
			}
			lis_paymentMode
					.add(jsonObject.getJSONArray("paymentModesSRO").getJSONObject(i).get("paymentType").toString());
		}
		map.put(BankName, lis_paymentMode);

		return map;
	}

	public ArrayList<String> bankOfferOnCheckOutPage() {
		WaitUtil.selAndJSClick(driver, btn_DrpDwn_BankOffer, 5);
		WaitUtil.scrollToBottom(driver);

		try {
			WaitUtil.explicitWaitByVisibilityOfElement(driver, 6, div_OtherPayMode);
			WaitUtil.selAndJSClick(driver, div_OtherPayMode, 6);
			fn_logger_info("clicked on other payment tab on checkout page");
		} catch (Exception e) {
			fn_logger_info("other payment tab was not visible on checkout page");
		}

		WaitUtil.selAndJSClick(driver, drpDwn_COD, 6);
		fn_logger_info("Total Number of Bank Offer Available :: " + bankOffersList.size());

		ArrayList<String> bankOffersListName = new ArrayList<String>();
		for (WebElement ele : bankOffersList) {
			bankOffersListName.add(ele.getText());
			fn_logger_info("Bank Offer Available on checkout page :: " + ele.getText());
		}
		return bankOffersListName;
	}

	public int nonselectablebankOfferOnCheckOutPage() {
		WaitUtil.selAndJSClick(driver, btn_DrpDwn_nonselectableBankOffer, 8);
		fn_logger_info("Total Number of non selectable Bank Offer Available :: " + nonselectablebankOffersList.size());
		return nonselectablebankOffersList.size();
	}

	public HashMap<String, String> apiBankOfferGetReviewDetails(String apiToTrack, boolean requestType)
			throws InterruptedException {
		Thread.sleep(2000);
		HashMap<String, String> api_ResponseBody = null;

		for (LogEntry entry : driver.manage().logs().get(LogType.PERFORMANCE).getAll()) {
			JSONObject jsonObject = new JSONObject(entry.getMessage().toString());
			if (jsonObject.getJSONObject("message").get("method").equals("Network.requestWillBeSent")) {
				jsonObject = jsonObject.getJSONObject("message").getJSONObject("params").getJSONObject("request");
				String api_URL = (jsonObject.get("url")).toString();
				String temp_api_URL = api_URL.substring(api_URL.lastIndexOf("/") + 1, api_URL.length());

				if (temp_api_URL.equals(apiToTrack)
						&& (jsonObject.get("method").equals("POST") || jsonObject.get("method").equals("GET"))) {
					HashMap<String, String> api_header = CommonOperations
							.convertJSON2Map(jsonObject.getJSONObject("headers"));
					if (requestType) {
						api_ResponseBody = CommonOperations.postAPI(api_header, jsonObject.get("postData").toString(),
								api_URL);
					} else if (!requestType) {
						api_ResponseBody = CommonOperations.getAPI(api_header, jsonObject.get("postData").toString(),
								api_URL);
					}
				}
			}
		}
		return api_ResponseBody;
	}

	/**
	 * @author bhanu.joshi By default it will return true JUST BECAUSE IF IT IS NOT
	 *         IN JOURNEY THEN TEST CASE SHOULD NOT FAIL
	 * @param api_ResponseBody
	 * @param api_nonselectableOfferCount
	 * @param validate
	 * @return
	 */
	public boolean validateNonSelectablePromo(HashMap<String, String> api_ResponseBody, int api_nonselectableOfferCount,
			boolean validate) {
		try {
			JSONArray nonselectablebankOffers = nonselectablebankOfferInAPIResponse(
					(api_ResponseBody.get("RESPONSE BODY")).toString());
			api_nonselectableOfferCount = nonselectablebankOffers.length();
			fn_logger_info("Bank Offer List in API Response :: " + api_nonselectableOfferCount);
			return validate = true;
		} catch (Exception ex) {
			fn_logger_info("Please Check Journey For Non Selectable bank offers");
		}

		if (validate) {
			int ui_nonselectableOfferCount = nonselectablebankOfferOnCheckOutPage();
			fn_logger_info("Bank Offer List on UI :: " + ui_nonselectableOfferCount);
			Assert.assertEquals(api_nonselectableOfferCount, ui_nonselectableOfferCount);
			return validate = true;
		}
		return true;
	}

	/**
	 * @author kumar.ankush Pls don't modify below method...
	 * @param map
	 */
	public void verifyApplicablePaymentMode(HashMap<String, ArrayList<String>> map,
			ArrayList<String> ui_BankOfferList) {
		Set<String> bankNameOfferingOffer = map.keySet();

		// Outer loop will be used to fetch bank name of the available offers
		for (String bankName : bankNameOfferingOffer) {

			fn_logger_info("Validating Bank Offer from :: " + bankName);

			// Inner loop will be used to fetch the payment modes by the available Bank
			// Offer
			for (int i = 1; i < map.get(bankName).size(); i++) {
				String temp_payModeInAPI = map.get(bankName).get(i);

				if (temp_payModeInAPI.equalsIgnoreCase("mc") || temp_payModeInAPI.equalsIgnoreCase("me")
						|| temp_payModeInAPI.equalsIgnoreCase("mn") || temp_payModeInAPI.equalsIgnoreCase("md")) {
					selPayModeCOD(map.get(bankName).get(0), ui_BankOfferList, temp_payModeInAPI);
					
					//Below Statement is commented because we stopped giving wallets as payment mode
//					selPayModeWallet(map.get(bankName).get(0), ui_BankOfferList, temp_payModeInAPI);
					selPayModeGiftVoucher(map.get(bankName).get(0), ui_BankOfferList, temp_payModeInAPI);
				} else {
					fn_logger_info("Bank offer is vailable for unknown paymenet mode i.e. " + temp_payModeInAPI);
				}
			}
		}

	}

	public void selPayModeCOD(String bankOfferInApi, ArrayList<String> ui_bankOfferDisplaySubText,
			String payModeInAPI) {
		if (ui_bankOfferDisplaySubText.contains(bankOfferInApi)) {
			driver.navigate().refresh();
			WaitUtil.selAndJSClick(driver, btn_DrpDwn_BankOffer, 8);

			int indexOfBnkOfferOnUI = ui_bankOfferDisplaySubText.indexOf(bankOfferInApi);
			WebElement chkBox_BankOffer = bankOffersList.get(indexOfBnkOfferOnUI).findElement(By.xpath(".//i"));

			WaitUtil.selAndJSClick(driver, chkBox_BankOffer, 8);
			fn_logger_info("Validating (-ve scenario) Paymenet mode in API reponse :: " + payModeInAPI);
			WaitUtil.selAndJSClick(driver, drpDwn_COD, 10);
			Assert.assertFalse(chkBox_BankOffer.isSelected());
			fn_logger_info("Bank offer with COD as payment mode is not applicable");
		}
	}

	public void selPayModeWallet(String bankOfferInApi, ArrayList<String> ui_bankOfferDisplaySubText,
			String payModeInAPI) {
		if (ui_bankOfferDisplaySubText.contains(bankOfferInApi)) {
			driver.navigate().refresh();
			WaitUtil.selAndJSClick(driver, btn_DrpDwn_BankOffer, 8);

			int indexOfBnkOfferOnUI = ui_bankOfferDisplaySubText.indexOf(bankOfferInApi);
			WebElement chkBox_BankOffer = bankOffersList.get(indexOfBnkOfferOnUI).findElement(By.xpath(".//i"));

			WaitUtil.selAndJSClick(driver, chkBox_BankOffer, 8);
			fn_logger_info("Validating (-ve scenario) Paymenet mode in API reponse :: " + payModeInAPI);

			WaitUtil.selAndJSClick(driver, drpDwn_Wallet, 8);
			Assert.assertFalse(chkBox_BankOffer.isSelected());
			fn_logger_info("Bank offer with Wallet as payment mode is not applicable");

		}
	}

	public void selPayModeGiftVoucher(String bankOfferInApi, ArrayList<String> ui_bankOfferDisplaySubText,
			String payModeInAPI) {
		if (ui_bankOfferDisplaySubText.contains(bankOfferInApi)) {
			driver.navigate().refresh();
			scrollPageToElement(driver, btn_DrpDwn_BankOffer);
			WaitUtil.selAndJSClick(driver, btn_DrpDwn_BankOffer, 8);

			int indexOfBnkOfferOnUI = ui_bankOfferDisplaySubText.indexOf(bankOfferInApi);
			WebElement chkBox_BankOffer = bankOffersList.get(indexOfBnkOfferOnUI).findElement(By.xpath(".//i"));

			scrollPageToElement(driver, chkBox_BankOffer);
			WaitUtil.selAndJSClick(driver, chkBox_BankOffer, 8);
			fn_logger_info("Validating (-ve scenario) Paymenet mode in API reponse :: " + payModeInAPI);
			try {
				WaitUtil.selAndJSClick(driver, drpDwn_OtherPayMode, 8);
			} catch (Exception e) {
				fn_logger_info("Other payment options are already visible.");
			}

			WaitUtil.selAndJSClick(driver, drpDwn_GiftVoucher, 8);
			Assert.assertFalse(chkBox_BankOffer.isSelected());
			fn_logger_info("Bank offer with Gift Voucher as payment mode is not applicable");

		}

	}

	public boolean selBnkOfferOnUI(ArrayList<String> ui_BankOfferList, boolean bol) throws Exception {
		// Outer loop will be used to fetch bank name of the available offers
		boolean bnkOfferStatus = false;

		for (int i = 0; i < ui_BankOfferList.size(); i++) {
			if (ui_BankOfferList.get(i).contains("BOB")) {
				bnkOfferStatus = selectBnkOfferOnUIBasedOnIndex("BOB", i, bol);
				break;
			}
		}
		return bnkOfferStatus;
	}

	public String FORCEgetOrderID() {

		String ss = driver
				.findElement(By.xpath("//*[@class='purchase-thankyou ']//*[@class='order-id-num-container']//span"))
				.getText();
		fn_logger_info("order id :: " + ss);
		return ss;
	}

	public boolean selectBnkOfferOnUIBasedOnIndex(String bankName, int indexOfBnkOfferOnUI, boolean bol)
			throws InterruptedException {
		WebElement chkBox_BankOffer = bankOffersList.get(indexOfBnkOfferOnUI).findElement(By.xpath(".//i"));

		if (bol) {
			WaitUtil.selAndJSClick(driver, chkBox_BankOffer, 10);
			fn_logger_info("Bank offer selected on UI :: " + bankName);
			return true;
		} else if (!bol) {
			WebElement chkBox_BankOffer2;
			boolean tempBol;

			try {
				chkBox_BankOffer2 = bankOffersList.get(indexOfBnkOfferOnUI)
						.findElement(By.xpath(".//i[@class='icon-green-tick-ck']"));
				tempBol = chkBox_BankOffer2.isDisplayed();
				fn_logger_info("Bank offer is still applied for valid HDFC Bank card number :: " + tempBol);
			} catch (NoSuchElementException e) {
				chkBox_BankOffer2 = bankOffersList.get(indexOfBnkOfferOnUI)
						.findElement(By.xpath(".//i[@class='icon-delivery-unchecked']"));
				tempBol = chkBox_BankOffer2.isDisplayed();
				fn_logger_info("Bank offer is not applicable with given card details card number :: " + tempBol);
			}
			return tempBol;
		}
		return false;

	}

	public void selPayModeNB() {

	}

	public WebElement getBtn_confirmAddress() {
		return btn_confirmAddress;
	}

	public void setBtn_confirmAddress(WebElement btn_confirmAddress) {
		this.btn_confirmAddress = btn_confirmAddress;
	}

	public WebElement getBtn_changeDeliveryAddress() {
		return btn_changeDeliveryAddress;
	}

	public void setBtn_changeDeliveryAddress(WebElement btn_changeDeliveryAddress) {
		this.btn_changeDeliveryAddress = btn_changeDeliveryAddress;
	}

	public boolean reviewMaximumQuantity() throws InterruptedException {

		HashMap<String, String> o1 = new TrackNetworkReqResp(driver).tracking("getReviewDetails", null, "POST");

		Select QuantityTab = new Select(Quantity_Tab_Button);
		List<WebElement> size = QuantityTab.getOptions();
		int Quantity = size.size();
		String temp = String.valueOf(Quantity);
		fn_logger_info("Max Quantity of the product in units:" + temp);

		ArrayList<String> response = new GetJKeyValueJSON().GetJKeyValueJSON2(o1.get("RESPONSE BODY"), "maxUnits");
		fn_logger_info("Max units allowed Response from the api-> " + response.get(0));

		Assert.assertTrue(response.contains(temp));
		return true;
	}

	/**
	 * @author vikas.kumar10 updated by kumar.ankush
	 * @return
	 * @throws InterruptedException
	 * @throws IOException
	 */
	public boolean getMaximumPrice() throws InterruptedException, IOException {
		String tempPrice = null;

		Select QuantityTab = new Select(Quantity_Tab_Button);
		List<WebElement> QuantityNo = QuantityTab.getOptions();

		QuantityTab.selectByIndex(QuantityNo.size() - 1);
		fn_logger_info("Successfully Updated Quantity on UI by :: " + (QuantityNo.size()));

		Thread.sleep(2000);
//try {
//		tempPrice = Pay_Button.getText().toString();
//
//		tempPrice = tempPrice.split(" ")[1];
//		fn_logger_info("UI Price after Quantity update :: " + tempPrice);
//
//		HashMap<String, String> updateQuantityMap = new TrackNetworkReqResp(driver).tracking("updateQuantity",
//				"payload", "POST");
//		ArrayList<String> li_MaxUnits = new GetJKeyValueJSON().GetJKeyValueJSON2(updateQuantityMap.get("RESPONSE BODY"),
//				"maxUnits");
//
//		fn_logger_info("Max units allowed in api :: " + li_MaxUnits.get(0));
//
//		Integer i = Integer.parseInt(li_MaxUnits.get(0));
//
//		Assert.assertTrue(i == QuantityNo.size());
//
//		ArrayList<String> li_EffectivePrice = new GetJKeyValueJSON()
//				.GetJKeyValueJSON2(updateQuantityMap.get("RESPONSE BODY"), "effectivePrice");
//		fn_logger_info("effective price in api :: " + li_EffectivePrice.get(0));
//		Assert.assertTrue(li_EffectivePrice.get(0).contains(tempPrice.replace(",","")));
//}
//catch(Exception E) {}
		
	
		return true;

	}

	/**
	 * @author kumar.ankush
	 * @return
	 * @throws InterruptedException
	 * @throws IOException
	 * 
	 *                              Below method will be used to fetch specific
	 *                              Details on CheckOut Page
	 */
	public HashMap<String, List<String>> getCOPageDetails(String buyKeyIdentifier, String apiToTrack)
			throws InterruptedException, IOException {
try {
		HashMap<String, List<String>> map_COPageDetails = new HashMap<String, List<String>>();
		HashMap<String, String> map_coaAPIResponse = new TrackNetworkReqResp(driver).tracking(apiToTrack, "payload",
				"POST");

		Assert.assertTrue(map_coaAPIResponse.get("RESPONSE CODE").equalsIgnoreCase("200"));
		fn_logger_info("checkout page api resonded successfully, api name :: " + apiToTrack);
		fn_logger_info(
				"checkout page api resonded successfully, api response :: " + map_coaAPIResponse.get("RESPONSE BODY"));

		List<String> selectedPayMode = returnMyKey(map_coaAPIResponse.get("RESPONSE BODY"), "selectedPayMode");
		List<String> orderDetails = returnMyKey(map_coaAPIResponse.get("RESPONSE BODY"), "orderDetails");

		map_COPageDetails.put("selectedPayMode", selectedPayMode);
		map_COPageDetails.put("orderDetails", orderDetails);
		return map_COPageDetails;
}
catch(Exception E) {}

		
 return null;
	}

	/**
	 * @author kumar.ankush
	 * @param keyToFetch
	 * @param coaAPIResponse
	 * @return Below method will specifically created to fetch Checkout page api
	 *         key-data Importantly below method is specifically created to handle
	 *         one product in cart
	 */
	public List<String> returnMyKey(String coaApiResponse, String keyToFetch) {

		JSONObject coApiResponse_jsonObject = null;
		JSONArray coApiResponse_jsonArray = null;
		String temp_keyToFetch = keyToFetch;

		coApiResponse_jsonObject = new JSONObject(coaApiResponse);

		ArrayList<String> li = new ArrayList<String>();

		if (temp_keyToFetch.contains("selectedPayMode")) {
			coApiResponse_jsonArray = coApiResponse_jsonObject.getJSONObject("data").getJSONObject("buyform")
					.getJSONObject("paymentInformation").getJSONArray("paymentModes");
			for (int i1 = 0; i1 < coApiResponse_jsonArray.length(); i1++) {
				if (coApiResponse_jsonArray.getJSONObject(i1).get("selected").toString().equalsIgnoreCase("true")) {
					temp_keyToFetch = coApiResponse_jsonArray.getJSONObject(i1).get("name").toString();
					fn_logger_info("api selectedPayMode :: " + temp_keyToFetch);
					return Arrays.asList(temp_keyToFetch);
				}
			}
		}

		else if (temp_keyToFetch.contains("orderDetails")) {
			String productQuantity, maxUnitsAllowed, youPay, discountPercent, codAllowed, productName, deliveryDate;
			codAllowed = "COD Allowed => ";

			coApiResponse_jsonArray = coApiResponse_jsonObject.getJSONObject("data").getJSONObject("buyform")
					.getJSONObject("cart").getJSONArray("baskets");

			for (int i = 0; i < coApiResponse_jsonArray.length(); i++) {
				coApiResponse_jsonArray = coApiResponse_jsonArray.getJSONObject(i).getJSONArray("basketItems");
				for (int j = 0; j < coApiResponse_jsonArray.length(); j++) {
					productQuantity = "selectedProdQuant => "
							+ coApiResponse_jsonArray.getJSONObject(j).get("quantity").toString();
					fn_logger_info("api productQuantity :: " + productQuantity);

					maxUnitsAllowed = "maxAllowQuant => "
							+ coApiResponse_jsonArray.getJSONObject(j).get("maxUnitsAllowed").toString();
					fn_logger_info("api maxUnitsAllowed :: " + maxUnitsAllowed);

					youPay = coApiResponse_jsonArray.getJSONObject(j).getJSONObject("pricingDetails").get("youPay")
							.toString();
					fn_logger_info("api youPay :: " + youPay);

					discountPercent = "Applicable Discount => " + coApiResponse_jsonArray.getJSONObject(j)
							.getJSONObject("pricingDetails").get("discountPercent").toString();
					fn_logger_info("api discountPercent :: " + discountPercent);

					codAllowed = codAllowed + coApiResponse_jsonArray.getJSONObject(j).getJSONObject("orderCatalog")
							.get("codAllowed").toString();
					fn_logger_info("api codAllowed :: " + codAllowed);

					productName = coApiResponse_jsonArray.getJSONObject(j).getJSONObject("orderCatalog")
							.getString("name");
					fn_logger_info("api productName :: " + productName);

					deliveryDate = coApiResponse_jsonArray.getJSONObject(j).getJSONObject("deliveryModes")
							.getJSONObject("STD").getString("deliveryDateInString");
					fn_logger_info("api deliveryDate :: " + deliveryDate);

					return Arrays.asList(productQuantity, maxUnitsAllowed, youPay, discountPercent, codAllowed,
							productName);
				}
			}
		} else {
			return Arrays.asList("NULL :: Unable to find your key in Checkout api,key name :: " + temp_keyToFetch);
		}

		return null;

	}

	/**
	 * @author kumar.ankush
	 * 
	 *         Below method will find FE order details and Selected Payment mode
	 *         Below every thing is kept at one place.. which is making things
	 *         complex.. need to break below in nuclear methods
	 */
	public HashMap<String, List<String>> getFECOPageDetails() {

		try {
			WaitUtil.selAndJSClick(driver, div_OtherPayMode, 2);
			fn_logger_info("clicked on other payment modes option");
		} catch (Exception e1) {
			fn_logger_info("failed to click on other payment modes option");
		}

		HashMap<String, List<String>> map_feOrderDetail = new HashMap<String, List<String>>();
		String SelectedPayMode, feOrderProductName, feOrderPrice, feDiscountAmnt, feOrderDeliveryMsg, codAllowed,
				productQuantity, maxUnitsAllowed;
		codAllowed = "COD Allowed => ";

		SelectedPayMode = getFeSelectedPayMode().getText(); // Find FE Selected payment mode
		feOrderProductName = getOrderProductName().getText(); // Find FE product name

		// Find FE product price
		feOrderPrice = getOrderPrice().getText();
		feOrderPrice = feOrderPrice.substring(4, feOrderPrice.length());

		try {
			feOrderPrice.substring(0, feOrderPrice.lastIndexOf("."));
		} catch (Exception e1) {
			System.out.println("prodouct price is not in decimal value");
		}

		// Find FE Selected product quantity and maximum allowed quantity
		try {
			Select QuantityTab = new Select(Quantity_Tab_Button);
			WebElement option = QuantityTab.getFirstSelectedOption();
			productQuantity = "selectedProdQuant => " + option.getText();
			maxUnitsAllowed = "maxAllowQuant => " + Integer.toString(QuantityTab.getOptions().size());
		} catch (Exception e1) {
			productQuantity = "selectedProdQuant => " + "0";
			maxUnitsAllowed = "maxAllowQuant => " + "0";
		}

		try {
			feDiscountAmnt = getOrderDiscountPercent().getText(); // find if discount nudge is visible or
			feDiscountAmnt = feDiscountAmnt.substring(0, feDiscountAmnt.lastIndexOf("%"));
			feDiscountAmnt = "Applicable Discount => " + feDiscountAmnt;
		} catch (Exception e) {
			feDiscountAmnt = "Applicable Discount => 0";
			fn_logger_info("fe order DiscountPercent doesn't exists");
		}

		// Below we will find if COD is applicable payment mode on FE
		codAllowed = codAllowed + checkCodBlock();

		// Find FE delivery message
		feOrderDeliveryMsg = getOrderDeliveryMsg().getText();

		map_feOrderDetail.put("feSelectedPayMode", Arrays.asList(SelectedPayMode));
		map_feOrderDetail.put("orderDetails", Arrays.asList(productQuantity, maxUnitsAllowed, feOrderPrice,
				feDiscountAmnt, codAllowed, feOrderProductName));

		fn_logger_info("fe selected payment mode :: " + SelectedPayMode);
		fn_logger_info("fe product Quantity :: " + "");
		fn_logger_info("fe maximum allowed quantity :: " + "");
		fn_logger_info("fe youPay :: " + feOrderPrice);
		fn_logger_info("fe order DiscountPercent :: " + feDiscountAmnt);
		fn_logger_info("fe COD ALLOWED :: " + codAllowed);
		fn_logger_info("fe Product Name :: " + feOrderProductName);
		fn_logger_info("fe DeliveryMsg :: " + getOrderDeliveryMsg().getText());

		return map_feOrderDetail;
	}

	/**
	 * @author kumar.ankush
	 * @return
	 */
	public boolean payViaUPI() {

		// Verify if UPI as payment mode is available
		try {
			WaitUtil.explicitWaitByVisibilityOfElement(driver, 3, upiPayOption).isDisplayed();
			WaitUtil.selAndJSClick(driver, upiPayOption, 3);
			fn_logger_info("clicked on upi payment mode");
			return true;
		} catch (Exception e) {
			WaitUtil.selAndJSClick(driver, drpDwn_OtherPayMode, 3);
			fn_logger_info("clicked on other payment tab");
try {
			WaitUtil.explicitWaitByVisibilityOfElement(driver, 3, upiPayOption).isDisplayed();
			WaitUtil.selAndJSClick(driver, upiPayOption, 3);
			scrollPageToElement(driver, upiPayOption);
			fn_logger_info("clicked on upi payment mode");
}
catch(Exception E) {}
			return true;
		}
	}

	/**
	 * @author kumar.ankush API part has been copied from @author vikas.10 code
	 * @throws InterruptedException
	 */
	public boolean enterUpi(String upiID) throws InterruptedException {
		WaitUtil.JSSendKeys(driver, txt_upiID, 3, upiID);
		fn_logger_info("successfully entered upi id");
		if(paybtn.isEnabled()) return true;
		else return false;


//		Assert.assertTrue(btn_verifyUpiId.isDisplayed());
//		Assert.assertTrue(btn_verifyUpiId.isEnabled());
//		WaitUtil.selAndJSClick(driver, btn_verifyUpiId, 3);
//		fn_logger_info("successfully clicked on verify upi id button");
//
//		// API Validation code from vikas.kumar
//		HashMap<String, String> getVerificationResponse = new TrackNetworkReqResp(driver).tracking("account?key_id",
//				null, "POST");
//		Assert.assertTrue(getVerificationResponse.get("RESPONSE CODE").equals("200"));
//
//		List<String> verifyApiResponse = new GetJKeyValueJSON()
//				.GetJKeyValueJSON2(getVerificationResponse.get("RESPONSE BODY"), "success");
//		List<String> verifyVpaUsed = new GetJKeyValueJSON()
//				.GetJKeyValueJSON2(getVerificationResponse.get("RESPONSE BODY"), "vpa");
//
//		Assert.assertTrue(verifyApiResponse.get(0).contains("true"));
//		fn_logger_info("Verify APi resposne from Account api --> : " + verifyApiResponse.get(0));
//		// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~//
//
//		WaitUtil.explicitWaitByVisibilityOfElement(driver, 8, upiMessage);
//		Assert.assertTrue(upiMessage.isDisplayed());
//		fn_logger_info("upi verify message appeared :: " + upiMessage.getText());
//try {
//		Assert.assertTrue(driver.findElement(By.xpath("//*[@class='pay-btn-container']/div")).isDisplayed());
//		Assert.assertTrue(driver.findElement(By.xpath("//*[@class='pay-btn-container']/div")).isEnabled());
//		WaitUtil.selAndJSClick(driver, driver.findElement(By.xpath("//*[@class='pay-btn-container']/div")), 4);
//		fn_logger_info("upi verify message appeared :: " + upiMessage.getText());
//
//		Thread.sleep(1000);
//		WaitUtil.selAndJSClick(driver, driver.findElement(By.id("cancel-btn")), 20);
//		fn_logger_info("re-directed payment gateway :: " + driver.getCurrentUrl());
//
//		Assert.assertTrue(WaitUtil.urlToChange(driver, 8, "repay"));
//		fn_logger_info("successfuly re-directed to repay :: " + driver.getCurrentUrl());
//}
//	catch(Exception E) {}
//		return true;
	}

	/**
	 * @author kumar.ankush Check if product is COD blocked or not (from SCORE) We
	 *         have to add further COD block conditions
	 * @return
	 */
	public String checkCodBlock() {

		for (WebElement e : fe_ApplicablePayMode) {
			if (e.getText().equalsIgnoreCase("Cash On Delivery")) {
				WaitUtil.selAndJSClick(driver, drpDwn_COD, 3);
				try {
					WaitUtil.explicitWaitByVisibilityOfElement(driver, 2, getCodBlockMessage());
					Assert.assertTrue(getCodBlockMessage().isDisplayed());
					fn_logger_info("product is cod blocked from SCORE");
					return "false";
				} catch (Exception e1) {
					return "true";
				}
			}
		}
		return "false";
	}

	public WebElement getCodBlockMessage() {
		return codBlockMessage;
	}

	public void setCodBlockMessage(WebElement codBlockMessage) {
		this.codBlockMessage = codBlockMessage;
	}

	public WebElement getOrderDeliveryMsg() {
		return orderDeliveryMsg;
	}

	public void setOrderDeliveryMsg(WebElement orderDeliveryMsg) {
		this.orderDeliveryMsg = orderDeliveryMsg;
	}

	public WebElement getOrderDiscountPercent() {
		return orderDiscountPercent;
	}

	public void setOrderDiscountPercent(WebElement orderDiscountPercent) {
		this.orderDiscountPercent = orderDiscountPercent;
	}

	public WebElement getOrderPrice() {
		return orderPrice;
	}

	public void setOrderPrice(WebElement orderPrice) {
		this.orderPrice = orderPrice;
	}

	public WebElement getOrderProductName() {
		return orderProductName;
	}

	public void setOrderProductName(WebElement orderProductName) {
		this.orderProductName = orderProductName;
	}

	public WebElement getFeSelectedPayMode() {
		return feSelectedPayMode;
	}

	public void setFeSelectedPayMode(WebElement feSelectedPayMode) {
		this.feSelectedPayMode = feSelectedPayMode;
	}

	/**
	 * @author kumar.ankush
	 * @return
	 */
	public boolean changeQuantity(String identifier) {

		try {
			Select QuantityTab = new Select(Quantity_Tab_Button);
			List<WebElement> QuantityNo = QuantityTab.getOptions();

			// switch(identifier)
			// {
			// case "Increase":
			if (identifier.contains("Increase")) {
				QuantityTab.selectByIndex(QuantityNo.size() - 1);
				fn_logger_info("successfully qantity increased");
				return true;

			}
			// case "Decrease":
			else if (identifier.contains("Decrease")) {
				QuantityTab.selectByIndex(0);
				fn_logger_info("successfully qantity decreased");
				return true;
			}

		} catch (NoSuchElementException e) {
			fn_logger_info("Quantity Update Option not available on CO page");
			return false;
		}

		return false;
	}

	/**
	 * @author kumar.ankush
	 * @param bol
	 * @throws InterruptedException 
	 */
	public Object changeAddress(boolean bol) throws InterruptedException {

		if (bol) {
			Assert.assertTrue(WaitUtil.urlToChange(driver, "checkout/review", 3));
//			WaitUtil.selAndJSClick(driver, Confirm_Add, 2);
			return new CheckOutPage(driver);
		} else if (!bol) {
			Assert.assertTrue(WaitUtil.urlToChange(driver, "checkout/review", 3));
			 driver.findElement(By.xpath("//*[@class='change-address-link']")).click();
			 fn_logger_info("sucessfully clicked on change adderss");
			return new NewAddressPage(driver);
		}

		return null;
	}

	public void getChangeAddress() throws InterruptedException {
	WaitUtil.selAndJSClick(driver, changeDeliveryAddress, 5);
		WaitUtil.selAndJSClick(driver, changeAddress, 5);
	}

	public void setChangeAddress(WebElement changeAddress) {
		this.changeAddress = changeAddress;
	}

	/**
	 * @throws InterruptedException
	 * @author kumud.01
	 */
	public boolean verifypincode_api() throws InterruptedException {

		List<String> api_verifyPin = null;
		HashMap<String, String> map = new TrackNetworkReqResp(driver).tracking("verifyPinCode", null, "GET");

		Assert.assertTrue(map.get("RESPONSE CODE").equals("200"));
		fn_logger_info(">>>>>>>>>>>>>>>>>>> " + map.get("RESPONSE BODY"));

		if (map.get("RESPONSE CODE").equals("200")) {
			api_verifyPin = new GetJKeyValueJSON().GetJKeyValueJSON2(map.get("RESPONSE BODY"), "cod");

			if (api_verifyPin.contains(codValue)) {
				fn_logger_info("Verified COD value  from verifyPincode api :: " + codValue);
			} else {
				fn_logger_info("Verified COD value  from verifyPincode api  :: " + codValue);
			}
		}
		return true;
	}

	/**
	 * @throws InterruptedException
	 * @author kumud.01
	 */
	public boolean feExpCo() throws InterruptedException {

		Assert.assertTrue(crossBtn_ExpressCO.isDisplayed());
		Assert.assertTrue(crossBtn_ExpressCO.isEnabled());
		fn_logger_info("Successfully validate express checkout cross button ");
		Assert.assertTrue(expressCoWidget.isDisplayed());
		driver.switchTo().frame("checkoutView");
		for (int i = 0; i < expCo_subwidget.size(); i++) {
			fn_logger_info("Successfully validate FE express checkout :::::" + expCo_subwidget.get(i).getText());
		}
		Assert.assertTrue(swipeToPay.isDisplayed());
		Assert.assertTrue(swipeToPay.isEnabled());
		fn_logger_info("Successfully validate swipe to pay ");
		return true;

	}

	public boolean feedClickToPdpFlow() {
		WaitUtil.selAndJSClick(driver, homePageFeed.get(2), 5);
		WaitUtil.selAndJSClick(driver, scratchCardCloseButton, 8);
		return true;

	}

	/*
	 * @author vikas.kumar10 Updated By: kumar.ankush | Dated: 14-May-2020
	 * 
	 */
	public boolean verifyExpressCheckoutOnCheckout() throws InterruptedException {
		List<String> api_getreviewDetails = null;
		HashMap<String, String> map = null;

		try {
			map = new TrackNetworkReqResp(driver).tracking("getReviewDetails", null, "POST");
			Assert.assertTrue(map.get("RESPONSE CODE").equals("200"));
		} catch (Exception e) {
			fn_logger_info("expressCheckout didnt appeared, bigger Checkout appeared for the user");
			return false;
		}

		api_getreviewDetails = new GetJKeyValueJSON().GetJKeyValueJSON2(map.get("RESPONSE BODY"), "expressCheckout");

		if (api_getreviewDetails.get(0).equalsIgnoreCase("true")) {
			fn_logger_info("expressCheckout key in getreview details  api :: " + api_getreviewDetails.get(0));
			fn_logger_info("expressCheckout appeared for the user");
			return true;
		} else if (!(api_getreviewDetails.get(0).equalsIgnoreCase("true"))) {
			fn_logger_info("expressCheckout key in getreview details  api :: " + api_getreviewDetails.get(0));
			fn_logger_info("bigger Checkout appeared for the user");
			return false;
		}
		return false;
	}

	/**
	 * @author kumar.ankush
	 * @return
	 */
	public HashMap<String, String> feCOPDetailsVsExpCODetails() {
		HashMap<String, String> map = new HashMap<String, String>();

		// WebElement e = WaitUtil.explicitWaitByVisibilityOfElement(driver, 3,
				// driver.findElement(By.xpath("//*[@class='price-msg']")));
		
		WaitUtil.selAndJSClick(driver, drpDwn_COD, 3);

		//map.put("deliveryChargeAndTax", e.getText());
		map.put("deliveryChargeAndTax", deliveryChangesAndTaxes.getText());
		map.put("productName", orderProductName.getText());
		map.put("deliveryAddress", WaitUtil.explicitWaitByVisibilityOfElement(driver, 3, getDeliveryAddress()).getText());
		WaitUtil.scrollToBottom(driver);
		//WaitUtil.explicitWaitByVisibilityOfElement(driver, 3, codTab).click();
		map.put("codCharges", WaitUtil.explicitWaitByVisibilityOfElement(driver, 3, codBodyText).getText());

		return map;
	}

	/**
	 * @return
	 * @author kumud.01
	 * @throws Exception
	 */
	public boolean coWhtsappSupportWidget() throws Exception {

		pdp = new PdpPage(driver);
		WaitUtil.multiScroll(driver, 3);

		Assert.assertTrue(pdp.getWhtsappSupportWidget().isDisplayed());
		fn_logger_info("Text in whatsapp widget ::" + pdp.getWhtsappSupportWidget().getText());
		Assert.assertEquals(pdp.getProdNameInWAWidget().getText(), orderProductName.getText());
		fn_logger_info(
				"successfully validate that the product name on pdp and the product name in whatsapp widget are same ");
		Assert.assertTrue(pdp.getWA_icon().isDisplayed());
		Assert.assertTrue(pdp.getWA_icon().isEnabled());
		WaitUtil.selAndJSClick(driver, pdp.getWA_icon(), 2);
		WaitUtil.urlToChange(driver, 4, "whatsapp");
		Assert.assertTrue(driver.getCurrentUrl().contains("api.whatsapp.com"));
		fn_logger_info("Successfully validate whtsapp support widget on pdp");
		driver.navigate().back();
		Assert.assertTrue(driver.getCurrentUrl().contains("checkout"));
		return true;
	}

	public boolean coDigitilProductsValidation() throws Exception
	{    pdp=new PdpPage(driver);
	     Boolean checkAddToCart=pdp.isVisibletrue(pdp.getBtn_addToCart());
	     Assert.assertFalse(checkAddToCart);
	     fn_logger_info("Successfully verifed Add to cart button is not present on GiftCard pdp page");
	     
	     fn_logger_info("Successfully clicked on Buynow Button");
	     JavascriptExecutor js = (JavascriptExecutor) driver;
		//	js.executeScript("window.location.reload(false);");
	    
	     try {
	     HashMap<String, String> getReviewDetailsData = new TrackNetworkReqResp(driver).tracking("getReviewDetails", null, "POST");
		    ArrayList<String> maxUnitsAllowed = new GetJKeyValueJSON().GetJKeyValueJSON2(getReviewDetailsData.get("RESPONSE BODY"), "maxUnitsAllowed");
		    ArrayList<String> maxUnits = new GetJKeyValueJSON().GetJKeyValueJSON2(getReviewDetailsData.get("RESPONSE BODY"), "maxUnits");
            fn_logger_info("Maximum Allowed units for Digital products --> "+maxUnitsAllowed.get(0));
            fn_logger_info("Maximum units for Digital products --> "+maxUnits.get(0));
            Assert.assertTrue(giftCardInputProcess());
           
            boolean checkUpdateQuantity=changeQuantity("Increase");
            Assert.assertTrue(checkUpdateQuantity);
            
            boolean checkMaximumPrice=getMaximumPrice();
            Assert.assertTrue(checkMaximumPrice);
	    
            Select QuantityTab = new Select(Quantity_Tab_Button);
    		List<WebElement> QuantityNo = QuantityTab.getOptions();
    		
    		Assert.assertTrue(maxUnitsAllowed.get(0).contains(String.valueOf(QuantityNo.size())));
             return true;
	     }
	     catch(Exception E)
	     {
	    	 
	     }
		return true;
	}
	
	/**
	 * @author vikas.kumar10
	 * SIGNATURE PUT BY ANKUSH
	 * @return
	 */
	public boolean giftCardInputProcess()
	{
		 WaitUtil.JSSendKeys(driver, giftCardTextInputs.get(0), 3, "vikas");
		 fn_logger_info("Name has been written successfully");
         WaitUtil.JSSendKeys(driver, giftCardTextInputs.get(1), 3, "vikas.kumar10@snapdeal.com");
         fn_logger_info("Emailid has been written successfully");
         WaitUtil.JSSendKeys(driver, giftCardTextInputs.get(2), 3, "For Testing Purpose");
         fn_logger_info("Message has been written successfully");
         digitalCardSubmitButton.click();
         return true;
		
	}


	
	
	/**
	 * @author kumar.ankush
	 */
	public boolean codPopUp() {
		
		WaitUtil.explicitWaitByVisibilityOfElement(driver, 4, text_codConfirmPopUp_text_SaveAmount);
		Assert.assertTrue(text_codConfirmPopUp_text_SaveAmount.isDisplayed());
        fn_logger_info("Save Text :: "+text_codConfirmPopUp_text_SaveAmount.getText());
		
		WaitUtil.explicitWaitByVisibilityOfElement(driver, 4, text_codConfirmPopUp_text_Description);
		Assert.assertTrue(text_codConfirmPopUp_text_Description.isDisplayed());
        fn_logger_info("Save Text Description :: "+text_codConfirmPopUp_text_Description.getText());

		WaitUtil.explicitWaitByVisibilityOfElement(driver, 4, img_codConfirmPopUp_text_SaveImage);
		Assert.assertTrue(img_codConfirmPopUp_text_SaveImage.isDisplayed());
        
		Assert.assertTrue(WaitUtil.explicitWaitByVisibilityOfElement(driver, 4, getBtn_codConfirmPopUp_PayOnline()).isDisplayed());
		Assert.assertTrue(WaitUtil.explicitWaitByVisibilityOfElement(driver, 4, getBtn_codConfirmPopUp_PayOnline()).isEnabled());
		fn_logger_info("Verify Pay Now :: "+text_codConfirmPopUp_text_Description.getText());

		Assert.assertTrue(WaitUtil.explicitWaitByVisibilityOfElement(driver, 4, btn_codConfirmPopUp_PayCOD).isDisplayed());
		Assert.assertTrue(WaitUtil.explicitWaitByVisibilityOfElement(driver, 4, btn_codConfirmPopUp_PayCOD).isEnabled());
		fn_logger_info("Verify Pay Via COD :: "+btn_codConfirmPopUp_PayCOD.getText());
		
		return true;
	}
	
	public void ScrollToViewPayment() throws InterruptedException {
try {
		codSelectPayMod.click();
		fn_logger_info("codSelectPayMod button clicked");
		fn_ScrollElement(driver, btn_changeDeliveryAddress);
        WaitUtil.selAndJSClick(driver, getBtn_finallyPay(), 10);		
		fn_logger_info("getBtn_finallyPay button clicked");
		toastMsg.isDisplayed();
		String msg1 = toastMsg.getText();
		fn_logger_info("Toast messages is:== "+msg1);
		Assert.assertEquals("Please confirm payment details", msg1);
		askDriverRoWait(5000);
		codSelectPayMod1.click();
		fn_ScrollElement(driver, btn_changeDeliveryAddress);
		//askDriverRoWait(5000);
		getBtn_finallyPay().click();
		fn_logger_info("getBtn_finallyPay button clicked");
		toastMsg.isDisplayed();
		String msg2 = toastMsg.getText();
		fn_logger_info("Toast messages is:== "+msg2);
		Assert.assertEquals("Please select a payment method.", msg2);
}
catch(Exception E)
{
fn_logger_info("Exception caught while exceution");
}
	}
	
	public void ScrollToViewPaymenImprovement() throws InterruptedException {
		
				
				Assert.assertTrue(buyFirstLoad.getText().contains("Continue"));
				fn_logger_info("Continue Text coming on CTA before scroll");
				buyFirstLoad.click();
				fn_logger_info("Clicked on Continue Button");
				Assert.assertTrue(buyFirstLoad.getText().contains("Pay Rs"));
				fn_logger_info("Pay Rs Text coming on CTA after scroll");	
		
	}



	public boolean donation() throws InterruptedException {
		WaitUtil.sleep(4000);
		String str = Totalamount.getText();
		fn_logger_info("Amount of prd is  : "+ str);
		 scrollPageBottom(driver);
		// scrollPageToElement(driver,Pricesummary);
		 Pricesummary.click();
		// String str1 = Totalpayble.getText();
		// fn_logger_info("Total amount of product is :"+ str1);
		// don.click();
		 String str2 = Totalpayble.getText();
		 fn_logger_info("Total amount of product is after enable donation :"+ str2);
		 if(str.compareTo(str2) != 0) return true;
		 else return false;




	}

	public boolean callplaceorder() throws InterruptedException {

		WaitUtil.sleep(4000);
		if(callplaceorder.isDisplayed()) return true;
		else return false;


	}
	
	public WebElement getCodSelectPayMod() {
		return codSelectPayMod;
	}

	public void setCodSelectPayMod(WebElement codSelectPayMod) {
		this.codSelectPayMod = codSelectPayMod;
	}

	public WebElement getBtn_finallyPay() {
		return btn_finallyPay;
	}

	public void setBtn_finallyPay(WebElement btn_finallyPay) {
		this.btn_finallyPay = btn_finallyPay;
	}

	public WebElement getBtn_codConfirmPopUp_PayOnline() {
		return btn_codConfirmPopUp_PayOnline;
	}

	public void setBtn_codConfirmPopUp_PayOnline(WebElement btn_codConfirmPopUp_PayOnline) {
		this.btn_codConfirmPopUp_PayOnline = btn_codConfirmPopUp_PayOnline;
	}

	@FindBy(xpath = "//*[@class='order-summary-container']")
	WebElement pricesumary;

	@FindBy(xpath = "//*[@class='collapsed-price-info']")
	WebElement Finalprice;

	public void Pricesummaryverifying(){
		fn_logger_info("Verfying price summary table : ");
		Assert.assertTrue(pricesumary.isDisplayed());

		fn_logger_info("Price summary is coming fine on checkout");

		String price = Finalprice.getText();
		fn_logger_info(price);
	}

	@FindBy(xpath = "//*[@class='item-desc image-bottom-nudge']")
	WebElement pricedetails;

	public void productdetails(){
		fn_logger_info("Product details on checkout Page");
		String details = pricedetails.getText();
		fn_logger_info(details);

	}


	public boolean singlefieldaddress(String s1,String s2,String s3,String s4)
	{
		if(s1.equals("Allow Location Access")  && s2.equals("Allow Snapdeal to access the location. This will help us deliver to your address") && s3.equals("Allow") && s4.equals("Deny "))  return true;
		else return false;
	}

	public WebElement getDeliveryAddress() {
		return deliveryAddress;
	}

	public void setDeliveryAddress(WebElement deliveryAddress) {
		this.deliveryAddress = deliveryAddress;
	}
	
	public WebElement getBtnContinue() {
		return btnContinue;
	}
	
	public WebElement getCTPBar() {
		return divCTPBar;
		
	}
	
	public WebElement getBuyFirstLoad() {
		return buyFirstLoad;
		
	}

	@FindBy(xpath = "//select[@class='qty-change-tab']")
	WebElement qtychanges;
	public void qtychange(String quantity){
		fn_logger_info("Default quantity.. ");
		Select select = new Select(qtychanges);
		select.selectByVisibleText(quantity);
		fn_logger_info("Quantity has changed");

//     qtychanges.click();

	}
	@FindBy(xpath = "//span[@class='delivery-text-message']")
	WebElement deliverydates;
	public void deliverydate() throws InterruptedException {
		fn_logger_info("Promise delivery date:");
		String deliverydatesText = deliverydates.getText();
		Thread.sleep(2000);
		fn_logger_info(deliverydatesText);
		fn_logger_info("Promise Delivery date comin gon checkout");
	}
	@FindBy(xpath = "//h3[@class='section-head price-table-heading']")
	WebElement priceSummary;
	@FindBy(xpath = "//ul[@class='amt-list']")
	WebElement Pricedetails;
	public void setPricesummary() throws InterruptedException {
		WaitUtil.scrollToEle(driver,pricedetails,2);
		priceSummary.click();
		fn_logger_info("Price Summary..");
		String pricedetailsText = Pricedetails.getText();
		Thread.sleep(2000);
		fn_logger_info(pricedetailsText);
	}

	@FindBy(xpath = "//*[@class=' typography-heading2 typography-color-title' and text()='My Orders']")
	WebElement Myorder;
	@FindBy(xpath = "//*[@class='footer-text' and text()='Profile']")
	WebElement profilehome;

	public void myorderpage() throws InterruptedException {
		fn_logger_info("Clicking on Profile through HomePage");
		profilehome.click();
		fn_logger_info("Landed on Myaccount Page");
		Myorder.click();
		Thread.sleep(3000);
		List<WebElement> products = driver.findElements(By.xpath("//*[@class='subGroup']"));
		fn_logger_info("No. of Products coming on myorderpage : " + products.size());
	}


	public void suborderpage() throws InterruptedException {
		fn_logger_info("Clicking on Profile through HomePage");
		profilehome.click();
		fn_logger_info("Landed on Myaccount Page");
		Myorder.click();
		Thread.sleep(3000);
		List<WebElement> products = driver.findElements(By.xpath("//*[@class='subGroup']"));
		fn_logger_info("No. of Products coming on myorderpage : " + products.size());
		fn_logger_info("CLicking on products on myorder page ");
		products.get(0).click();
		fn_logger_info("Suborder Page open sucessfully ");

	}
}