package umbcs680.fs;

import umbcs680.util.*;

import java.time.LocalDateTime;
import java.util.LinkedList;

import java.util.Comparator;
import java.util.Collections;

public class Directory extends FSIElement {

    private LinkedList<FSIElement> children = new LinkedList<>();

    public Directory(Directory parent, String name, int size, LocalDateTime time) {
        super(parent, name, size, time);
    }

    // default sorting order is aplhabetical, i.e. a lambda expression
    private static final Comparator<FSIElement> ALPHABETICAL_ORDER =
                                    (e1, e2) -> e1.getName().compareTo(e2.getName());

    public void appendChild(FSIElement child) {
        this.children.add(child);
        child.setParent(this);

        // the appended child is sorted properly.
        Collections.sort(this.children, ALPHABETICAL_ORDER);
    }

    // children are sorted alphabetically by default, but clients can choose their
    // preferred sorting policy.
    public LinkedList<FSIElement> getChildren() { return getChildren(ALPHABETICAL_ORDER); }

    public LinkedList<FSIElement> getChildren(Comparator<FSIElement> comparator) {
        LinkedList<FSIElement> sorted = new LinkedList<>(children);
        Collections.sort(sorted, comparator);
        return sorted;
    }


    public int countChildren() { return children.size(); }


    public LinkedList<Directory> getSubDirectories() { return getSubDirectories(ALPHABETICAL_ORDER); }

    public LinkedList<Directory> getSubDirectories(Comparator<FSIElement> comparator) {
        LinkedList<Directory> subDirectories = new LinkedList<>();

        getChildren(comparator).forEach( (FSIElement e) -> {
            if (e.isDirectory()) {
                subDirectories.add((Directory) e);
            }
        });

        return subDirectories;
    }


    public LinkedList<Link> getLinks() { return getLinks(ALPHABETICAL_ORDER); }

    public LinkedList<Link> getLinks(Comparator<FSIElement> comparator) {
        LinkedList<Link> links = new LinkedList<>();

        getChildren(comparator).forEach( (FSIElement e) -> {
            if (e instanceof Link) {
                links.add((Link) e);
            }
        });

        return links;
    }

    public LinkedList<File> getFiles() { return getFiles(ALPHABETICAL_ORDER); }

    public LinkedList<File> getFiles(Comparator<FSIElement> comparator) {
        LinkedList<File> files = new LinkedList<>();

        getChildren(comparator).forEach( (FSIElement e) -> {
            if (e instanceof File) {
                files.add((File) e);
            }
        });

        return files;
    }

    public int getTotalSize() {

        int[] totalSize = {0};

        children.forEach( (FSIElement e) -> {
            if (!e.isDirectory()) {
                totalSize[0] += e.getSize();
            } else {
                totalSize[0] += ((Directory) e).getTotalSize();
            }
        });
        return totalSize[0];
    }


    @Override
    public boolean isDirectory() { return true; }

    @Override
    public void accept(FSVisitor v) {
        v.visit(this);

        children.forEach( (FSIElement e) -> e.accept(v) );
    }
}
