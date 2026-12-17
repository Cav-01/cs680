package umbcs680.util;
import umbcs680.fs.*;

import java.util.Comparator;

public class ReverseAlphabeticalComparator implements Comparator<FSIElement> {

    @Override
    public int compare(FSIElement e1, FSIElement e2) {
        return e2.getName().compareTo(e1.getName());
    }

}