package lecture.list.model.compare;

import lecture.list.model.vo.Student;

import java.util.Comparator;

public class StudentComparator implements Comparator<Student> {
    @Override
    public int compare(Student o1, Student o2) {
        int scoreResult = ((Integer) o1.getScore()).compareTo(o2.getScore());
        if (scoreResult == 0) {
            return o2.getName().compareTo(o1.getName());
        } else {
            return scoreResult;
        }
    }
}