import java.util.ArrayList;
import java.io.Serializable;

public class TurningOffElectronics extends Habit implements Serializable{
    private String location;

    public TurningOffElectronics(String name, String description, String location) {
        super(name, description, new ArrayList<>(), 0);
        this.location = location;
    }

    @Override
    public String getImpactDescription() {
        return "Turning off electronics at " + location + " reduces energy consumption and lowers your carbon footprint.";
    }
}
