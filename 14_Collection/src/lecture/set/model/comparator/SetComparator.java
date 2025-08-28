package lecture.set.model.comparator;

import java.util.Comparator;

public class SetComparator implements Comparator<String> {
    @Override
    public int compare(String o1, String o2) {
        return -o1.compareTo(o2);
    }
}
