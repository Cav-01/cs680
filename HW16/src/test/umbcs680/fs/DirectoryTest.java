package umbcs680.fs;

import umbcs680.util.*;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll;

import java.util.List;
import java.util.ArrayList;

import java.util.Comparator;

public class DirectoryTest {


    // lambda expressions:

    private final Comparator<FSIElement> alphabeticalComparator =
            (e1, e2) -> e1.getName().compareTo(e2.getName());

    private final Comparator<FSIElement> reverseAlphabeticalComparator =
            (e1, e2) -> e2.getName().compareTo(e1.getName());

    private final Comparator<FSIElement> sizeComparator =
            (e1, e2) -> Integer.compare(e1.getSize(), e2.getSize());


    private static FileSystem fs;
    private static Directory root, hw01, src;

    @BeforeAll
    public static void setUp() {
        fs = TestFixtureInitializer.createFS();
        root = fs.getRootDirs().get(0);
        hw01 = root.getSubDirectories().get(0);
        src = hw01.getSubDirectories().get(0);
    }

    private String[] dirToStringArray(Directory d) {
        return new String[] {d.getName(), String.valueOf(d.getSize()), d.getTime().toString()};
    }

    private String[] expected(String name) {
        return new String[] {name, "0", TestFixtureInitializer.TIME.toString()};
    }

    // helper for comparator test setup
    private Directory createSortingDirectory() {
        Directory master = new Directory(null, "Master", 0, TestFixtureInitializer.TIME);
        master.appendChild(new Directory(null, "F", 0, TestFixtureInitializer.TIME));
        master.appendChild(new Directory(null, "D", 0, TestFixtureInitializer.TIME));
        master.appendChild(new File(null, "A", 20, TestFixtureInitializer.TIME));
        master.appendChild(new File(null, "E", 10, TestFixtureInitializer.TIME));
        master.appendChild(new Link(null, "C", 0, TestFixtureInitializer.TIME, null));
        master.appendChild(new Link(null, "B", 0, TestFixtureInitializer.TIME, null));
        return master;
    }

    // helper for string-list equality assertions in comparator tests.
    // "List<? extends FSIElement>" is for making a string list exclusive to one type of FSIElement at a time
    private ArrayList<String> names(List<? extends FSIElement> elements) {
        ArrayList<String> result = new ArrayList<>();

        elements.forEach( (FSIElement e) -> {
            result.add(e.getName());
        }
        );

        return result;
    }

    // comparator tests

    @Test
    public void getChildrenDefaultsToAlphabeticalComparator() {
        assertEquals(List.of("A", "B", "C", "D", "E", "F"),
                names(createSortingDirectory().getChildren()));
    }

    @Test
    public void getChildrenReverseAlphabeticalComparator() {
        assertEquals(List.of("F", "E", "D", "C", "B", "A"),
                names(createSortingDirectory().getChildren(reverseAlphabeticalComparator)));
    }

    @Test
    public void getChildrenSizeComparator() {
        assertEquals(List.of("B", "C", "D", "F", "E", "A"),
                names(createSortingDirectory().getChildren(sizeComparator)));
    }

    @Test
    public void getFilesWithComparators() {
        Directory master = createSortingDirectory();
        assertEquals(List.of("E", "A"), names(master.getFiles(sizeComparator)));
        assertEquals(List.of("A", "E"), names(master.getFiles())); // default (alphabetical)
        assertEquals(List.of("E", "A"), names(master.getFiles(reverseAlphabeticalComparator)));
    }

    @Test
    public void getSubDirectoriesWithComparators() {
        Directory master = createSortingDirectory();
        assertEquals(List.of("F", "D"), names(master.getSubDirectories(reverseAlphabeticalComparator)));
        assertEquals(List.of("D", "F"), names(master.getSubDirectories()));
        assertEquals(List.of("D", "F"), names(master.getSubDirectories(sizeComparator)));
    }

    @Test
    public void getLinksWithComparator() {
        Directory master = createSortingDirectory();
        assertEquals(List.of("B", "C"), names(master.getLinks(sizeComparator)));
        assertEquals(List.of("C", "B"), names(master.getLinks(reverseAlphabeticalComparator)));
        assertEquals(List.of("B", "C"), names(master.getLinks()));
    }


    // tests from previous HW assignment

    @Test
    public void directoryEqualsRootDirectory_root() {
        assertArrayEquals(expected("umbcs680"), dirToStringArray(root));
    }

    @Test
    public void directoryEqualsLeafDirectory_src() {
        assertArrayEquals(expected("src"), dirToStringArray(src));
    }

    @Test
    public void verifyParents() {
        assertNull(root.getParent());
        assertSame(root, hw01.getParent());
        assertSame(hw01, src.getParent());
    }

    @Test
    public void verifyCountChildren() {
        assertEquals(2, root.countChildren());
        assertEquals(3, hw01.countChildren());
        assertEquals(2, src.countChildren());
    }

    @Test
    public void verifyGetChildren() {
        assertSame(hw01, root.getChildren().get(0));
        assertEquals("build.xml", hw01.getChildren().get(0).getName());
    }

    @Test
    public void verifyGetSubDirectories() {
        assertEquals(1, root.getSubDirectories().size());
        assertSame(hw01, root.getSubDirectories().get(0));
        assertEquals(0, src.getSubDirectories().size());
    }

    @Test
    public void verifyGetFiles() {
        assertEquals(1, root.getFiles().size());
        assertEquals(2, src.getFiles().size());
    }

    @Test
    public void verifyGetTotalSize() {
        assertEquals(43, root.getTotalSize());
    }

    @Test
    public void verifyAppendChildSetsParent() {
        Directory D = new Directory(null, "D", 0, TestFixtureInitializer.TIME);
        File F = new File(null, "F", 3, TestFixtureInitializer.TIME);
        D.appendChild(F);
        assertSame(D, F.getParent());
    }
}















