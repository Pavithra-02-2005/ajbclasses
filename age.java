package day5;

import java.util.Scanner;

public class age {

	public static void main(String[] args) {
		String gender ="Female";
		int age=19;
		if(gender=="male") {
			if(age>=21)
			{
				System.out.println("eligible to get marry");
			}
			else
			{
				System.out.println("please wait you are not eligiblr");
			}
		}
	  else
	  {
		  if(gender=="female")
		  {
			  if(age>=18)
			  {
				  System.out.println("eligible to get marry");
			  }
			  else
			  {
				  System.out.println("please wait");
			  }
		  }
			

	}

}
}