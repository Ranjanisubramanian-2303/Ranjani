package filehandling;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class f1 {
public static void main(String[] args) throws IOException {
	File f= new File("First.txt");
	FileWriter fw = new FileWriter(f);
	BufferedWriter bw = new BufferedWriter(fw);
	bw.write("My");
	bw.newLine();
	bw.write("name");
	bw.newLine();
	bw.write("is");
	bw.newLine();
	bw.write("Ranjani");
	bw.newLine();
	bw.close();
}
}
