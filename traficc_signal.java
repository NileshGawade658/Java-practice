package java_basics;

public class traficc_signal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String Signal="GREEN";
		switch (Signal.toUpperCase())
		{
		case "RED":
			System.out.println("STOP : The Light is RED");
			break;
		case "GREEN":
			System.out.println("GO : The Light is green");
			break;
		case "YELLOW":
			System.out.println("GO Slowly : The Ligth is yellow");
			break;
		default:
		System.out.println("The Traffic signal is not working");
		

		}}

}
