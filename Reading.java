package IOStream;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Reading {
    public static void main(String[] args){
        FileInputStream input = null;
        FileOutputStream output = null;
        try{
            input = new FileInputStream("text.txt");
            output = new FileOutputStream("Out.txt");
            int n;
            while((n=input.read())!=-1){
                output.write(n);
            }
        }
        catch (IOException e){
            System.out.println("Error caught");
        }
    }
}
