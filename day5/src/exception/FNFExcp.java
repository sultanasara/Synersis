package exception;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;

public class FNFExcp {

	public static void main(String[] args) {
//		Unhandled exception type FileNotFoundException
		// since this is checked excp so surround with try n catch
		
		try {
			FileOutputStream f= new FileOutputStream("C://Users//Sara Sultana//Desktop//test//demo.txt");
			
		} catch (FileNotFoundException e) {
			System.out.println("file is created");
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
	}
}
//created file