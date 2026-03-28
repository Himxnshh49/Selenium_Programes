package UtilityClass;

import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;

import net.bytebuddy.asm.Advice.Enter;

public class NEWclA {
//OPEN MAXIMIZE ENTER DWSHOP DO LOGIN AAAFTER  OPEN PRODUCT IN DIFFRENT TAG LIG BOOK COMPUTER ELECTRONICS  ALLL 7 PRODUCT after that check how may child browser is open
//open maximize enter into dws click jewallary product aafter tgat create own jewallry in maretrial select silver 1 mmm pass some length in cm like 50 like 24 choose heart in pendent section and chenge  tthe quantity into 2 aand ceck its successfully added or not	
// add all the product after adding find which having an highest price then remove that product after that verify highest price product is succesfully removve from card afterword after that logout and close the browser
	public static void main(String[] args) throws InterruptedException {
		UtilityClass b = new UtilityClass();
		b.preCondition();
		b.login();
		
		Actions a = new Actions(b.driver);
		
		
		
		for(int i = 0; i<7;i++)
		{
			a.sendKeys(Keys.CONTROL, Keys.ENTER).click().perform();;
			a.keyDown(Keys.TAB).click().perform();;
			
		}
		
		
		
		
		
	}
	
	
	
}
