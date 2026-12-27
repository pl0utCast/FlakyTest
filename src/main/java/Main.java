import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        List<String> run1 = List.of(
                "LoginTest|PASSED",
                "CreateTaskTest|FAILED",
                "CommentTest|FAILED",
                "LogoutTest|PASSED"
        );

        List<String> run2 = List.of(
                "LoginTest|PASSED",
                "CreateTaskTest|PASSED",
                "CommentTest|FAILED",
                "StatsTest|PASSED"
        );

        FlakyDetector detector = new FlakyDetector();
        List<String> flaky = detector.flaky(run1, run2);
        Map<String, Long> summary = detector.statusSummary(run2);

        System.out.println("Flaky-кандидаты: " + flaky);
        System.out.println("Прогон 2, сводка: " + summary);
    }
}
