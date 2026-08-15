package StringsFunctions;

import java.io.FileWriter;
import java.io.IOException;

public class writefile {
    public static void main(String[] args) {
        String filepath =  "C:\\Users\\DELL\\Downloads\\justfortest.txt";
        try(FileWriter writerr = new FileWriter(filepath)) {
            writerr.write("""
                brooo, tomorrows paper will not be cancelled
                so, dont wast time just go and study because tomorrow is the dinal paper
                you know final paper its important                    
                    """);
            System.out.println("File has been written");
        } catch (IOException e) {
            System.out.println("could not write file");
        }
    }
}
