package ExceptionHandling;
import java.io.*;
public class Demo5 {
	static void readFile() throws IOException{
		FileReader file=new FileReader("student.txt");
		file.close();
	}
	public static void main(String[] args) {
		try {
			readFile();
		}
		catch(IOException e) {
			System.out.println("file error");
		}
	}

}
