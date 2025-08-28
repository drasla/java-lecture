package lecture.chap01.controller;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class ByteController {
    public void fileOpen() {
        try {
            FileInputStream fis = new FileInputStream("test.txt");
//            int data = fis.read();
//            System.out.println((char) data);

//            File file = new File("test.txt");
//            byte[] data = new byte[(int) file.length()];
//
//            int len = fis.read(data);
//            System.out.println(new String(data, 0, len));
//            fis.close();

            int value;
            while ((value = fis.read()) != -1) {
                System.out.print((char) value);
            }

            while (true) {
                int value2 = fis.read();
                if (value2 == -1) {
                    break;
                }
                System.out.print((char) value2);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public void fileSave() {
        FileOutputStream fos = null;

        try {
            fos = new FileOutputStream("test.txt");
            fos.write("Hello World".getBytes());
            fos.close();

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                fos.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
