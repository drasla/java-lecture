package lecture.chap02.run;

import lecture.chap02.controller.CharController;

public class Run {
    public static void main(String[] args) {
        CharController cc = new CharController();
        cc.fileSave();
        cc.fileOpen();
    }
}
