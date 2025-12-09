import java.util.ArrayList;
import java.io.Serializable;

public class ReusableBottles extends Habit implements Serializable{
    private int bottlesSaved;

    public ReusableBottles(String name, String description, int bottlesSaved) {
        super(name, description, new ArrayList<>(), 0);
        this.bottlesSaved = bottlesSaved;
    }

    @Override
    public String getImpactDescription() {
        return "Reusing bottles has saved " + bottlesSaved + " plastic bottles from ending up in landfills or oceans.";
    }
}
