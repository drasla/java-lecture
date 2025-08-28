package lecture.chap03.controller;

import java.io.*;

public class BufferedController {
    public void inputByte() {
        // 파일에 있는 데이터를 바이트 기반으로 빠르게 읽어오기
        try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream("test.txt"))) {
            int value;
            while ((value = bis.read()) != -1) {
                System.out.print((char) value);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void outputByte() {
        try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream("test.txt", true))) {
            // 열려진 파일의 뒤에 쓰도록
            bos.write(65);
            byte[] bArr = "Hello World".getBytes();
            bos.write(bArr);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void inputChar() {
        try (BufferedReader br = new BufferedReader(new FileReader("test.txt"))) {
            String value;
            while ((value = br.readLine()) != null) {
                System.out.print(value);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void outputChar() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("test.txt", true))) {
            bw.write("Hello World");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
