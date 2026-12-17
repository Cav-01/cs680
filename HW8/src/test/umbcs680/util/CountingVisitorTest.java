package umbcs680.util;
import umbcs680.fs.*;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CountingVisitorTest {

    @Test
    public void countFromDirectory() {
        FileSystem fs = TestFixtureInitializer.createFS();
        Directory root = fs.getRootDirs().get(0);

        CountingVisitor visitor = new CountingVisitor();
        root.accept(visitor);

        assertEquals(3, visitor.getDirCount());
        assertEquals(4, visitor.getFileCount());
        assertEquals(1, visitor.getLinkCount());
    }

    @Test
    public void countFromSingleFile() {
        FileSystem fs = TestFixtureInitializer.createFS();
        Directory root = fs.getRootDirs().get(0);

        CountingVisitor visitor = new CountingVisitor();
        root.getFiles().get(0).accept(visitor);

        assertEquals(0, visitor.getDirCount());
        assertEquals(1, visitor.getFileCount());
        assertEquals(0, visitor.getLinkCount());
    }
}