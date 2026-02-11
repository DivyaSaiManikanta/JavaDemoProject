package filehandlingKeywords;

import java.io.File;
import java.io.FileReader;

public class Filehandling 
{
   public static void readtextfile() throws Exception 
   {
	   File f =new File("./MyFiles/insurance.txt");   //file connection"
	   
	   try (FileReader fr = new FileReader(f)) {
		int r = fr.read();
		   
		   while(r!= -1)
		   {
			   System.out.print((char)r);
			   r = fr.read();
			   
		   }
	}


   }
   
   public static void main(String[]args) throws Exception
   {
	   readtextfile();
   }
   
}
