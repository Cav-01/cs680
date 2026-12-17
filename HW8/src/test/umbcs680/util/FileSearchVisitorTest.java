package umbcs680.util;
import umbcs680.fs.*;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class FileSearchVisitorTest {

    @Test
    public void searchForExistingFile() {

        FileSystem fs = TestFixtureInitializer.createFS();
        Directory root = fs.getRootDirs().get(0);

        FileSearchVisitor visitor = new FileSearchVisitor("build.xml");
        root.accept(visitor);

        assertEquals(1, visitor.getFoundFiles().size());
        assertEquals("build.xml", visitor.getFoundFiles().get(0).getName());
    }

    @Test
    public void searchForNonexistentfile() {
        FileSystem fs = TestFixtureInitializer.createFS();
        Directory root = fs.getRootDirs().get(0);

        FileSearchVisitor visitor = new FileSearchVisitor("Z.java");
        root.accept(visitor);

        assertEquals(0, visitor.getFoundFiles().size());
    }

    @Test
    public void nonFileElementsAreNotAppendedToList() {
        FileSystem fs = TestFixtureInitializer.createFS();
        Directory root = fs.getRootDirs().get(0);

        FileSearchVisitor visitor = new FileSearchVisitor("rm.md");
        root.accept(visitor);

        assertEquals(0, visitor.getFoundFiles().size());
    }

}