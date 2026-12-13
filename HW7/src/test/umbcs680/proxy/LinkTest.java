package umbcs680.proxy;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll;

public class LinkTest {

    private static FileSystem fs;
    private static Directory root, hw01;
    private static File readme, build;
    private static Link rm;

    @BeforeAll
    public static void setUp() {
        fs = TestFixtureInitializer.createFS();
        root = fs.getRootDirs().get(0);
        hw01 = root.getSubDirectories().get(0);
        readme = root.getFiles().get(0);
        build = hw01.getFiles().get(0);
        rm = hw01.getLinks().get(0);
    }

    private String[] linkToStringArray(Link l) {
        return new String[] {l.getName(), String.valueOf(l.getSize()), l.getTime().toString()};
    }

    private String[] expected(String name, int size) {
        return new String[] {name, String.valueOf(size), TestFixtureInitializer.TIME.toString()};
    }

    @Test
    public void verifyLinkEquality_rm() {
        assertArrayEquals(expected("rm.md", 0), linkToStringArray(rm));
    }

    @Test
    public void verifyTarget() {
        assertSame(readme, rm.getTarget());
    }

    @Test
    public void verifyParent() {
        assertSame(hw01, rm.getParent());
    }

    @Test
    public void verifyGetLinks() {
        assertSame(rm, hw01.getLinks().get(0));
        assertEquals(1, hw01.getLinks().size());
    }

    @Test
    public void verifyLinkCanTargetFSIElements() {
        Link to_hw01 = new Link(null, "to_hw01", 0, TestFixtureInitializer.TIME, hw01);
        assertSame(hw01, to_hw01.getTarget());
        Link to_rm = new Link(null, "to_rm", 0, TestFixtureInitializer.TIME, rm);
        assertSame(rm, to_rm.getTarget());
    }
    

}