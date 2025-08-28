package lecture.chap02.controller;

import java.io.FileReader;
import java.io.FileWriter;

public class CharController {
    public void fileSave() {
        // 데이터를 파일에 문자단위로 쓰기
        try (FileWriter fw = new FileWriter("test.txt")) {
            fw.write("Hello World");
            fw.write('0');
            fw.write('A');
            fw.write(65);
            fw.flush();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void fileOpen() {
        try (FileReader fr = new FileReader("test.txt")) {
            int value;
            while ((value = fr.read()) != -1) {
                System.out.print((char) value);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
