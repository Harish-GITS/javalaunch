

public class oddOrEven {
public static void main(String[] args) {
	// to find the odd given number is odd or even
	int myNum = 10;
	if(myNum%2==0) {
		System.out.println("The above number is even");
		
	}
	else {
		System.out.println("the above number is odd");
	}
	boolean isCitizenOfIndia=true;
	int age=20;
	
	// simple if implementation of nested if
	if(isCitizenOfIndia) {
		
		if(age>=18) {
			System.out.println("Candidate is eligible to vote");
			
		}
		else  {
			System.out.println("Candidate is not eligible to vote");
			
		}
	}
	
}
}
