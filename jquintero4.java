import java.util.Scanner;
//Jesse Quintero
//CSC -321
//Assignment #4

public class jquintero4
{
	public static void main(String args[])
	{
		Scanner keyboard = new Scanner(System.in);

		int option;


		System.out.println("What prompt would you like?");
		System.out.println("1");
		System.out.println("2");
		System.out.println("3");
		System.out.println("4");

		option = keyboard.nextInt();

		switch(option)
		{
			case 1:
				System.out.println("Hello There");
				break;
			case 2:
				System.out.println("I'm a computer");
				break;
			case 3:
				System.out.println("Yep, this is choice #3");
				break;
			case 4:
				System.out.println("Vroom Vroom");
				break;
			default:
				System.out.println("Error: Invalid Input");
				break;
		}
	}

}
