package umbcs680.util;
import umbcs680.fs.*;

import java.util.LinkedList;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class FileCrawlingVisitorTest {

    @Test
    public void crawlFromDirectory() {
        FileSystem fs = TestFixtureInitializer.createFS();
        Directory root = fs.getRootDirs().get(0);

        FileCrawlingVisitor visitor = new FileCrawlingVisitor();
        root.accept(visitor);

        LinkedList<File> files = visitor.getFiles();
        assertEquals(4, files.size());
        assertEquals("A.java", files.get(0).getName());
        assertEquals("B.java", files.get(1).getName());
        assertEquals("build.xml", files.get(2).getName());
        assertEquals("readme.md", files.get(3).getName());
    }
}