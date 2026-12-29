import java.io.IOException;

public class Throws {

    static  void readData() throws IOException{
    
         throw new IOException("unable to read data");
     
    }
    public static void main(String[] args) {
        try{
            readData();
        }catch(IOException e){
            System.out.println(e.getMessage());
        }

    }
}
