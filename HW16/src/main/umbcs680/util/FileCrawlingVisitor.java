package umbcs680.util;
import umbcs680.fs.*;

import java.util.LinkedList;


public class FileCrawlingVisitor implements FSVisitor {

    private LinkedList<File> files = new LinkedList<>();

    @Override
    public void visit(Directory d) { return; }

    @Override
    public void visit(File f) { files.add(f); }

    @Override
    public void visit(Link l) { return; }

    public LinkedList<File> getFiles() { return files; }

}