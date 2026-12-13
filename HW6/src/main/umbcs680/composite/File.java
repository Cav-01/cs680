package umbcs680.composite;

import java.time.LocalDateTime;

public class File extends FSIElement {
    
    public File(Directory parent, String name, int size, LocalDateTime time) {
        super(parent, name, size, time);
    }

    @Override
    public boolean isDirectory() { return false; }
}
