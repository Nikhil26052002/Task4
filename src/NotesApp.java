import java.io.*;
import java.util.Scanner;
public class NotesApp {
	private static final String FILE_NAME="notes.text";
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int ch;
		do {
			System.out.println("\nNotes App Menu: ");
			System.out.println("1. Add Note");
			System.out.println("2. View Notes");
			System.out.println("3. Exit");
			System.out.println("Enter Choice: ");
			ch=s.nextInt();
			s.nextLine();
			switch(ch) {
			case 1:
				System.out.print("Enter your note: ");
				String note=s.nextLine();
				addNote(note);
				break;
			case 2:
				viewNotes();
				break;
			case 3:
				System.out.println("Exiting Notes App.");
				break;
			default:
				System.out.println("Invalid Choice.");
			}
			
		}while(ch!=3);
		s.close();
	}
	public static void addNote(String note) {
		try(FileWriter fw=new FileWriter(FILE_NAME,true)){
			fw.write(note + "\n");
			System.out.println("Note added Sucessfully.");
		}
		catch(IOException e) {
			System.out.println("Error writing to file: "+e.getMessage());
			logException(e);
		}
	}
	public static void viewNotes() {
		File file=new File(FILE_NAME);
		if(!file.exists()) {
			System.out.println("No notes found.");
			return;
		}
		System.out.println("\nYour Notes: ");
		try(BufferedReader br=new BufferedReader(new FileReader(FILE_NAME))){
			String line;
			while((line = br.readLine())!=null) {
				System.out.println("- "+line);
			}
		}
		catch(IOException e) {
			System.out.println("Error reading file: "+e.getMessage());
			logException(e);
		}
	}
	private static void logException(Exception e) {
		try(FileWriter log=new FileWriter("error_log.txt",true)){
			log.write("Exception: "+e.toString()+"\n");
		}
		catch(IOException ioException) {
			System.out.println("Failed to write to log file.");
		}
	}
	

}
