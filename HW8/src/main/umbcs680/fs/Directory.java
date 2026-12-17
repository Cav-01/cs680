package umbcs680.fs;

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

    public LinkedList<Link> getLinks() {
        LinkedList<Link> links = new LinkedList<>();
        for (FSIElement e : children) {
            if (e instanceof Link) {
                links.add((Link) e);
            }
        }
        return links;
    }

    public LinkedList<File> getFiles() {
        LinkedList<File> files = new LinkedList<>();
        for (FSIElement e : children) {
            if (e instanceof File) { // had to change this line to avoid links being treated as files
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

    @Override
    public void accept(FSVisitor v) {
        v.visit(this);
        for (FSIElement e :children) {
            e.accept(v);
        }
    }
}
