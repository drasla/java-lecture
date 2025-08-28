package lecture.chap02.model.vo;

public class Baby extends Family {
    public Baby() {
    }

    public Baby(String name, double weight, int health) {
        super(name, weight, health);
    }

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    public void eat() {

    }
}
