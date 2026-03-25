package java_basics;

public class grade_calculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		float marks=35f;
		if(marks>=91)
		{
			System.out.println("Grade A");
		}else if(marks>=80 && marks<=90)
		{
			System.out.println("Grade B");
		}
		else if(marks >=70 && marks<80)
		{
			System.out.println("Grade C");
		}
		else if(marks >=35)
		{
			System.out.println("Pass");
		}
		else
		{
			System.out.println("Fail");
		}

	}

}
