package es.uclm.esi.iso2.student;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

/**
 * Test cases designed by Pair 3 (Step 2), implemented by Pair 1 (Step 3):
 * Luis Dueñas Recuero and Hamdi Alnaqeeb.
 */
class StudentTest {

    @ParameterizedTest(name = "Each use {index}: GPA={0} income={1} distance={2} siblings={3} disability={4} -> {5}")
    @CsvFileSource(resources = "/each-use.csv", numLinesToSkip = 1)
    @DisplayName("Each use (section 6)")
    void eachUse(double gpa, int income, double distance, int siblings, double disability, String expected) {
        assertRow(gpa, income, distance, siblings, disability, expected);
    }

    @ParameterizedTest(name = "Pairwise {index}: GPA={0} income={1} distance={2} siblings={3} disability={4} -> {5}")
    @CsvFileSource(resources = "/pairwise.csv", numLinesToSkip = 1)
    @DisplayName("Pairwise (section 7)")
    void pairwise(double gpa, int income, double distance, int siblings, double disability, String expected) {
        assertRow(gpa, income, distance, siblings, disability, expected);
    }

    @ParameterizedTest(name = "Decision {index}: GPA={0} income={1} distance={2} siblings={3} disability={4} -> {5}")
    @CsvFileSource(resources = "/decision.csv", numLinesToSkip = 1)
    @DisplayName("Decision coverage (section 8)")
    void decisionCoverage(double gpa, int income, double distance, int siblings, double disability, String expected) {
        assertRow(gpa, income, distance, siblings, disability, expected);
    }

    @ParameterizedTest(name = "MC/DC {index}: GPA={0} income={1} distance={2} siblings={3} disability={4} -> {5}")
    @CsvFileSource(resources = "/mcdc.csv", numLinesToSkip = 1)
    @DisplayName("MC/DC (section 9)")
    void mcdc(double gpa, int income, double distance, int siblings, double disability, String expected) {
        assertRow(gpa, income, distance, siblings, disability, expected);
    }

    private void assertRow(double gpa, int income, double distance, int siblings, double disability,
                           String expected) {
        if (expected.startsWith("EX_")) {
            IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                    () -> new Student(gpa, income, distance, siblings, disability),
                    "Expected an IllegalArgumentException for " + expected);

            String expectedMessage = switch (expected) {
                case "EX_GPA" -> "GPA must be";
                case "EX_INCOME" -> "Family income";
                case "EX_DISTANCE" -> "Distance to the campus";
                case "EX_SIBLINGS" -> "siblings";
                case "EX_DISABILITY" -> "DisabilityDegree";
                default -> throw new IllegalArgumentException("Unknown expected validation: " + expected);
            };
            assertTrue(exception.getMessage().contains(expectedMessage),
                    () -> "Expected message to contain \"" + expectedMessage + "\" but was: "
                            + exception.getMessage());
        } else {
            Student student = new Student(gpa, income, distance, siblings, disability);
            assertEquals(Scholarship.valueOf(expected), student.getScholarship());
        }
    }

    @Test
    @DisplayName("Getters return the constructor values")
    void gettersReturnConstructorValues() {
        Student student = new Student(7.0, 25000, 42.5, 2, 20.0);

        assertEquals(7.0, student.getGPA(), 0.0);
        assertEquals(25000, student.getFamilyIncome());
        assertEquals(42.5, student.getDistance2Campus(), 0.0);
        assertEquals(2, student.getNSiblings());
        assertEquals(20.0, student.getDisabilityDegree(), 0.0);
    }

    @Test
    @DisplayName("toString contains the assigned scholarship")
    void toStringContainsScholarship() {
        Student student = new Student(9.0, 20000, 10.0, 0, 0);
        String expected = "Scholarship received: " + student.getScholarship();

        assertTrue(student.toString().contains(expected),
                () -> "Expected toString to contain \"" + expected + "\" but was: " + student);
    }

    @Test
    @DisplayName("isWorthInclusion returns true and false")
    void isWorthInclusionCovered() {
        assertTrue(new Student(5.0, 30000, 0, 0, 33).isWorthInclusion());
        assertTrue(!new Student(4.99, 30000, 0, 0, 33).isWorthInclusion());
    }

    @Test
    @DisplayName("isWorthExcellence returns true and false")
    void isWorthExcellenceCovered() {
        assertTrue(new Student(8.5, 29999, 0, 0, 0).isWorthExcellence());
        assertTrue(!new Student(8.49, 29999, 0, 0, 0).isWorthExcellence());
    }

    @Test
    @DisplayName("isWorthResidence returns true and false")
    void isWorthResidenceCovered() {
        assertTrue(new Student(6.5, 19999, 50.01, 0, 0).isWorthResidence());
        assertTrue(!new Student(6.5, 19999, 50.0, 0, 0).isWorthResidence());
    }

    @Test
    @DisplayName("isWorthLargeFamily returns true and false")
    void isWorthLargeFamilyCovered() {
        assertTrue(new Student(5.0, 14999, 0, 3, 0).isWorthLargeFamily());
        assertTrue(!new Student(5.0, 14999, 0, 2, 0).isWorthLargeFamily());
    }
}
