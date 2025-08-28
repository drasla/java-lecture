package lecture.chap01.model.vo;

public class Parent {
    private int x;
    private int y;

    public Parent() {

    }

    public Parent(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return this.x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return this.y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void print() {
        System.out.println("부모의 값 x :" + getX() + ", 부모의 값 y: " + getY());
    }

}
