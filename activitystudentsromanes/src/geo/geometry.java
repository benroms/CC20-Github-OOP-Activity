package geo;

import java.util.Scanner;

public class geometry {

		
		public static void main(String[] args)
		{
			Scanner input = new Scanner(System.in);
			
			String boxColor = input.next();
			
			boxColor = boxColor.toLowerCase();
			
			switch(boxColor)
			{
				case "red":
					System.out.println(1);
					break;
				case "green":
					System.out.println(2);
					break;
				case "black":
					System.out.println(3);
					break;
			}
		}
	}
