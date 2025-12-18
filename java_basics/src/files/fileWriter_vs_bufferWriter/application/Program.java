package files.fileWriter_vs_bufferWriter.application;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Program {

	public static void main(String[] args) {

		String[] lines = new String[] { "Good morning", "Good afternoon", "Good night" };

		String path = "c:\\temp\\out.txt";

//		try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {   // recria o arquivo e escreve por cima
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(path, true))) { // colocando o true, ele mantem o que
																					// tinha, e escreve na sequencia
			for (String line : lines) {
				bw.write(line);
				bw.newLine();
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
