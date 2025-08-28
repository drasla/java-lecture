package practice.file.model.dao;

import java.io.*;

public class FileDAO {
    public boolean checkName(String file) {
        File f = new File(file);
        return f.exists();
    }

    public void fileSave(String file, String s) {
        try (FileWriter fw = new FileWriter(file);) {
            fw.write(s);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String fileOpen(String file) {
        String content = "";
        try (FileReader fr = new FileReader(file);) {
            int value;
            while ((value = fr.read()) != -1) {
                content += (char) value;
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e1) {
            e1.printStackTrace();
        }

        return content;
    }

    public void fileEdit(String file, String s) {
        try (FileWriter fw = new FileWriter(file, true);) {
            fw.write(s);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}