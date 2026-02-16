import java.io.*;
public class PersonalDiary {
    public void writeNote(String fileName, String note) {
        File file = new File(fileName);
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
            try (FileWriter fw = new FileWriter(file, true);
                 BufferedWriter bw = new BufferedWriter(fw)) {
                bw.write(note);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error: Could not save note.");
        }
    }
    public void createBackup(String sourceFile, String backupFile) {
        try (BufferedReader br = new BufferedReader(new FileReader(sourceFile));
             BufferedWriter bw = new BufferedWriter(new FileWriter(backupFile))) {

            String line;
            while ((line = br.readLine()) != null) {
                bw.write(line);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error: Could not save note.");
        }
    }
    public static void main(String[] args) {
        PersonalDiary diary = new PersonalDiary();
        String fileName = "my_diary.txt";
        diary.writeNote(fileName, "Entry 1: Today I started learning Java File I/O.");
        diary.writeNote(fileName, "Entry 2: It was a bit confusing, but I'm getting the hang of it.");
        diary.writeNote(fileName, "Entry 3: I successfully created and copied a file!");
        diary.createBackup("my_diary.txt", "diary_backup.txt");
    }
}
