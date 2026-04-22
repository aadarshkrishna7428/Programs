import java.io.*;
class File {
    public static void main(String[] args) throws IOException {
        try {
            FileInputStream f = new FileInputStream("/Users/aadarshkrishna/Desktop/Aadarsh.txt");
            int i;
            while((i = f.read())!= -1)
            {
                System.out.print((char)i);
            }
        } 
        catch (FileNotFoundException e) {
            System.out.println("File not Found");
        }
    }
}
