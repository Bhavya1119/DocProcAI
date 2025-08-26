package scanner;

import java.nio.file.Path;
import java.util.List;

/**
 * Author - Bhavya Joshi
 * Date - 26/08/2025
 */
public interface CodeScanner {
    List<Path> scanForSourceFiles(Path projectRoot);
}
