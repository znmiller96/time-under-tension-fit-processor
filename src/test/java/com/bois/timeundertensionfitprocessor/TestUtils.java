package com.bois.timeundertensionfitprocessor;

import com.bois.timeundertensionfitprocessor.utils.Utils;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class TestUtils {

    private static final String UTILS_TEST_FILE_NAME = "src/test/resources/fit_files/UtilsTestFile.txt";
    private static final String UTILS_TEST_FILE_DIRECTORY = "src/test/resources/fit_files";
    private static final String UTILS_TEST_PROCESSED_FILE_DIRECTORY = "src/test/resources/processed_fit_files";

    @BeforeEach
    public void setup() {
        try {
            File myObj = new File(UTILS_TEST_FILE_NAME);
            if (myObj.createNewFile()) {
                System.out.println("File created: " + myObj.getName());
            } else {
                System.out.println("File already exists.");
            }
        } catch (IOException e) {
            System.out.println("An error occurred.");
        }
        try {
            FileWriter myWriter = new FileWriter(UTILS_TEST_FILE_NAME);
            myWriter.write("This is a test file for the Utils class");
            myWriter.close();
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred.");
        }
    }

    @AfterEach
    public void breakdown() {
        File myObj = new File(UTILS_TEST_FILE_NAME);
        if (myObj.delete()) {
            System.out.println("Deleted the file: " + myObj.getName());
        } else {
            System.out.println("Failed to delete the file.");
        }
    }

    @Test
    public void testGetFitFileNames() {
        Set<String> fileNames = Utils.getFitFileNames(UTILS_TEST_FILE_DIRECTORY);

        assertTrue(fileNames.contains("UtilsTestFile.txt"));
    }

    @Test
    public void testMoveSuccessfulFitFiles() {
        //TODO move successful fit files to processed_fit_files directory

        boolean result = Utils.moveSuccessfulFitFiles("UtilsTestFile.txt", UTILS_TEST_FILE_DIRECTORY, UTILS_TEST_PROCESSED_FILE_DIRECTORY);

        assertTrue(result);
    }

}
