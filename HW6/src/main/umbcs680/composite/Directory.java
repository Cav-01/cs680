package umbcs680.composite;

import java.time.LocalDateTime;
import java.util.LinkedList;

public class Directory extends FSIElement {

    private LinkedList<FSIElement> children = new LinkedList<>();

    public Directory(Directory parent, String name, int size, LocalDateTime time) {
        super(parent, name, size, time);
    }

    public LinkedList<FSIElement> getChildren() { return this.children; }

    public void appendChild(FSIElement child) {
        this.children.add(child);
        child.setParent(this);
    }

    public int countChildren() { return children.size(); }

    public LinkedList<Directory> getSubDirectories() {
        LinkedList<Directory> subDirectories = new LinkedList<>();
        for (FSIElement e : children) {
            if (e.isDirectory()) {
                subDirectories.add((Directory) e);
            }
        }
        return subDirectories;
    }

    public LinkedList<File> getFiles() {
        LinkedList<File> files = new LinkedList<>();
        for (FSIElement e : children) {
            if (!e.isDirectory()) {
                files.add((File) e);
            }
        }
        return files;
    }

    public int getTotalSize() {
        int totalSize = 0;
        for (FSIElement e : children) {
            if (!e.isDirectory()) {
                totalSize += e.getSize();
            } else {
                totalSize += ((Directory) e).getTotalSize();
            }
        }
        return totalSize;
    }


    @Override
    public boolean isDirectory() { return true; }
}
