package umbcs680.util;
import umbcs680.fs.*;

import java.util.LinkedList;


public class FileSearchVisitor implements FSVisitor {

    private LinkedList<File> foundFiles = new LinkedList<>();
    private String desiredFile;

    public FileSearchVisitor(String fileName) {
        this.desiredFile = fileName;
    }

    @Override
    public void visit(Directory d) { return; }

    @Override
    public void visit(File tf) {
        if (tf.getName().equals(desiredFile)) {
            foundFiles.add(tf);
        }
    }

    @Override
    public void visit(Link l) { return; }

    public LinkedList<File> getFoundFiles() { return foundFiles; }
}