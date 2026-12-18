package umbcs680.util;
import umbcs680.fs.*;

public class CountingVisitor implements FSVisitor {

    private int dirCount = 0;
    private int fileCount = 0;
    private int linkCount = 0;

    @Override
    public void visit(Directory d) { dirCount++; }

    @Override
    public void visit(File f) { fileCount++; }

    @Override
    public void visit(Link l) { linkCount++; }

    public int getDirCount() { return dirCount; }
    public int getFileCount() { return fileCount; }
    public int getLinkCount() { return linkCount; }

}