package umbcs680.fs;

public interface FSVisitor {

    void visit(Link link);
    void visit(Directory dir);
    void visit(File file);
}

