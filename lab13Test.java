import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class lab13Test {
    lab13 lab;
    Integer[] expectedResult1;
    Integer[] expectedResult2;
    Integer[] expectedResult3;
    String inputFilename = "lab13_input_data.txt";
    String expectedResultsFilename = "lab13_expected_results.txt";

    @BeforeEach
    public void setUp() {
        lab = new lab13();
        lab.readData(inputFilename);

        ArrayList<Integer> r1 = new ArrayList<>();
        ArrayList<Integer> r2 = new ArrayList<>();
        ArrayList<Integer> r3 = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(expectedResultsFilename))) {
            String line;
            int section = 0;

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.length() == 0) {
                    continue;
                }
                if (line.equalsIgnoreCase("result1")) {
                    section = 1;
                    continue;
                }
                if (line.equalsIgnoreCase("result2")) {
                    section = 2;
                    continue;
                }
                if (line.equalsIgnoreCase("result3")) {
                    section = 3;
                    continue;
                }
                int value = Integer.parseInt(line);
                if (section == 1) {
                    r1.add(value);
                } else if (section == 2) {
                    r2.add(value);
                } else if (section == 3) {
                    r3.add(value);
                }
            }
        } catch (Exception e) {
            System.out.println(e.toString());
            System.exit(0);
        }

        expectedResult1 = r1.toArray(new Integer[0]);
        expectedResult2 = r2.toArray(new Integer[0]);
        expectedResult3 = r3.toArray(new Integer[0]);
    }

    @Test
    public void testGetTotalCount() {
        assertEquals(1000L, lab.getTotalCount());
    }

    @Test
    public void testGetOddCount() {
        assertEquals(507L, lab.getOddCount());
    }

    @Test
    public void testGetEvenCount() {
        assertEquals(493L, lab.getEvenCount());
    }

    @Test
    public void testGetDistinctGreaterThanFiveCount() {
        assertEquals(94L, lab.getDistinctGreaterThanFiveCount());
    }

    @Test
    public void testGetResult1() {
        assertArrayEquals(expectedResult1, lab.getResult1());
    }

    @Test
    public void testGetResult2() {
        assertArrayEquals(expectedResult2, lab.getResult2());
    }

    @Test
    public void testGetResult3() {
        assertArrayEquals(expectedResult3, lab.getResult3());
    }
}
