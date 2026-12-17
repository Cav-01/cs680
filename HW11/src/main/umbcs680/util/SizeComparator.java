package umbcs680.util;
import umbcs680.fs.*;

import java.util.Comparator;

public class SizeComparator implements Comparator<FSIElement> {

    @Override
    public int compare(FSIElement e1, FSIElement e2) {
        return Integer.compare(e1.getSize(), e2.getSize());
    }
}