package lecture.list.model.compare;

import lecture.list.model.vo.Student;

import java.util.Comparator;

public class ScoreComparator implements Comparator<Student> {
    @Override
    public int compare(Student o1, Student o2) {
        Integer s1 = o1.getScore();
        Integer s2 = o2.getScore();
        return -s1.compareTo(s2);
    }
}