package umbcs680.fs;

import java.time.LocalDateTime;

public abstract class FSIElement {
    
    protected String name;
    protected int size;
    protected LocalDateTime time;
    protected Directory parent;

    public FSIElement(Directory parent, String name, int size, LocalDateTime time) {
        this.parent = parent;
        this.name = name;
        this.size = size;
        this.time = time;
    }

    public Directory getParent() { return this.parent; }
    public void setParent(Directory parent) { this.parent = parent; }

    public String getName() { return this.name; }
    public void setName(String name) { this.name = name; }

    public int getSize() { return this.size; }
    public void setSize(int size) { this.size = size; }

    public LocalDateTime getTime() { return this.time; }
    public void setTime(LocalDateTime time) { this.time = time; }

    public abstract boolean isDirectory();

    public abstract void accept(FSVisitor v);
    
}