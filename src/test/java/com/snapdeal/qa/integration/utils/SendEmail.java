
package com.snapdeal.qa.integration.utils;

import com.snapdeal.qa.integration.testcases.BaseTest;
import org.apache.commons.io.FileUtils;

import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Properties;





public class SendEmail 
{
	
	public static void sendEmailReport(String senderUsername, String senderPass, String repientList, String mailSubject, String attachmentPath)
	{
		final String senderUsername2= senderUsername;
		final String senderPass2=senderPass;

		Properties props = new Properties();
		props.put("mail.smtp.host", "smtp.gmail.com");
 		props.put("mail.smtp.socketFactory.port", "465");
 		props.put("mail.smtp.socketFactory.class","javax.net.ssl.SSLSocketFactory");
 		props.put("mail.smtp.auth", "true");
 		props.put("mail.smtp.port", "465");
		props.put("mail.smtp.starttls.required", "true");
		props.put("mail.smtp.ssl.protocols", "TLSv1.2");

 		
  		Session session = Session.getDefaultInstance(props,
				new javax.mail.Authenticator() 
			{	
				protected PasswordAuthentication getPasswordAuthentication() 
				{return new PasswordAuthentication( senderUsername2 , senderPass2);}
 			}
		);
 		
 		try 
		{
 			//Mail from Email account 
 			Message message = new MimeMessage(session);
 			message.setFrom(new InternetAddress(senderUsername2));
 			message.setRecipients(Message.RecipientType.TO,InternetAddress.parse(repientList));
            
 			//Mail Subject
 			message.setSubject(mailSubject);
 			
 			//Mail body content
 			BodyPart messageBodyPart1 = new MimeBodyPart();
 			BodyPart messageBodyPart2_attchmnt = new MimeBodyPart();
			//BodyPart messageBodyPart6_sheetAttchmnt = new MimeBodyPart();
 			BodyPart messageBodyPart3_reportTable = new MimeBodyPart();
 			BodyPart messageBodyPart4_reportTableBrknLnk = new MimeBodyPart();
 			BodyPart messageBodyPart5_reportFormating = new MimeBodyPart();
			BodyPart messageBodyPart7_urlResponseAtachment= new MimeBodyPart();

 			BodyPart messageBodyPart6_signature = new MimeBodyPart();


 			String reportPath ;

 			if(System.getProperty("user.dir").contains("home/jenkins/.jenkins/workspace/"))
 			{
				if (System.getProperty("suiteXmlFile").equalsIgnoreCase("SuiteXmls/TIP_ProdHourlyExecuteP0.xml"))
					reportPath = "http://10.42.50.92:8080/Msite_Tip_Hourly/Report/Msite_Regression_Report.html";
				else if (System.getProperty("suiteXmlFile").equalsIgnoreCase("SuiteXmls/BrokenLinks.xml"))
					reportPath = "http://10.42.50.92:8080/BrokenLink/Report/Msite_Regression_Report.html";
				else if (System.getProperty("suiteXmlFile").equalsIgnoreCase("SuiteXmls/Regression.xml"))
					reportPath = "http://10.42.50.92:8080/Regression/Report/Msite_Regression_Report.html";
				else
 				reportPath = "http://10.42.50.92:8080/Test/Report/Msite_Regression_Report.html";
 			}
 			else
 			{
 				reportPath = System.getProperty("user.dir")+ attachmentPath;
 			}



 			//Below check has been implemented due to Browser Stack
			if(BaseTest.remoteBSClound) {
				messageBodyPart1.setText(
						"Hi Team,"+"\n \n"+
								"Please find attachment for detailed bifurcation of " + mailSubject +"\n"+"\n"+
								"Run Environment Details \n"+
								BaseTest.bsConfig+"\n"+
								GetTCDetails.getsystemDetails()+"\n"+"\n"+reportPath+"\n"+"\n");
			}
			else {
				messageBodyPart1.setText(
						"Hi Team,"+"\n \n"+
								"Please find attachment for detailed bifurcation of " + mailSubject +"\n"+"\n"+
								"Run Environment Details \n"+
								GetTCDetails.getsystemDetails()+"\n"+"\n"+reportPath+"\n"+"\n");
			}


			//Mail set attachment file path
//			MimeBodyPart messageBodyPart12 = new MimeBodyPart();
 			String filename = System.getProperty("user.dir")+attachmentPath;
            //String filenam1=System.getProperty("user.dir")+"/"+ExcelReader.Sheet_Name+".xls";
			//Attach file from attachment file path
			DataSource source = new FileDataSource(filename);
			messageBodyPart2_attchmnt.setDataHandler(new DataHandler(source));
			messageBodyPart2_attchmnt.setFileName(mailSubject.replaceAll(" ","").replaceAll("_|:-","")+".html");

			//Set file name for sheet for broken links.....
			//source = new FileDataSource(filenam1);
            //source=new ByteArrayDataSource(filenam1,"application/vnd.ms-excel; charset=utf-8");
            //System.out.println("Byte Source Array Identified:::"+source);
			//messageBodyPart6_sheetAttchmnt.setDataHandler(new DataHandler(source));
		    //messageBodyPart6_sheetAttchmnt.setFileName(ExcelReader.Sheet_Name+".xls");
           // System.out.println("your sheet filename created:::"+filenam1);
			//messageBodyPart6_sheetAttchmnt.setHeader("Content-Type","multipart/mixed");
			//messageBodyPart6_sheetAttchmnt.setHeader("Content-Transfer-Encoding","base64");


 			//Below we have the logic for putting test count in tabular format
 			String reportInTable = FileUtils.readFileToString(
 					new File(System.getProperty("user.dir")+"/Report/suiteResultTable.html"));
 			messageBodyPart3_reportTable.setContent(reportInTable, "text/html; charset=utf-8");


 			if(mailSubject.contains("Msite Broken Links "))
 			{

 				String reportInTableBrokenLink = FileUtils.readFileToString(
 	 					new File(System.getProperty("user.dir")+"/Report/suiteBrokenLinkStatusTable.html"));
 				messageBodyPart4_reportTableBrknLnk.setContent(reportInTableBrokenLink, "text/html; charset=utf-8");
				messageBodyPart5_reportFormating.setText("\n"+"\n"+"\n"+"\n");

				String reportOfurlResponse = FileUtils.readFileToString(
						new File(System.getProperty("user.dir")+"/Report/UrlResponse.html"));
				messageBodyPart7_urlResponseAtachment.setContent(reportOfurlResponse, "text/html; charset=utf-8");
 				messageBodyPart5_reportFormating.setText("\n"+"\n"+"\n"+"\n");

 				//String UrlResponseInTableBrokenLink=FileUtils.readFileToString(new File(System.getProperty("user.dir")+"/"+ExcelReader.Sheet_Name+".xls"));
				//messageBodyPart6_sheetAttchmnt.setContent(UrlResponseInTableBrokenLink,"application/vnd.ms-excel; charset=utf-8");
				//messageBodyPart6_sheetAttchmnt.setContent(UrlResponseInTableBrokenLink,"application/vnd.ms-excel; charset=utf-8");
 			}

 			//+ "(To view report please use given credentials username : jenkins & password : Snap@123 )"
 			messageBodyPart6_signature.setText("\n"+"\n"+"\n"+"\n"+"\n"+"\n"+"\n"+"\n"+"\n"+"\n"+"\n"+"\n"+
				" Thank You... !"+"\n"+" SnapDeal | Team QA ");

 			// Create object of MimeMultipart class to club together mail body
			Multipart multipart = new MimeMultipart();
 			multipart.addBodyPart(messageBodyPart1);
 			multipart.addBodyPart(messageBodyPart2_attchmnt);
 			multipart.addBodyPart(messageBodyPart3_reportTable);

 			if(mailSubject.contains("Msite Broken Links "))
 			{
 				multipart.addBodyPart(messageBodyPart5_reportFormating);
 				multipart.addBodyPart(messageBodyPart4_reportTableBrknLnk);
				messageBodyPart5_reportFormating.setText("\n"+"\n"+"\n"+"\n");
				multipart.addBodyPart(messageBodyPart7_urlResponseAtachment);
 				//multipart.addBodyPart(messageBodyPart6_sheetAttchmnt);
 	 		}

 			multipart.addBodyPart(messageBodyPart6_signature);
 			message.setContent(multipart);

			Transport.send(message);
 
			System.out.println("Mail successfully sent.");
 
		} 
 			catch (Exception e)
		{
 			System.out.println("Error Sending mail."+e);
 
		}
 		
	}
	
	
	public String setMailSubject(String environment, String SuiteName)
	{
		if(environment.equalsIgnoreCase("Production"))
		{
			environment="TIP";
		}
		
		return (environment+" | "
			+ SuiteName +" | "
			+"Dated : "
			+new SimpleDateFormat("MM-dd-yyyy | HH:mm:ss a").format(Calendar.getInstance().getTime()));
		
	}
	
	
	//-----------OVERLOADED METHOD FOR SENDING MAIL FOR FAILED TEST CASES-----------------------------------------------
	/**
	 * @author christ.kansal
	 * @param senderUsername
	 * @param senderPass
	 * @param repientList
	 * @param mailSubject
	 * @param mailBody
	 * @param attachmentPath --> NEED TO WORK ON RENAMING THE ATTACHED FILE
	 */
	/*
	 * public static void sendEmailReport(String senderUsername, String senderPass,
	 * String repientList, String mailSubject, String mailBody, String
	 * attachmentPath) { final String senderUsername2= senderUsername; final String
	 * senderPass2=senderPass;
	 * 
	 * Properties props = new Properties(); props.put("mail.smtp.host",
	 * "smtp.gmail.com"); props.put("mail.smtp.socketFactory.port", "465");
	 * props.put("mail.smtp.socketFactory.class","javax.net.ssl.SSLSocketFactory");
	 * props.put("mail.smtp.auth", "true"); props.put("mail.smtp.port", "465");
	 * 
	 * Session session = Session.getDefaultInstance(props, new
	 * javax.mail.Authenticator() { protected PasswordAuthentication
	 * getPasswordAuthentication() {return new PasswordAuthentication(
	 * senderUsername2 , senderPass2);} } );
	 * 
	 * try { //Mail from Email account Message message = new MimeMessage(session);
	 * message.setFrom(new InternetAddress(senderUsername2));
	 * message.setRecipients(Message.RecipientType.TO,InternetAddress.parse(
	 * repientList));
	 * 
	 * //Mail Subject message.setSubject(mailSubject);
	 * 
	 * //Mail body content BodyPart messageBodyPart1 = new MimeBodyPart(); BodyPart
	 * messageBodyPart2_attchmnt = new MimeBodyPart();
	 * 
	 * messageBodyPart1.setText(mailBody);
	 * 
	 * 
	 * //Mail set attachment file path MimeBodyPart messageBodyPart12 = new
	 * MimeBodyPart(); String filename =
	 * System.getProperty("user.dir")+attachmentPath;
	 * 
	 * //System.out.println("Filename Variable - "+ filename);
	 * 
	 * //Attach file from attachment file path
	 * 
	 * 
	 * DataSource source = new FileDataSource(filename);
	 * messageBodyPart2_attchmnt.setDataHandler(new DataHandler(source));
	 * 
	 * //String screenShotName = mailSubject.replaceAll(" ","")+".png";
	 * 
	 * //messageBodyPart2_attchmnt.setFileName(screenShotName);
	 * 
	 * 
	 * // Create object of MimeMultipart class to club together mail body Multipart
	 * multipart = new MimeMultipart(); multipart.addBodyPart(messageBodyPart1);
	 * //multipart.addBodyPart(messageBodyPart2_attchmnt);
	 * //multipart.addBodyPart(messageBodyPart3_reportTable);
	 * 
	 * message.setContent(multipart);
	 * 
	 * //Finally shoot the mail Transport.send(message);
	 * 
	 * System.out.println("Mail successfully sent.");
	 * 
	 * } catch (Exception e) { System.out.println("Error Sending mail."+e);
	 * 
	 * }
	 * 
	 * }
	 * 
	 */	
	public static void sendMail()

