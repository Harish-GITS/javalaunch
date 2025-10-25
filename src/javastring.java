

public class javastring {

	public static void main(String[] args) {
		String str1="welome to the javaworld";
		String str2="makes fun with us";
		String str3="              makes fun with us";
		
		System.out.println("The lenght of the str1 :"+str1.length());
		System.out.println("Tndex of m in str1 :"+str1.indexOf("to"));
		System.out.println("Character in 7: " +str2.toLowerCase());
		System.out.println("Character in 7: " +str2.toUpperCase());
		System.out.println("str2 and str3 are equal"+str1.equals(str2));
		System.out.println("Trimed str3: "+str3.trim());
		System.out.println("Concatenation of str1 and str2 "+str1.concat(str2));
		System.out.println();
	}
}
