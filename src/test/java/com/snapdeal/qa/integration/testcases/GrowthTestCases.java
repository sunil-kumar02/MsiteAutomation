package com.snapdeal.qa.integration.testcases;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.snapdeal.qa.integration.pages.GrowthPage;
import com.snapdeal.qa.integration.pages.HomePage;
import com.snapdeal.qa.integration.pages.LoginPage;
import com.snapdeal.qa.integration.pages.PdpPage;
import com.snapdeal.qa.integration.pages.SRPPage;
import com.snapdeal.qa.integration.pages.SearchPage;
import com.snapdeal.qa.integration.utils.GetTCDetails;
import com.snapdeal.qa.integration.utils.JavaCoreCall;

public class GrowthTestCases extends BaseTest {
	public GrowthPage page;
	PdpPage pdp;
	LoginPage lp;
	HomePage hp;
	SRPPage srp;
	
	
	
	@BeforeClass
	public void abc() {
		GetTCDetails.setCurrentClassName2(this.getClass().getSimpleName());
	}


	
	/*
	 * @author vikas.kumar10
	 */
	@Test( enabled = false, priority = 3, description = "Urgency timer for Auto Promo",groups = "UrgencyTimer")
	public void grPdpUrgencyTimerAutoPromoVariant() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "jitendra.pal@snapdeal.com", "pass@123",false);

		pdp = new PdpPage(myThreaddriver.get(), "/woodykart-coinmoneypiggy-bank-saving-box/628417352940");
		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.pdpGrowthUrgencyTimerAutoPromo());
	}

	/*
	 * @author vikas.kumar10
	 */
	@Test( enabled = false, priority = 4, description = "Urgency timer for Apply CTA",groups = "UrgencyTimer")
	public void grPdpUrgencyTimerApplyCTAVariant() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "jitendra.pal@snapdeal.com", "pass@123",false);

		pdp = new PdpPage(myThreaddriver.get(), "/woodykart-coinmoneypiggy-bank-saving-box/628417352940");
		page = new GrowthPage(myThreaddriver.get());
		String CouponText = page.pdpGrowthUrgencyTimerApplyCTA();
		Assert.assertEquals("COUPON APPLIED", CouponText);

	}

	/*
	 * @author vikas.kumar10
	 */
	@Test( enabled = true, priority = 5, description = "Urgency timer for ManualPromo and Removing UrgencyTimer",groups = "UrgencyTimer")
	public void grPdpUrgencyTimerCopyCodeVariant() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);

		pdp = new PdpPage(myThreaddriver.get(), "/bell-nail-clipper-foot-hand/624053050759");
		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.pdpGrowthUrgencycopyCodePromo());

	}

	/*
	 * @author vikas.kumar10
	 */
	@Test( enabled = false, priority = 6, description = "Urgency timer for ManualPromo and Removing UrgencyTimer",groups = "UrgencyTimer")
	public void grPdpUrgencyTimerApplyCTApromoRemoval() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "jitendra.pal@snapdeal.com", "pass@123",false);

		pdp = new PdpPage(myThreaddriver.get(), "/woodykart-coinmoneypiggy-bank-saving-box/628417352940");
		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.pdpGrowthUrgencyApplyCTATimerRemoval());

	}

	/*
	 * @author vikas.kumar10
	 */
	@Test( enabled = false, priority = 7, description = "Validation of Group Buying on PDP and Checkout",groups = "PdpGroupBuying")
	public void grPdpGroupBuying() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "jitendra.pal@snapdeal.com", "pass@123",false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		pdp = new PdpPage(myThreaddriver.get(), "/woodykart-coinmoneypiggy-bank-saving-box/628417352940");
		page = new GrowthPage(myThreaddriver.get());
	    boolean Validation=page.pdpGroupBuyingExperiment();
	    Assert.assertTrue(Validation);

	}

	/*
	 * @author vikas.kumar10
	 */
	@Test( enabled = false, priority = 8, description = "Validation of price of the product in gtoupBuy on Checkout",groups = "PdpGroupBuying")
	public void pdpGroupBuyingPrice() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "jitendra.pal@snapdeal.com", "pass@123",false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		pdp = new PdpPage(myThreaddriver.get(), "/woodykart-coinmoneypiggy-bank-saving-box/628417352940");
		page = new GrowthPage(myThreaddriver.get());
		boolean Validation=page.priceValidationInGroupBuy();
		Assert.assertTrue(Validation);
		
	}

	/*
	 * @author vikas.kumar10
	 */
	@Test( enabled = false, priority = 9, description = "Validation of Group Buying on PDP and Checkout",groups = "PdpGroupBuying")
	public void grPdpGroupBuyingValidation() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "jitendra.pal@snapdeal.com", "pass@123",false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		pdp = new PdpPage(myThreaddriver.get(), "/woodykart-coinmoneypiggy-bank-saving-box/628417352940");
		page = new GrowthPage(myThreaddriver.get());
        Assert.assertTrue(page.pdpGroupBuyingExperimentValidationOnRemoval());		

	}

	/*
	 * @author vikas.kumar10
	 */
	@Test( enabled = true, priority = 10, description = "Validation of Spin the Wheel Experiment and offer page Validation with Vernac",groups = "HomePageSpintheWheel")
	public void grHpSpinTheWheelExperiment() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		page = new GrowthPage(myThreaddriver.get());
		boolean validation = page.spinTheWheelValidationHP();
		Assert.assertTrue(validation);
	}

	/*
	 * @author vikas.kumar10
	 */
	@Test( enabled = true, priority = 12, description = "Validation of spin the wheel promo valdation on removal of promo",groups = "HomePageSpintheWheel")
	public void grHpSpinTheWheelExperimentPromoValidationAndRemoval() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		page = new GrowthPage(myThreaddriver.get());
		page.promoValidation();
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		pdp = new PdpPage(myThreaddriver.get(), "/amaze-shoppee-7-pcs-wooden/647409574052");
		page.promoValidationOfSpinTheWheel("wow40");
		boolean Validation=page.spinTheWheelOnRemovalOfPromo();
		Assert.assertTrue(Validation);
	}
	
	/*
	 * @author vikas.kumar10
	 */
	@Test( enabled = true, priority = 13, description = "Validation of cart Nudge on Homepage",groups = "HomeCartNudge")
	public void grHpCartNudgeValidation() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "jitendra.pal@snapdeal.com", "pass@123",false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.validationCartNudge());
	
}

	/*
	 * @author vikas.kumar10
	 */
	@Test( enabled = false, priority = 14, description = "Validation of share and Earn Experiment",groups = "ShareAndEarn")
	public void grShareAndEarnVernac() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "anurag.kumar@snapdeal.com", "snap@123",false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		page = new GrowthPage(myThreaddriver.get());
		page.shareAndEarnValidationVernac();
		
}
	

	/*
	 * @author vikas.kumar10
	 */
	@Test( enabled = false, priority = 16, description = "Validation of ScratchCard promo after removal of promo on checkout",groups = "ScratchCard")
	public void grPdpScartchCardValidationAndRemoval() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "jitendra.pal@snapdeal.com", "pass@123",false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.navigateToPdpWithoutPopupClose("/osr-traders-original-sweat-slim/674597159582"));
		Assert.assertTrue(page.scratchOperation());
		Assert.assertTrue(page.scratchCardPromoValidation());
		Assert.assertTrue(page.scratchCardPromoRemoval());
	}
	
	
	/*
	 * @author vikas.kumar10
	 * Vernac Icon on PDP has been removed 
	 */
	
	@Test( enabled = true, priority = 17, description = "Validation of vernacPopup Data from local storage and mocking the the samedata",groups = "PdpVernacPopup")
	public void grPdpVernacPopupDataVerification() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "jitendra.pal@snapdeal.com", "pass@123",false);
		
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		page = new GrowthPage(myThreaddriver.get());
		//pdp = new PdpPage(myThreaddriver.get(), "/dot9ti9-mobile-stands-pack-of/634295535159");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Assert.assertTrue(page.vernacpopUpvalidation());
		
		
}
	
	

	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 */
	@Test( enabled = false, priority = 18, description = "Validation of OneMinuteDaily deal Tool tip in english and hindi after clearing local storage and session storage in same browser instance",groups = "OneMinuteDailyDeal")
	public void grOneMinuteDailyDealExperimentToolTip() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "anurag.kumar@snapdeal.com", "snap@123",false);
		
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.oneMinuteDailyDealToolTip());
	}
	
	

	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 */
	@Test( enabled = false, priority = 19, description = "Validation of OneMinuteDaily deal Promocode Validation on checkout",groups = "OneMinuteDailyDeal")
	public void grOneMinuteDailyDealExperimentPromoCodeApplyAndRemoval() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "anurag.kumar@snapdeal.com", "snap@123",false);
		
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.oneMinuteDailyDealToCheckout());
		Assert.assertTrue(page.PromoRemoval());
          		
		
	}
	

	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 */
	@Test( enabled = true, priority = 20, description = "Validation of Urgency timer for unlocked pdp case issue",groups = "UrgencyTimer")
	public void grPdpUrgencyTimerPdpUnlocked() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);

		pdp = new PdpPage(myThreaddriver.get(), "/bell-nail-clipper-foot-hand/624053050759");
		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.pdpGrowthUrgencyUnlockedPdp());
		Assert.assertTrue(page.pdpGrowthPdpUnlcoked());
	
	}
	
	
	
	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 */
	@Test( enabled = false, priority = 21, description = "Validation of Urgency timer for unlocked pdp case issue",groups = "ClickToClaim")
	public void grClickToClaimOfferPage() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		page = new GrowthPage(myThreaddriver.get());
        myThreaddriver.get().navigate().to("https://m.snapdeal.com/signin?targetUrl=https://m.snapdeal.com/offers/clicktoclaim");
        Assert.assertTrue(page.loginFlow("jitendra.pal@snapdeal.com","pass@123"));
        fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
        Assert.assertTrue(page.clickToClaimOfferPage());

	}
	
	
	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 */
	@Test( enabled = false, priority = 22, description = "Validation of Urgency timer for unlocked pdp case issue",groups = "ClickToClaim")
	public void grClickToClaimOfferPageOnMsite() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		page = new GrowthPage(myThreaddriver.get());
		Thread.sleep(2000);
		myThreaddriver.get().navigate().to("https://m.snapdeal.com/signin?targetUrl=https://m.snapdeal.com/offers/clicktoclaim");
		Assert.assertTrue(page.loginFlow("jitendra.pal@snapdeal.com","pass@123"));
        fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
        Assert.assertTrue( page.validationOfSnapcashOnMyAccountPage());
        myThreaddriver.get().get(GetTCDetails.getbaseURL()+"checkout/review/quickBuy?catalogId=1508226174&supc=SDL516916499&vendorCode=d45753&q=1&redirectUrl=product%2Faloe-vera-vitamin-e-facial%2F1018756074");
       Assert.assertTrue(page.validationOfSnapcashOnCheckout()); 
	}

	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 */
	@Test( enabled = false, priority = 23, description = "Validation of Urgency timer for unlocked pdp case issue",groups = "ClickToClaim")
	public void grClickToClaimOfferPageLanguageValidation() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		page = new GrowthPage(myThreaddriver.get());
		myThreaddriver.get().navigate().to("https://m.snapdeal.com/signin?targetUrl=https://m.snapdeal.com/offers/clicktoclaim");
		Assert.assertTrue(page.loginFlow("jitendra.pal@snapdeal.com","pass@123"));
        fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
        page.languageValidationOnOfferPage();
	
	}

	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 */
	@Test( enabled = false, priority = 24, description = "Validation of Urgency timer for unlocked pdp case issue",groups = "ForceVernac")
	public void grForceVernacMsiteOnHomepage() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "jitendra.pal@snapdeal.com", "pass@123",false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		page=new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.forceVernacMsiteOnHp());
		Assert.assertTrue(page.forceVernacHp());
	}
	
	
	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 */
	@Test( enabled = false, priority = 25, description = "Validation of Urgency timer for unlocked pdp case issue",groups = "ForceVernac")
	public void grForceVernacMsiteOnPdp() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "jitendra.pal@snapdeal.com", "pass@123",false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		pdp = new PdpPage(myThreaddriver.get(), "/woodykart-coinmoneypiggy-bank-saving-box/628417352940");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));

		page=new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.forceVernacMsiteOnPdp());
		Assert.assertTrue(page.forceVernacMsitePdp());
	
	}
	

	/*
	 * @author vikas.kumar10
	 */
	@Test( enabled = true, priority = 26, description = "Validation of spin the wheel Surprise Random promos valdation on Apply and Removal of promo",groups = "HomePageSpintheWheel")
	public void grHpSpinTheWheelSurprisePromo() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.promoValidation());
		pdp = new PdpPage(myThreaddriver.get(), "/amaze-shoppee-7-pcs-wooden/647409574052");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		String randomPromoCode=page.surprisePromo();
		Assert.assertTrue(page.promoValidationOfSpinTheWheel(randomPromoCode));
		Assert.assertTrue(page.spinTheWheelOnRemovalOfPromo());
	}
	
	@Test( enabled = false, priority = 27, description = "Validation of ScratchCard promo after removal of promo on checkout",groups = "ScratchCard")
	public void grPdpSnapcashScartchCardValidationAndRemoval() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "jitendra.pal@snapdeal.com", "pass@123",false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.navigateToPdpWithoutPopupClose("/osr-traders-original-sweat-slim/674597159582"));
		Assert.assertTrue(page.scratchOperation());
		Assert.assertTrue(page.getPdpDataFroSnapcashScratchCard());
		Assert.assertTrue(page.snapCashNudgeValidationOnCheckout());
	    Assert.assertTrue(page.validationOfSnapcashOnCheckout()); 


	}
	@Test( enabled = true, priority = 28, description = "Validation of ScratchCard promo after removal of promo on checkout",groups = "ScratchCard")
	public void grHomepagePWA() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "jitendra.pal@snapdeal.com", "pass@123",false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.pwaValidationOnHomepage());
	}
	
	
	@Test( enabled = false, priority = 26, description = "Validation of spin the wheel Surprise Random promos valdation on Apply and Removal of promo",groups = "LuckyDrawLanding")
	public void grLuckyDrawLandingPageContestState() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "anurag.kumar@snapdeal.com", "snap@123",false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		page = new GrowthPage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		page.ldLandingPageForContestState();
		
	}
	
	
	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 */
	@Test(enabled = false, description = "Validation of scratchCard on SRPPage ",groups = "ScratchCard")
	public void SRPscratchCardOnSRP() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		hp = new HomePage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		pdp = new PdpPage(myThreaddriver.get());
		SearchPage sp = hp.clickSearchBar();
		srp = sp.enter_SearchKeyword("Shoes");
		fn_logger_info("sucessfully search for the keyword on search bar ");
		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.scratchOperation());
		Assert.assertTrue(page.getPdpDataFromSRPScratchCard());
		
	}
	
	
	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 */
	@Test( enabled = true, priority = 6, description = "Urgency timer for ManualPromo and Removing UrgencyTimer",groups = "UrgencyTimer")
	public void grPdpUrgencyTimerOnDifferentPdp() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);

		pdp = new PdpPage(myThreaddriver.get(), "/bell-nail-clipper-foot-hand/624053050759");
		
		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.TimerPdpToCheckoutFlow("624053050759"));
		Assert.assertTrue(page.multiplePdpChangeFlow());

	}
	
	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 */
	@Test( enabled = false, priority = 28, description = "gamezone redirection flow",groups = "gameZone")
	public void grGamezoneDetailsPageValidation() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "jitendra.pal@snapdeal.com", "pass@123",false);

		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.gamezoneDetailPageRedirection());
		Assert.assertTrue(page.gamezoneDetailsPageValidation());
		
	}
	
	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 */
	
	@Test( enabled = false, priority = 29, description = "gamezone demoVideo flow",groups = "gameZone")
	public void grGamezoneDetailsPageDemoYouTubeVideo() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "jitendra.pal@snapdeal.com", "pass@123",false);

		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.detailPageYouTubeVideos());
		
		
	}
	
	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 */
	
	@Test( enabled = false, priority = 30, description = "gamezone couponsBuy flow",groups = "gameZone")
	public void grGamezoneDetailsBuyCouponsFlow() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "jitendra.pal@snapdeal.com", "pass@123",false);

		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.detailsPageBuyCouponFlow());
		
		
	}
	
	
	/**
	 * @author vikas.kumar10
	 * @param o
	 * @throws Exception
	 */
	@Test( enabled = false, priority = 31, description = "gamezone dailyuVisitFlow",groups = "gameZone")
	public void grGamezoneDetailsDailyVisit() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "jitendra.pal@snapdeal.com", "pass@123",false);

		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.gamezoneDailyVisit());
		
		
	}
	
	@Test( enabled = false, priority = 32, description = "gamezone transaction Page Validation",groups = "gameZone")
	public void grGamezoneTransactionPageValidation() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "jitendra.pal@snapdeal.com", "pass@123",false);

		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.transactionPageValidation());
		
	}
	
	@Test( enabled = false, priority = 33, description = "gamezone coins synchronization validation",groups = "gameZone")
	public void grGamezonecoinSynchronizationvalidation() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "jitendra.pal@snapdeal.com", "pass@123",false);

		String userBalanceAfterDeductioninGamePlay="";
		page = new GrowthPage(myThreaddriver.get());
		String userCoinsBalanceAtGameDetailsPage=page.gamezoneCoinsSync();
		boolean coinValidationCheckFlag=page.coinSyncVaidationATTransactionpage();
		if(coinValidationCheckFlag==true) 
			userBalanceAfterDeductioninGamePlay	=page.spinTheWheelGameCoinValidation();
			
		
		 int userCoinsBalanceAtGameDetailsPageIntger=Integer.parseInt(userCoinsBalanceAtGameDetailsPage);
		 try {
		 int userBalanceAfterDeductioninGamePlayInteger=Integer.parseInt(userBalanceAfterDeductioninGamePlay);
		 
		if(coinValidationCheckFlag==true)
		 Assert.assertTrue(userCoinsBalanceAtGameDetailsPageIntger==(userBalanceAfterDeductioninGamePlayInteger-10));
		else
			 Assert.assertTrue(userCoinsBalanceAtGameDetailsPageIntger==(userBalanceAfterDeductioninGamePlayInteger));
		 }
		 catch(Exception E)
		 {
			 fn_logger_info("user has already chances left in his account for the game");
		 }
		String userCoinBalanceAtGamePage=page.spinTheWheelGameCoinValidationAtGamePage();
		String spinTheWheelGameCoinValidationAtGameDetailPage=page.spinTheWheelGameCoinValidationAtGameDetailPage();
		int userCoinBalanceAtGamePageInInteger=Integer.parseInt(userCoinBalanceAtGamePage);
		int spinTheWheelGameCoinValidationAtGameDetailPageInInteger=Integer.parseInt(spinTheWheelGameCoinValidationAtGameDetailPage);
		Assert.assertTrue(userCoinBalanceAtGamePageInInteger==spinTheWheelGameCoinValidationAtGameDetailPageInInteger);
		
		
	}
	
	
	
	
	
	@Test( enabled = false, priority = 34, description = "gamezone SD coupons validation on accountSection",groups = "SDCoupons")
	public void grSDCouponsValidation() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);

		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.sdcouponsFlow());
		Assert.assertTrue(page.sdCouponsValidationFlow());
		
	}
	
	@Test( enabled = false, priority = 35, description = "gamezone non Logged in flow validation",groups = "gameZone")
	public void grGamezoneNonLoggedInFlow() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);

		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.gamezonelogoutFlow());
		
		
	}

	/**
	 * @author abhishek.verma05
	 * @param o
	 * @throws Exception
	 */

	@Test( enabled = false, priority = 34, description = "gamezone game limit exceed testcases",groups = "gameZone")
	public void grGameZoneGameLimitExceedValidation() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);

		String userBalanceAfterDeductioninGamePlay="";
		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.spinTheWheelLimtExceedTest());
	}
	
	@Test( enabled = false, priority = 36, description = "validation of pdp shop with coins when user having less coins",groups = "gameZone")
	public void grshopWithCoinsLessBalance() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);

		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.shopWithcoinsWithLessCoins());
		
		
	}
	
	@Test( enabled = false, priority = 37, description = "validation of pdp shop with coins when user having enough Balance",groups = "gameZone")
	public void grshopWithCoinsEnoughBalance() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);

		page = new GrowthPage(myThreaddriver.get());
		
		Assert.assertTrue(page.shopWithcoinsEnoughbalance());
		
	}
	
	
	@Test( enabled = false, priority = 38, description = "validation of pdp shop with coins p1 cases",groups = "gameZone")
	public void grshopWithCoinsP1() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);

		page = new GrowthPage(myThreaddriver.get());
		
		Assert.assertTrue(page.shopWithcoinsStar());
		
		
	}

	@Test( enabled = true, priority = 1, description = "validation of Bottom bar with GameZone navigation",groups = "bottomBar")
	public void grBottomBarValidation() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);
		hp = new HomePage(myThreaddriver.get());
		hp.validateBottomBarGames();
		String currenturl=myThreaddriver.get().getCurrentUrl();
		fn_logger_info("Games navigation url::"+currenturl);
		Assert.assertTrue(currenturl.contains("https://m.snapdeal.com/gamezone"));
	}

	@Test( enabled = true, priority = 1, description = "validation of Bottom bar on GameZone Page with all tabs",groups = "bottomBar")
	public void grBottomBarOnGameZoneValidation() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);
		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.verifyBottomBarOnGameZone());
	}
	
	@Test( enabled = true, priority = 39, description = "validation of timer percentage construct case",groups = "gameZone")
	public void grTimerRedesign() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);
		pdp = new PdpPage(myThreaddriver.get(), "/bell-nail-clipper-foot-hand/624053050759");
		page = new GrowthPage(myThreaddriver.get());
		String priceOnPdp=page.timerRedesign();
		String randomPromoValue=page.getRandomPromovalue();
		Assert.assertTrue(page.checkoutValidationTimer(priceOnPdp, randomPromoValue));
		
		
	
	}
	
	@Test( enabled = true, priority = 40, description = "validation of feed Promo on homepage",groups = "gameZone")
	public void grFeedPromoCase() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);
		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.feedPromoExistenceOnDifferentPages());
		pdp = new PdpPage(myThreaddriver.get(), "/amaze-shoppee-7-pcs-wooden/647409574052");
        Assert.assertTrue(page.scartchCardverificationOnPdp());		
	
	}
	
	@Test( enabled = true, priority = 41, description = "validation of feed Promo on plp",groups = "gameZone")
	public void grFeedPromoCaseOnplp() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);
		page = new GrowthPage(myThreaddriver.get());
		hp = new HomePage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		SearchPage sp = hp.clickSearchBar();
		srp = sp.enter_SearchKeyword("gift cards");
		fn_logger_info("sucessfully search for the keyword on search bar ");
		Assert.assertTrue(page.feedPromoExistenceOnDifferentPages());
        Assert.assertTrue(page.feedPromoValidationOnPlp());		
	
	}
	
	@Test( enabled = true, priority = 42, description = "validation of price comparision widget testcase",groups = "gameZone")
	public void grPriceComparisionExperiment() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "jitendra.pal@snapdeal.com", "pass@123",false);
		page = new GrowthPage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		pdp = new PdpPage(myThreaddriver.get(), "/sandisk-cruzer-force-czm71-32gb/1353690");
		Assert.assertTrue(page.priceComparisionValidation());
		Assert.assertTrue(page.priceComparisionDataValidation());
		
	
	}
	
	
	
	@Test( enabled = false, priority = 42, description = "validation of quiz homepage validation testcase",groups = "quizUI")
	public void grQuizhomepage() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "jitendra.pal@snapdeal.com", "pass@123",false);
		page = new GrowthPage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Assert.assertTrue(page.quizHomepageValidation());
		
	
	}
	
	@Test( enabled = false, priority = 42, description = "validation of quiz play validation when having no category construct testcase",groups = "quizUI")
	public void grQuizPlayValidationForNoCategoryVersion() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "abhishek.verma05@snapdeal.com", "snap@123",false);
		page = new GrowthPage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Assert.assertTrue(page.quizPlayNowWithNoCategory());
		
	
	}

	@Test(enabled=false, description = "validate quiz TermsAndCondition Page Navigation",groups = "quizUI")
	public void grQuizTncValidation() throws InterruptedException {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);


		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "jitendra.pal@snapdeal.com", "pass@123",false);
		page = new GrowthPage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		page.quizTnCValidation();
	}
	@Test(enabled=false, description = "validate quiz TermsAndCondition Page Navigation",groups = "quizUI")
	public void grQuizSeeYourRewards() throws InterruptedException {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);


		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "abhishek.verma05@snapdeal.com", "snap@123",false);
		page = new GrowthPage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		page.seeYourRewardsValidation();
	}
	
	@Test(enabled=false, description = "validate quiz category Version ",groups = "quizUI")
	public void grQuizPlayValidationForCategoryVersion() throws InterruptedException {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);


		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);
		page = new GrowthPage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Assert.assertTrue(page.quizCategoryValidation());
		
		
	}
	
	@Test(enabled=false, description = "validate quiz category Version should be 4  ",groups = "quizUI")
	public void grQuizPlayValidationForAllCategories() throws InterruptedException {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);


		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);
		page = new GrowthPage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Assert.assertTrue(page.quizCategoryValidationForAll());
		
	}
	
	@Test(enabled=false, description = "validate quiz category Version should be 4  ",groups = "quizUI")
	public void grQuizPlayValidationForNavigations() throws InterruptedException {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);


		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);
		page = new GrowthPage(myThreaddriver.get());
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Assert.assertTrue(page.quizCategoryValidationForNavigation());
		
		
	}
	
	@Test(enabled=true, description = "validate quiz category Version should be 4  ",groups = "ScratchCard")
	public void grScratchCardV2OnPdp() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);


		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "jitendra.pal@snapdeal.com", "pass@123",false);
		page = new GrowthPage(myThreaddriver.get());
		pdp = new PdpPage(myThreaddriver.get(), "/sherine-black-georgette-saree/650690868762");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Assert.assertTrue(page.scratchCardFlowOnPdp());
		Assert.assertTrue(page.scatchCardFlowAfterRendering());
		
		
	}
	
	@Test(enabled=true, description = "validate quiz category Version should be 4  ",groups = "ScratchCard")
	public void grScratchCardV2OnCheckout() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);


		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "jitendra.pal@snapdeal.com", "pass@123",false);
		page = new GrowthPage(myThreaddriver.get());
		pdp = new PdpPage(myThreaddriver.get(), "/sherine-black-georgette-saree/650690868762");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Assert.assertTrue(page.scratchCardFlowOnPdp());
		Assert.assertTrue(page.scatchCardFlowAfterRendering());
		Assert.assertTrue(page.scCheckoutValidation());
		
		
	}
	
	@Test(enabled=true, description = "validate quiz category Version should be 4  ",groups = "ScratchCard")
	public void grScratchCardV2OnHomePage() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);


		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
		page = new GrowthPage(myThreaddriver.get());
		pdp = new PdpPage(myThreaddriver.get(), "/sherine-black-georgette-saree/650690868762");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Assert.assertTrue(page.scratchCardFlowOnPdp());
		Assert.assertTrue(page.scatchCardFlowAfterRendering());
        Assert.assertTrue(page.scValidationOnHomePage());		
		
	}
	
	@Test(enabled=true, description = "validate quiz homepage p1 cases  ",groups = "quizUI")
	public void grQuizHomepagep1() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);


		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.scValidation());
		
	}
	
	@Test(enabled=true, description = "validate quiz category Version P1 cases  ",groups = "quizUI")
	public void grQuizPlaynowAction1() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);


		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.playActionValidation());
	}
	
	
	@Test(enabled=false, description = "validate quiz rewards p1  ",groups = "quizUI")
	public void grQuizRewards() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);

		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);
		
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.quizRewardsPage());
	
	}
	

	 
	 /*@Test(enabled=true, description = "for testing purpose ",groups = "streams")
	 public static void streamsImplementation()
	  {
		  ArrayList<Integer>i=new ArrayList<Integer>();
		  i.add(5);
		  i.add(6);
		  i.add(8);
		  i.add(9);
		  i.add(1);
		  i.add(2);
		  System.out.println(i);
		  List<Integer>o=i.stream().map(j->j+10).collect(Collectors.toList());
		  System.out.println(o);
		  
		  List<Integer>k=i.stream().filter(y->y>6).collect(Collectors.toList());
		  System.out.println("****************************i"+k);
		  
		  List<Integer>f=o.stream().sorted((u,j)->(u<j)?1:(u>j)?-1:0).collect(Collectors.toList());
		  System.out.println("sorted data in decsreasing order --> "+f);
		  
		  List<Integer>j=f.stream().sorted((p,t)->-p.compareTo(t)).collect(Collectors.toList());
		  System.out.println("using compare method  ---> "+j);
		  
		  j.stream().forEach((l)->{
			System.out.println("output after using foreach method ---> "+l*l);  
		  });
		  
		  Integer s[]=i.stream().toArray(Integer[]::new);
	       Stream.of(s).forEach(System.out::println);
	       
		  
	  }*/
	 
	
	@Test(enabled=true, description = "validate snapcash variant 1",groups = "SnapcashExperiment")
	public void grSnapcashvariant1() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);


		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);
		page = new GrowthPage(myThreaddriver.get());
		pdp = new PdpPage(myThreaddriver.get(), "/sherine-black-georgette-saree/650690868762");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Assert.assertTrue(page.snapcashWidgetValidation());
		
	}
	
	
	@Test(enabled=true, description = "validate snapcash variant 2",groups = "SnapcashExperiment")
	public void grSnapcashvariant2ApplyValidation() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);


		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingPhoneNumberAndOTP(myThreaddriver.get(), "8005587158", false);
		page = new GrowthPage(myThreaddriver.get());
		pdp = new PdpPage(myThreaddriver.get(), "/sherine-black-georgette-saree/650690868762");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Assert.assertTrue(page.snapcashWidgetVariant2());
		
	}
	
	@Test(enabled=true, description = "validate snapcash variant 1 aplly validation",groups = "SnapcashExperiment")
	public void grSnapcashvariant1ApplyValidation() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);


		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);
		page = new GrowthPage(myThreaddriver.get());
		pdp = new PdpPage(myThreaddriver.get(), "/parrk-brown-pu-sling-bag/653305704501");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Assert.assertTrue(page.snapcashApplyvalidationVariant1());
		
	}
	
	@Test(enabled=true, description = "validate snapcash variant 1",groups = "couponModal")
	public void grCouponModalOpen() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);


		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);
		page = new GrowthPage(myThreaddriver.get());
		pdp = new PdpPage(myThreaddriver.get(), "/sherine-black-georgette-saree/650690868762");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Assert.assertTrue(page.checkCouponModalOpenOnCheckout());
		
	}
	
	@Test(enabled=true, description = "validate snapcash variant 1",groups = "couponModal")
	public void grCouponModalOpenFromCart() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);


		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);
		page = new GrowthPage(myThreaddriver.get());
		pdp = new PdpPage(myThreaddriver.get(), "/sherine-black-georgette-saree/650690868762");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Assert.assertTrue(page.checkCouponModalOpenOnCheckoutFromCart());
		
	}
	
	@Test(enabled=true, description = "validate snapcash variant 1 apply validation",groups = "SnapcashExperiment")
	public void grSnapcashvariant1ApplyUPIValidation() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);


		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);
		page = new GrowthPage(myThreaddriver.get());
		pdp = new PdpPage(myThreaddriver.get(), "/parrk-brown-pu-sling-bag/653305704501");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Assert.assertTrue(page.snapcashApplyValidationUsingUPI());
	}
	
	@Test(enabled=true, description = "validate snapcash experiment on pdp",groups = "SnapcashExperiment")
	public void grSnapcashExperimentOnPdp() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);


		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);
		page = new GrowthPage(myThreaddriver.get());
		pdp = new PdpPage(myThreaddriver.get(), "/parrk-brown-pu-sling-bag/653305704501");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		page.checkSnapcashPdp();
	}
	
	@Test(enabled=true, description = "validate snapcash experiment on myAccountSection",groups = "SnapcashExperiment")
	public void grSnapcashExperimentOnAccountSection() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);


		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);
		page = new GrowthPage(myThreaddriver.get());
		pdp = new PdpPage(myThreaddriver.get(), "/parrk-brown-pu-sling-bag/653305704501");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Assert.assertTrue(page.checkSnapcashonAccountSection());
	}
	
	
	@Test(enabled=true, description = "validate of sevac on homepage P0",groups = "SnapcashExperiment")
	public void grSevacP0() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);


		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "jitendra.pal@snapdeal.com", "pass@123",false);
		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.sevacOnHomePage());
		
	
}
	
	@Test(enabled=true, description = "validation of pdp vernac option",groups = "SnapcashExperiment")
	public void grPdpVernacOption() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);


		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);
		page = new GrowthPage(myThreaddriver.get());
		pdp = new PdpPage(myThreaddriver.get(), "/parrk-brown-pu-sling-bag/653305704501");
		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		Assert.assertTrue(page.pdpVernacOptionVariant1());
	}
	
	
	@Test(enabled=true, description = "validate of sevac on homepage P0",groups = "SnapcashExperiment")
	public void grSevacIconVisibiltyOnRedirections() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);


		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);
		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.sevacRedirecctions());
		
	
}
	
	@Test(enabled=true, description = "validate of sevac on homepage P0",groups = "SnapcashExperiment")
	public void grSevacIconRatingPopup() throws Exception {
		methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		GetTCDetails.setMethodName(methodName, this.getClass().getSimpleName());
		lp = new LoginPage(myThreaddriver.get(), baseURL, true);


		fn_logger_info(JavaCoreCall.pageLoadTime(myThreaddriver.get()));
		lp.loginUsingEmailAndPassword(myThreaddriver.get(), "vikastest99@gmail.com", "vikas@9910",false);
		page = new GrowthPage(myThreaddriver.get());
		Assert.assertTrue(page.sevacRatingPopup());	
		
	
}
	
	
	
}
