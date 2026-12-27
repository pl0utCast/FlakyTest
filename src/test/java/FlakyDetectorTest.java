import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class FlakyDetectorTest {

    private final FlakyDetector detector = new FlakyDetector();

    private final List<String> run1 = List.of(
            "LoginTest|PASSED",
            "CreateTaskTest|FAILED",
            "CommentTest|FAILED",
            "LogoutTest|PASSED"
    );

    private final List<String> run2 = List.of(
            "LoginTest|PASSED",
            "CreateTaskTest|PASSED",
            "CommentTest|FAILED",
            "StatsTest|PASSED"
    );

    @Test
    void failedReturnsFailedTests() {
        assertEquals(Set.of("CreateTaskTest", "CommentTest"), detector.failed(run1));
    }

    @Test
    void passedReturnsPassedTests() {
        assertEquals(Set.of("LoginTest", "LogoutTest"), detector.passed(run1));
    }

    @Test
    void flakyReturnsOnlyTestsThatFailedThenPassed() {
        assertEquals(List.of("CreateTaskTest"), detector.flaky(run1, run2));
    }

    @Test
    void flakyIgnoresTestFailedInBothRuns() {
        List<String> result = detector.flaky(run1, run2);
        assertFalse(result.contains("CommentTest"));
    }

    @Test
    void statusSummaryCountsEveryStatus() {
        assertEquals(Map.of("PASSED", 3L, "FAILED", 1L), detector.statusSummary(run2));
    }
}
