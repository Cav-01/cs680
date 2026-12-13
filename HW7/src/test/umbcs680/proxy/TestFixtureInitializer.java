package umbcs680.proxy;

import java.time.LocalDateTime;

public class TestFixtureInitializer {

    public static final LocalDateTime TIME = LocalDateTime.of(2026, 11, 26, 10, 0);

    public static FileSystem createFS() {
        FileSystem fs = FileSystem.getFileSystem();
        fs.getRootDirs().clear(); // singleton shared across test classes is cleared

        Directory umbcs680 = new Directory(null, "umbcs680", 0, TIME);
        Directory hw01 = new Directory(null, "hw01", 0, TIME);
        Directory src = new Directory(null, "src", 0, TIME);
        File A = new File(null, "A.java", 10, TIME);
        File B = new File(null, "B.java", 20, TIME);
        File build = new File(null, "build.xml", 8, TIME);
        File readMe = new File(null, "readme.md", 5, TIME);

        Link rm = new Link(null, "rm.md", 0, TIME, readMe);

        src.appendChild(A);
        src.appendChild(B);
        hw01.appendChild(src);
        hw01.appendChild(build);
        umbcs680.appendChild(hw01);
        umbcs680.appendChild(readMe);

        hw01.appendChild(rm);

        fs.appendRootDir(umbcs680);
        return fs;
    }
}