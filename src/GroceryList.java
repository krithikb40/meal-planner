import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.List;
/**
* builds the grocery list from the meal plan while counting duplicate ingredients
*/
public class GroceryList {

    public static class Item {
        public final String name;
        public Double amount;

        public Item(String name) {
            this.name = name;
        }
    }
    /**
    * returns the items from input of a plan and recipes
    */
    public static List<Item> build(MealPlan plan, List<Recipe> recipes) {
        var items = new ArrayList<Item>();

        for (var day : DayOfWeek.values()) {
            for (int m = 0; m < MealPlan.MEALS.length; m++) {
                var recipe = findRecipe(recipes, plan.getMeal(day, m));
                if (recipe == null) continue;

                for (var line : recipe.ingredients()) {
                    addIngredient(items, line);
                }
            }
        }
        items.sort((a, b) -> a.name.compareTo(b.name));
        return items;
    }

    private static void addIngredient(List<Item> items, String line) {
        var parts = line.trim().split("\\s+", 2);
        Double amount = null;
        var name = line.trim().toLowerCase();

        if (parts.length == 2) {
            try {
                amount = Double.parseDouble(parts[0]);
                name = parts[1].toLowerCase();
            } catch (NumberFormatException e) {
            }
        }

        var item = findItem(items, name);
        if (item == null) {
            item = new Item(name);
            items.add(item);
        }
        if (amount != null) {
            item.amount = (item.amount == null ? 0 : item.amount) + amount;
        }
    }

    private static Item findItem(List<Item> items, String name) {
        for (var item : items) {
            if (item.name.equals(name)) return item;
        }
        return null;
    }

    public static Recipe findRecipe(List<Recipe> recipes, String name) {
        if (name == null) return null;
        for (var recipe : recipes) {
            if (recipe.name().equalsIgnoreCase(name)) return recipe;
        }
        return null;
    }

    
    public static String formatAmount(double amount) {
        if (amount == Math.floor(amount)) {
            return String.valueOf((long) amount);
        }
        return String.valueOf(Math.round(amount * 100) / 100.0);
    }
}
