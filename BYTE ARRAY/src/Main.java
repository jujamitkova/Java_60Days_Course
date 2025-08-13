import java.io.ByteArrayInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        FileOutputStream ss= new FileOutputStream("dsadsa");
       File ss = new File();
       ss.mkdirs()
        DataOutputStream dot=new DataOutputStream();
        dot.writeBytes();
        try {
            try
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        byte[] data={72,101,108,108,111};
        ByteArrayInputStream inputStream=null;
        inputStream=new ByteArrayInputStream(data);
        int b;
        while((b=inputStream.read())!=-1)
        {
            System.out.print((char)b);
        }
    }
}