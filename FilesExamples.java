import java.io.*;

class FilesExamples {
    public static void main(String[] args) {
        File file = new File("demo.txt");
        try {
            if (file.createNewFile()) {
                System.out.println("File " + file.getName() + " created successfully!!!");
            } else {
                System.out.println("File " + file.getName() + " already exists");
            }
        } catch (IOException e) {
            System.out.println("Issue while creating file");
        }
        // java.io.File represents a path, not a stream, so it has no close() method.
        // No action needed to close here.

    }
}
