package scanner.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import scanner.CodeScanner;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Author - Bhavya Joshi
 * Date - 26/08/2025
 */
public class JavaCodeScanner implements CodeScanner {
    private static final Logger logger = LoggerFactory.getLogger(JavaCodeScanner.class);

    @Override
    public List<Path> scanForSourceFiles(Path projectRoot){
        logger.info("Scanning Project Directory : {}",projectRoot.getRoot());
        List<Path> javaFiles = new ArrayList<>();
        try{
            //DFS traversal of project directory from root
            Files.walk(projectRoot)
                    .filter(p -> p.toString().endsWith(".java"))
                    .forEach(javaFiles::add);

        logger.info("Finished Scanning Project directory ...");
        logger.info("Total Files Scanned : {}", javaFiles.size());

        }catch (IOException ex){
            logger.error("Exception While scanning Project Files : {}", ex.getMessage());
            ex.printStackTrace();
        }
        return javaFiles;
    }
}