	{
	Properties p =new Properties();
	
	   p.put("mail.smtp.host", "smtp.gmail.com");
		p.put("mail.smtp.socketFactory.port", "465");
		p.put("mail.smtp.socketFactory.class","javax.net.ssl.SSLSocketFactory");
		p.put("mail.smtp.auth", "true");
		p.put("mail.smtp.port", "465");
	
		Session session = Session.getDefaultInstance(p,
			new javax.mail.Authenticator() 
		{	
			protected PasswordAuthentication getPasswordAuthentication() 
			{return new PasswordAuthentication( "vtest9910@gmail.com" ,"divyavikas@99");}
			}
	);
		
		session.setDebug(true);
	
		
		try 
		{
 			//Mail from Email account 
 			Message message = new MimeMessage(session);
 			
 			String toUsersDetails[]= {"vikas.kumar10@snapdeal.com"};
 			  InternetAddress[] addressTo = new InternetAddress[toUsersDetails.length];
 		        for (int i = 0; i < toUsersDetails.length; i++)
 		        {
 		            addressTo[i] = new InternetAddress(toUsersDetails[i]);
 		        }
 			
 			
 			message.addRecipients(Message.RecipientType.TO, 
 					addressTo);
 			message.setFrom(new InternetAddress("vtest9910@gmail.com"));
            
 			//Mail Subject
 			message.setSubject("for Testing purpose");
 	
 			//Mail body content
 			BodyPart messageBodyPart = new MimeBodyPart();
 			messageBodyPart.setText("List of failed Testcases");
 			Multipart multipart = new MimeMultipart();
 			BodyPart messageBodyPart2_attchmnt = new MimeBodyPart();
 			BodyPart messageBodyPart3_reportTable = new MimeBodyPart();
 			
 			 String extentReportPathHTML = "/Report/Msite_Regression_Report.html";
             String reportPath ;
 			
 			if(System.getProperty("user.dir").contains("home/jenkins/.jenkins/workspace/"))
 			{
				if (System.getProperty("suiteXmlFile").equalsIgnoreCase("TIP_ProdHourlyExecuteP0.xml"))
					reportPath = "http://10.42.50.92:8080/Msite_Tip_Hourly/Report/Msite_Regression_Report.html";
				else if (System.getProperty("suiteXmlFile").equalsIgnoreCase("BrokenLinks.xml"))
					reportPath = "http://10.42.50.92:8080/BrokenLink/Report/Msite_Regression_Report.html";
				else if (System.getProperty("suiteXmlFile").equalsIgnoreCase("Regression.xml"))
					reportPath = "http://10.42.50.92:8080/Regression/Report/Msite_Regression_Report.html";
				else
					reportPath = "http://10.42.50.92:8080/Test/Report/Msite_Regression_Report.html";
 			}
 			else 
 			{
 				reportPath = System.getProperty("user.dir")+ extentReportPathHTML;
 			}
 			
 		
 			
 			String filename = System.getProperty("user.dir")+extentReportPathHTML;
 			 
			//Attach file from attachment file path
			DataSource source = new FileDataSource(filename);
			messageBodyPart2_attchmnt.setDataHandler(new DataHandler(source));
			messageBodyPart2_attchmnt.setFileName(GetTCDetails.getReportSubject()+".html");

			
			
 			//Below we have the logic for putting test count in tabular format
 			String reportInTable = FileUtils.readFileToString(
 					new File(System.getProperty("user.dir")+"/Report/suiteResultTable.html"));
 			messageBodyPart3_reportTable.setContent(reportInTable, "text/html; charset=utf-8");
 			multipart.addBodyPart(messageBodyPart);
 			System.out.println("This is using default email!!!!");
 			multipart.addBodyPart(messageBodyPart2_attchmnt);
 			multipart.addBodyPart(messageBodyPart3_reportTable);
 			message.setContent(multipart);
 			
 			
 			Transport.send(message);
 			
 			
	}
		
	
		catch (Exception e)
		{
 			System.out.println("Error Sending mail."+e);
 
		}
}

}
