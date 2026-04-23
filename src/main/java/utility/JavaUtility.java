package utility;

import java.util.Random;

import org.testng.Assert;

public class JavaUtility {
	
	private static final Random rnd = new Random();
	
	private static final String alphaNumericCharList = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890";

	private static final String charList = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ1234567890";
	
	
	
	public static String getRandomString(int charCount) {
		
		StringBuilder sb = new StringBuilder(charCount);
		
		for(int i=0;i<charCount;i++) {
			int index = rnd.nextInt(charList.length());
			sb.append(charList.charAt(index));
		}
		return sb.toString();
	}
	
	
	public static String getRandomAlphaNumericString(int charCount) {

		StringBuilder sb = new StringBuilder(charCount);

		for (int i = 0; i < charCount; i++) {
			int index = rnd.nextInt(alphaNumericCharList.length());
			sb.append(alphaNumericCharList.charAt(index));
		}
		return sb.toString();
	}	
	
	public static String getRandomNumber(int digCount) {
		
		StringBuilder sb = new StringBuilder(digCount);
		
		for(int i=0;i<digCount;i++) {
			 char ch = (char)('0' + (rnd.nextInt(9) + 1));    //nextInt(9) => includes 0 and excludes 9, therefore adding 1
			 sb.append(ch);                                   //'0' when adding with int, it is convrted to corresponding ASCII value and when converted to char it returns corresponding char
		} 
		return sb.toString();
	}
	
	
    public static String getRandomNumber(int digCount, int maxInt) {
    	
    	if(maxInt<1 || maxInt>9)
    		throw new IllegalArgumentException("Inavlid argument : " + maxInt + ". Please enter integer from 1 to 9");

		StringBuilder sb = new StringBuilder(digCount);
		
		for(int i=0;i<digCount;i++) {
			 char ch = (char)('0' + (rnd.nextInt(maxInt) + 1));    //nextInt(9) => includes 0 and excludes 9, therefore adding 1
			 sb.append(ch);                                   //'0' when adding with int, it is convrted to corresponding ASCII value and when converted to char it returns corresponding char
		} 
		return sb.toString();
	}
	
}
