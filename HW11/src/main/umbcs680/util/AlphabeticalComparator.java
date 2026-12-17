package umbcs680.util;
import umbcs680.fs.*;

import java.util.Comparator;

public class AlphabeticalComparator implements Comparator<FSIElement> {

    @Override
    public int compare(FSIElement e1, FSIElement e2) {
        return e1.getName().compareTo(e2.getName());
    }

}