package model;

import java.util.Scanner;

public class Test {
	
	public static void main (String[]args) {
		Etudiant etudiant1 = new Etudiant("",30,18.5,"Nabeul");
		//etudiant1.info();
		Scanner scan = new Scanner(etudiant1.getNom()+" "+etudiant1.getAge()+" "+etudiant1.getMoyenne()+" "+etudiant1.getAdresse()) ;
		String line = scan.nextLine();
		System.out.println(line);		
		Etudiant etudiant2 = new Etudiant("",28,20,"Tunis");
		etudiant2.info();
	}

}
