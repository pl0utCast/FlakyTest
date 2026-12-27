import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class FlakyDetector {

    public Set<String> failed(List<String> run) {
        return namesWithStatus(run, "FAILED");
    }

    public Set<String> passed(List<String> run) {
        return namesWithStatus(run, "PASSED");
    }

    public List<String> flaky(List<String> run1, List<String> run2) {
        Set<String> candidates = new LinkedHashSet<>(failed(run1));
        candidates.retainAll(passed(run2));
        return new ArrayList<>(candidates);
    }

    public Map<String, Long> statusSummary(List<String> run) {
        Map<String, Long> summary = new LinkedHashMap<>();
        for (String line : run) {
            String status = splitLine(line)[1];
            summary.merge(status, 1L, Long::sum);
        }
        return summary;
    }

    private Set<String> namesWithStatus(List<String> run, String status) {
        return run.stream()
                .map(this::splitLine)
                .filter(parts -> status.equals(parts[1]))
                .map(parts -> parts[0])
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    private String[] splitLine(String line) {
        String[] parts = line.split("\\|", 2);
        if (parts.length != 2) {
            throw new IllegalArgumentException("Ожидался формат ИмяТеста|СТАТУС: " + line);
        }
        return parts;
    }
}
