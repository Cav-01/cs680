package umbcs680.composite;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll;

public class DirectoryTest {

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
        assertEquals(2, hw01.countChildren());
        assertEquals(2, src.countChildren());
    }

    @Test
    public void verifyGetChildren() {
        assertSame(hw01, root.getChildren().get(0));
        assertEquals("build.xml", hw01.getChildren().get(1).getName());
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





















