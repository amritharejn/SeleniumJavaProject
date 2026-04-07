import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class dataDriven {

    public static void main (String[] args) throws IOException {
        FileInputStream fs=new FileInputStream("C://Users//MANURAJ//OneDrive//Desktop");
        XSSFWorkbook wb= new XSSFWorkbook(fs);

    }
}
