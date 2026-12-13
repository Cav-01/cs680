package umbcs680.composite;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll;

public class FileTest {

    private static FileSystem fs;
    private static Directory root, hw01, src;
    private static File readme, build, a, b;

    @BeforeAll
    public static void setUp() {
        fs = TestFixtureInitializer.createFS();
        root = fs.getRootDirs().get(0);
        hw01 = root.getSubDirectories().get(0);
        src = hw01.getSubDirectories().get(0);
        readme = root.getFiles().get(0);
        build = hw01.getFiles().get(0);
        a = src.getFiles().get(0);
        b = src.getFiles().get(1);
    }

    private String[] fileToStringArray(File f) {
        return new String[] {f.getName(), String.valueOf(f.getSize()), f.getTime().toString()};
    }

    private String[] expected(String name, int size) {
        return new String[] {name, String.valueOf(size), TestFixtureInitializer.TIME.toString()};
    }

    @Test
    public void verifyFileEquality_readme() {
        assertArrayEquals(expected("readme.md", 5), fileToStringArray(readme));
    }

    @Test
    public void verifyFileEquality_b() {
        assertArrayEquals(expected("B.java", 20), fileToStringArray(b));
    }

    @Test
    public void verifyParents() {
        assertSame(root, readme.getParent());
        assertSame(hw01, build.getParent());
        assertSame(src, a.getParent());
        assertSame(src, b.getParent());
    }
}