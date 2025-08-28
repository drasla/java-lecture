package lecture.chap02.model.vo;

public class Mother extends Family {
    private String babyBirth;

    public Mother() {
    }

    public Mother(String name, double weight, int health, String babyBirth) {
        super(name, weight, health);
        this.babyBirth = babyBirth;
    }

    public String getBabyBirth() {
        return babyBirth;
    }

    public void setBabyBirth(String babyBirth) {
        this.babyBirth = babyBirth;
    }

    @Override
    public String toString() {
        return super.toString() + ", babyBirth : " + babyBirth;
    }

    @Override
    public void eat() {

    }
}
