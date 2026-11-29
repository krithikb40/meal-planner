import java.util.ArrayList;
import java.util.List;

public class Favorites {
    // Stored by recipe name so that  favorites can be saved as plain text.
    private final List<String> names = new ArrayList<>();

    public void add(String recipeName) {
        if (!contains(recipeName)) {
            names.add(recipeName);
        }
    }

    public void remove(String recipeName) {
        names.removeIf(name -> name.equalsIgnoreCase(recipeName));
    }

    // Ignores case to match how recipes are looked up(ex. Burgers is burgers)
    public boolean contains(String recipeName) {
        for (String name : names) {
            if (name.equalsIgnoreCase(recipeName)) return true;
        }
        return false;
    }

    public List<String> names() {
        return List.copyOf(names);
    }
}
