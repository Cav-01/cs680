package umbcs680.composite;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeAll;

public class FileSystemTest {

    private static FileSystem fs;

    @BeforeAll
    public static void setUp() {
        fs = TestFixtureInitializer.createFS();
    }

    @Test
    public void verifySingleton() {
        assertSame(fs, FileSystem.getFileSystem());
    }

    @Test
    public void verifyGetRootDirs() {
        assertEquals(1, fs.getRootDirs().size());
        assertEquals("umbcs680", fs.getRootDirs().get(0).getName());
    }

    @Test
    public void verifyAppendRootDir() {
        Directory newDir = new Directory(null, "hw01", 0, TestFixtureInitializer.TIME);
        fs.appendRootDir(newDir);
        assertEquals(2, fs.getRootDirs().size());
        fs.getRootDirs().remove(newDir);
    }
}