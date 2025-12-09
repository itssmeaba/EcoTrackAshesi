import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public abstract class Habit implements Serializable{
    private String name;
    private String description;
    private List<LocalDateTime> completions;
    private int streak;

    //constructors
    public Habit(String name, String description, List<LocalDateTime> completions, int streak) {
        this.name = name;
        this.description = description;
        this.completions = completions == null ? new ArrayList<>() : completions;
        this.streak = streak;
    }

    //getters
    public int getStreak() {
        return streak;
    }
    public List<LocalDateTime> getCompletions() {
        return completions;
    }
    public String getName() {
        return name;
    }
    public String getDescription(){
        return description;
    }
    public abstract String getImpactDescription();

    //method for the streaks
    public void completeToday() {
        LocalDateTime now = LocalDateTime.now();
        LocalDate today = now.toLocalDate();

        // Check if already completed today
        boolean alreadyCompleted = false;
        for (LocalDateTime completion : completions) {
            if (completion.toLocalDate().equals(today)) {
                alreadyCompleted = true;
                break;
            }
        }

        if (!alreadyCompleted) {
            completions.add(now);
            recalculateStreak();
        }
    }

    private void recalculateStreak() {
        if (completions.isEmpty()) {
            streak = 0;
            return;
        }

        LocalDate today = LocalDate.now();
        streak = 0;

        for (int daysBack = 0; daysBack < completions.size(); daysBack++) {
            LocalDate targetDate = today.minusDays(daysBack);
            boolean foundCompletionOnThisDay = false;

            for (LocalDateTime completion : completions) {
                if (completion.toLocalDate().equals(targetDate)) {
                    foundCompletionOnThisDay = true;
                    break;
                }
            }

            if (foundCompletionOnThisDay) {
                streak++;
            } else {
                break;
            }
        }
    }
}
