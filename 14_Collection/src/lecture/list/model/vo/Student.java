package lecture.list.model.vo;

public class Student implements Comparable<Student> {
    private String name;
    private int score;

    public Student() {
    }

    public Student(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    @Override
    public String toString() {
        return name + "(" + score + "점)";
    }

//    @Override
//    public boolean equals(Object obj) {
//        if (obj instanceof Student) {
//            Student s = (Student) obj;
//            return this.name.equals(s.name);
//        }
//        return false;
//    }
//
//    @Override
//    public int hashCode() {
//        final int prime = 31;
//        int result = 1;
//        result = prime * result + ((name == null) ? 0 : name.hashCode());
//        result = prime * result + score;
//        return result;
//    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;

        Student other = (Student) obj;
        return this.name.equals(other.name) && this.score == other.score;
    }

    @Override
    public int compareTo(Student other) {
//         name 오름차순
//        return name.compareTo(other.name);
//        score 오름차순
        return Integer.compare(score, other.score);
    }
}