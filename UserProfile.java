import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class UserProfile implements Serializable {
    private String username;
    private List<Habit> habits;

    //constructors
    public UserProfile(String username) {
        this.username = username;
        this.habits = new ArrayList<>();
    }

    //getters
    public String getUsername() {
        return username;
    }
    public List<Habit> getHabits() {
        return habits;
    }

    //other methods
    public void addHabit(Habit habit) {
        habits.add(habit);
    }

    public Habit findHabit(String name) {
        for (Habit h : habits) {
            if (h.getName().equalsIgnoreCase(name))
                return h;
        }
        return null;
    }

    public void removeHabit(String name) {
        for (int i = 0; i < habits.size(); i++) {
            if (habits.get(i).getName().equalsIgnoreCase(name)) {
                habits.remove(i);
                return;
            }
        }
    }
}
