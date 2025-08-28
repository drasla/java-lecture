package lecture.chap01.model.vo;

public class Child1 extends Parent {
    private int z;

    public Child1() {

    }

    public Child1(int x, int y, int z) {
        super(x, y);
        this.z = z;
    }

    public int getZ() {
        return z;
    }

    public void setZ(int z) {
        this.z = z;
    }

    public void printChild1() {
        System.out.println("x : " + getX() + ", y : " + getY() + ", z : " + getZ());
    }

    @Override
    public void print() {
        System.out.println("child1");
    }
}
