import java.time.DayOfWeek;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {
    private static List<Recipe> recipes;
    private static MealPlan plan;

    static void main() {
        // Wrapped in an ArrayList in order for recipes to be added and removed after loading.
        recipes = new ArrayList<>(Storage.loadRecipes());
        plan = Storage.loadPlan();

        IO.println("=== Meal Planner ===");
        while (true) {
            IO.println("""

                    1. Add a recipe
                    2. View recipes
                    3. Delete a recipe
                    4. Plan a meal
                    5. View weekly plan
                    6. Generate grocery list
                    7. Quit""");

            switch (readNumber("Choose an option: ", 1, 7)) {
                case 1 -> addRecipe();
                case 2 -> viewRecipes();
                case 3 -> deleteRecipe();
                case 4 -> planMeal();
                case 5 -> viewPlan();
                case 6 -> showGroceryList();
                case 7 -> {
                    IO.println("Goodbye!");
                    return;
                }
            }
        }
    }

    private static void addRecipe() {
        String name = readLine("Recipe name: ");
        if (name.isEmpty()) {
            IO.println("The recipe needs a name.");
            return;
        }
        if (GroceryList.findRecipe(recipes, name) != null) {
            IO.println("You already have a recipe called " + name + ".");
            return;
        }

        IO.println("Enter ingredients one per line, like \"2 cups rice\".");
        IO.println("Press Enter on an empty line when you're done.");
        List<String> ingredients = new ArrayList<>();
        while (true) {
            String line = readLine("  - ");
            if (line.isEmpty()) break;
            ingredients.add(line);
        }

        if (ingredients.isEmpty()) {
            IO.println("A recipe needs at least one ingredient. Recipe not saved.");
            return;
        }

        recipes.add(new Recipe(name, ingredients));
        Storage.saveRecipes(recipes);
        IO.println("Saved " + name + ".");
    }

    private static void viewRecipes() {
        if (recipes.isEmpty()) {
            IO.println("No recipes yet. Choose 1 to add one.");
            return;
        }
        for (int i = 0; i < recipes.size(); i++) {
            Recipe r = recipes.get(i);
            IO.println((i + 1) + ". " + r.name());
            r.ingredients().forEach(ing -> IO.println("     " + ing));
        }
    }

    private static void deleteRecipe() {
        if (recipes.isEmpty()) {
            IO.println("No recipes to delete.");
            return;
        }
        listRecipeNames();
        int index = readNumber("Recipe number to delete (0 to cancel): ", 0, recipes.size());
        if (index == 0) return;

        Recipe removed = recipes.remove(index - 1);
        plan.removeRecipe(removed.name());
        Storage.saveRecipes(recipes);
        Storage.savePlan(plan);
        IO.println("Deleted " + removed.name() + ".");
    }

    private static void planMeal() {
        if (recipes.isEmpty()) {
            IO.println("Add a recipe first (option 1).");
            return;
        }

        DayOfWeek[] days = DayOfWeek.values();
        for (int i = 0; i < days.length; i++) {
            IO.println((i + 1) + ". " + dayName(days[i]));
        }
        DayOfWeek day = days[readNumber("Day: ", 1, 7) - 1];

        for (int i = 0; i < MealPlan.MEALS.length; i++) {
            IO.println((i + 1) + ". " + MealPlan.MEALS[i]);
        }
        int meal = readNumber("Meal: ", 1, MealPlan.MEALS.length) - 1;

        listRecipeNames();
        // 0 clears the meal without deleting the recipe.
        int index = readNumber("Recipe number (0 to clear this meal): ", 0, recipes.size());

        String recipeName = index == 0 ? null : recipes.get(index - 1).name();
        plan.setMeal(day, meal, recipeName);
        Storage.savePlan(plan);

        String what = recipeName == null ? "nothing" : recipeName;
        IO.println(dayName(day) + " " + MealPlan.MEALS[meal].toLowerCase() + " is now " + what + ".");
    }

    private static void viewPlan() {
        IO.println("%-11s %-22s %-22s".formatted("Day", "Lunch", "Dinner"));
        IO.println("-".repeat(55));
        for (DayOfWeek day : DayOfWeek.values()) {
            IO.println("%-11s %-22s %-22s".formatted(
                    dayName(day), orDash(plan.getMeal(day, 0)), orDash(plan.getMeal(day, 1))));
        }
    }

    private static void showGroceryList() {
        List<GroceryList.Item> list = GroceryList.build(plan, recipes);
        if (list.isEmpty()) {
            IO.println("Your week is empty. Plan some meals first (option 4).");
            return;
        }
        IO.println("Grocery list:");
        for (GroceryList.Item item : list) {
            String qty = item.amount == null ? "" : GroceryList.formatAmount(item.amount) + " ";
            IO.println("  [ ] " + qty + item.name);
        }
    }

    private static void listRecipeNames() {
        for (int i = 0; i < recipes.size(); i++) {
            IO.println((i + 1) + ". " + recipes.get(i).name());
        }
    }

    // Locale.US keeps day names in English regardless of language the computer is set to.
    private static String dayName(DayOfWeek day) {
        return day.getDisplayName(TextStyle.FULL, Locale.US);
    }

    private static String orDash(String text) {
        return text == null ? "-" : text;
    }

    private static String readLine(String prompt) {
        String line = IO.readln(prompt);
        // IO.readln returns null when input ends (Ctrl+D), so exit cleanly instead of crashing later.
        if (line == null) {
            IO.println();
            System.exit(0);
        }
        return line.trim();
    }

    private static int readNumber(String prompt, int min, int max) {
        while (true) {
            String text = readLine(prompt);
            try {
                int n = Integer.parseInt(text);
                if (n >= min && n <= max) return n;
            } catch (NumberFormatException e) {
                // Not a whole number, so it gets the same message as an out-of-range number.
            }
            IO.println("Please enter a number from " + min + " to " + max + ".");
        }
    }
}
