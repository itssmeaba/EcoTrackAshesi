import java.io.*;

public class DataManager {

    public static void save(UserProfile profile) throws IOException {
        String filename = profile.getUsername() + ".ser";
        ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename));
        out.writeObject(profile);
        out.close();
    }

    public static UserProfile load(String username) throws IOException, ClassNotFoundException {
        String filename = username + ".ser";
        ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename));
        UserProfile profile = (UserProfile) in.readObject();
        in.close();
        return profile;
    }

    public static boolean exists(String username) {
        File file = new File(username + ".ser");
        return file.exists();
    }
}