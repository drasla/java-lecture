package lecture.chap01.run;

import lecture.chap01.controller.ByteController;

public class Run {
    public static void main(String[] args) {
        ByteController bc = new ByteController();
        bc.fileSave();
        bc.fileOpen();
    }
}
