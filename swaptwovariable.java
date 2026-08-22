package java_basics;

public class swaptwovariable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1=10;
		int num2=20;
        int temp=0;
        
        temp=num1;
        num1=num2;
        num2=temp;
        	
        
        System.out.println("Num1 :"+num1);
        System.out.println("Num2 :"+num2);
        System.out.println("Using Another Method(without third variable:");
        
        num1=num1+num2;
        num2=num1-num2;
        num1=num1-num2;
        System.out.println("Num1 :"+num1);
        System.out.println("Num2 :"+num2);
        System.out.println("Using Another Method(without third variable:");
        
        num1=num1*num2;
        num2=num1/num2;
        num1=num1/num2;
        System.out.println("Num1 :"+num1);
        System.out.println("Num2 :"+num2);
        
        
        
        
	}

}
