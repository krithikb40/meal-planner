import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.List;
/**
* saves the recipes and the meal plan between run
*/
public class Storage {
    private static final Path RECIPES_FILE = Path.of("recipes.txt");
    private static final Path PLAN_FILE = Path.of("mealplan.txt");
    private static final Path FAVORITES_FILE = Path.of("favorites.txt");

    public static void saveRecipes(List<Recipe> recipes) {
        var lines = new ArrayList<String>();
        for (var r : recipes) {
            lines.add("RECIPE " + r.name());
            lines.addAll(r.ingredients());
            lines.add("END");
        }
        write(RECIPES_FILE, lines);
    }

    public static List<Recipe> loadRecipes() {
        var recipes = new ArrayList<Recipe>();
        String name = null;
        var ingredients = new ArrayList<String>();

        for (var line : read(RECIPES_FILE)) {
            if (line.startsWith("RECIPE ")) {
                name = line.substring("RECIPE ".length());
                ingredients = new ArrayList<>();
            } else if (line.equals("END")) {
                if (name != null) recipes.add(new Recipe(name, ingredients));
                name = null;
            } else if (name != null) {
                ingredients.add(line);
            }
        }
        return recipes;
    }

    public static void savePlan(MealPlan plan) {
        var lines = new ArrayList<String>();
        for (var day : DayOfWeek.values()) {
            for (int m = 0; m < MealPlan.MEALS.length; m++) {
                var recipe = plan.getMeal(day, m);
                if (recipe != null) {
                    lines.add(day + "," + m + "," + recipe);
                }
            }
        }
        write(PLAN_FILE, lines);
    }

    public static MealPlan loadPlan() {
        var plan = new MealPlan();
        for (var line : read(PLAN_FILE)) {
            var parts = line.split(",", 3);
            if (parts.length != 3) continue;
            try {
                plan.setMeal(DayOfWeek.valueOf(parts[0]), Integer.parseInt(parts[1]), parts[2]);
            } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) {
            }
        }
        return plan;
    }
    
    public static void saveFavorites(Favorites favorites) {
        write(FAVORITES_FILE, favorites.names());
    }

    public static Favorites loadFavorites() {
        Favorites favorites = new Favorites();
        for (String line : read(FAVORITES_FILE)) {
            if (!line.isBlank()) {
                favorites.add(line.trim());
            }
        }
        return favorites;
    }


    private static List<String> read(Path file) {
        if (Files.notExists(file)) return List.of();
        try {
            return Files.readAllLines(file);
        } catch (IOException e) {
            IO.println("Couldn't read " + file + ": " + e.getMessage());
            return List.of();
        }
    }

    private static void write(Path file, List<String> lines) {
        try {
            Files.write(file, lines);
        } catch (IOException e) {
            IO.println("Couldn't save " + file + ": " + e.getMessage());
        }
    }
}
