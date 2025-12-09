import java.util.Scanner;

public class HabitTrackerApp {
    private UserProfile user;
    private Scanner scanner;
    private boolean running;

    public HabitTrackerApp() {
        this.scanner = new Scanner(System.in);
        this.running = true;
    }

    public void start() {
        System.out.println("🪴🌻🌼🌷🪴🪴🌻🌼🌷🪴🪴🌻🌼🌷🪴");
        System.out.println("     GREEN HABIT TRACKER");
        System.out.println("🪴🌻🌼🌷🪴🪴🌻🌼🌷🪴🪴🌻🌼🌷🪴");
        System.out.println("");

        welcome();

        while (running) {
            showMainMenu();
            int choice = getMenuChoice(1, 6);  // Changed to 6 options
            processMenuChoice(choice);
        }

        scanner.close();
        System.out.println("\nThanks for being eco-friendly! 🌱");
    }

    private void welcome() {
        System.out.print("Enter your username: ");
        String username = scanner.nextLine().trim();

        if (DataManager.exists(username)) {
            try {
                user = DataManager.load(username);
                System.out.println("\n✅ Welcome back, " + username + "!");
            } catch (Exception e) {
                System.out.println("❌ Error loading data. Starting fresh.");
                user = new UserProfile(username);
            }
        } else {
            user = new UserProfile(username);
            System.out.println("\n✅ Welcome, " + username + "!");
        }
    }

    private void showMainMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. View My Habits");
        System.out.println("2. Add New Habit");
        System.out.println("3. Mark Habit Complete");
        System.out.println("4. Find Habit by Name");    // NEW OPTION
        System.out.println("5. Remove a Habit");        // NEW OPTION
        System.out.println("6. Save & Exit");           // CHANGED
        System.out.println("================================");
        System.out.print("Choose (1-6): ");
    }

    private int getMenuChoice(int min, int max) {
        while (true) {
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                if (choice >= min && choice <= max) {
                    return choice;
                }
                System.out.print("Enter number " + min + "-" + max + ": ");
            } catch (NumberFormatException e) {
                System.out.print("Enter a number: ");
            }
        }
    }

    private void processMenuChoice(int choice) {
        switch (choice) {
            case 1 -> viewHabits();
            case 2 -> addNewHabit();
            case 3 -> markHabitComplete();
            case 4 -> findHabitByName();      // NEW
            case 5 -> removeHabit();          // NEW
            case 6 -> exitApp();
        }
    }

    private void viewHabits() {
        System.out.println("\n=== YOUR HABITS ===");

        if (user.getHabits().isEmpty()) {
            System.out.println("No habits yet! Add some first.");
            return;
        }

        for (int i = 0; i < user.getHabits().size(); i++) {
            Habit habit = user.getHabits().get(i);
            System.out.println((i + 1) + ". " + habit.getName());
            System.out.println("   " + habit.getDescription());
            System.out.println("   Streak: " + habit.getStreak() + " days");
            System.out.println("   Times Completed: " + habit.getCompletions().size());
            System.out.println("   Impact: " + habit.getImpactDescription());
            System.out.println();
        }

        System.out.println("Total habits: " + user.getHabits().size());
    }

    private void addNewHabit() {
        System.out.println("\n=== ADD NEW HABIT ===");
        System.out.println("1. Using Reusable Bottles");
        System.out.println("2. Anti-Littering");
        System.out.println("3. Turning Off Electronics");
        System.out.print("Choose one (1-3): ");

        int type = getMenuChoice(1, 3);

        System.out.print("Habit name: ");
        String name = scanner.nextLine();

        System.out.print("Description: ");
        String description = scanner.nextLine();

        Habit newHabit = null;

        switch (type) {
            case 1:
                System.out.print("Bottles saved daily: ");
                int bottles = getMenuChoice(0, 1000);
                newHabit = new ReusableBottles(name, description, bottles);
                break;

            case 2:
                System.out.print("Location: ");
                String location1 = scanner.nextLine();
                newHabit = new AntiLittering(name, description, location1);
                break;

            case 3:
                System.out.print("Location: ");
                String location2 = scanner.nextLine();
                newHabit = new TurningOffElectronics(name, description, location2);
                break;
        }

        if (newHabit != null) {
            user.addHabit(newHabit);
            System.out.println("✅ Habit '" + name + "' added!");
        }
    }

    private void markHabitComplete() {
        if (user.getHabits().isEmpty()) {
            System.out.println("No habits to mark complete!");
            return;
        }

        System.out.println("\n=== MARK COMPLETE ===");
        for (int i = 0; i < user.getHabits().size(); i++) {
            System.out.println((i + 1) + ". " + user.getHabits().get(i).getName());
        }

        System.out.print("Which habit? (1-" + user.getHabits().size() + "): ");
        int choice = getMenuChoice(1, user.getHabits().size()) - 1;

        Habit habit = user.getHabits().get(choice);

        habit.completeToday();
        System.out.println("✅ " + habit.getName() + " marked complete!");
        System.out.println("   Streak: " + habit.getStreak() + " days");
    }
        private void findHabitByName(){
        System.out.println("\n=== FIND HABIT ===");
        System.out.print("Enter habit name to find: ");
        String name = scanner.nextLine();

        Habit found = user.findHabit(name);

        if (found != null) {
            System.out.println("\n✅ Found habit:");
            System.out.println("   Name: " + found.getName());
            System.out.println("   Description: " + found.getDescription());
            System.out.println("   Streak: " + found.getStreak() + " days");
            System.out.println("   Completions: " + found.getCompletions().size());
            System.out.println("   Type: " + found.getClass().getSimpleName());
        } else {
            System.out.println("We don't offer that habit yet 😔");
        }
    }

    private void removeHabit() {
        if (user.getHabits().isEmpty()) {
            System.out.println("No habits to remove!");
            return;
        }

        System.out.println("\n=== REMOVE HABIT ===");
        System.out.println("Your current habits:");

        for (Habit habit : user.getHabits()) {
            System.out.println("- " + habit.getName());
        }

        System.out.print("\nEnter habit name to remove: ");
        String name = scanner.nextLine();

        // Confirm removal
        System.out.print("Are you sure? This cannot be undone. (yes/no): ");
        String confirm = scanner.nextLine().toLowerCase();

        if (confirm.equals("yes") || confirm.equals("y")) {
            user.removeHabit(name);
            System.out.println("✅ Habit '" + name + "' removed");
        } else {
            System.out.println("❌ Removal cancelled");
        }
    }

    private void saveProgress() {
        try {
            DataManager.save(user);
            System.out.println("✅ Progress saved!");
        } catch (Exception e) {
            System.out.println("❌ Save failed: " + e.getMessage());
        }
    }

    private void exitApp() {
        System.out.print("\nSave before exiting? (yes/no): ");
        String response = scanner.nextLine().toLowerCase();

        if (response.equals("yes") || response.equals("y")) {
            saveProgress();
        }

        running = false;
        System.out.println("\nRemember: Small habits make a big difference! 🌍");
    }

    public static void main(String[] args) {
        HabitTrackerApp app = new HabitTrackerApp();
        app.start();
    }
}