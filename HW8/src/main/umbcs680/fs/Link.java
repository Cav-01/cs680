package umbcs680.fs;

import java.time.LocalDateTime;

public class Link extends FSIElement {

    private FSIElement target;

    public Link(Directory parent, String name, int size, LocalDateTime time, FSIElement target) {
        super(parent, name, 0, time);
        this.target = target;
    }

    public FSIElement getTarget() { return this.target; }

    @Override
    public boolean isDirectory() { return false; }

    @Override
    public void accept(FSVisitor v) { v.visit(this); }

}