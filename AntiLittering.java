import java.util.ArrayList;
import java.io.Serializable;

public class AntiLittering extends Habit implements Serializable{
    private String location;

    public AntiLittering(String name, String description, String location) {
        super(name, description, new ArrayList<>(), 0);
        this.location = location;
    }

    @Override
    public String getImpactDescription() {
        return "Preventing litter at " + location + " helps keep public spaces clean and protects wildlife.";
    }
}
