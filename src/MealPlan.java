import java.time.DayOfWeek;

public class MealPlan {
    public static final String[] MEALS = {"Lunch", "Dinner"};

    // Rows are days and columns are meals
    private final String[][] plan = new String[7][MEALS.length];

    public void setMeal(DayOfWeek day, int mealIndex, String recipeName) {
        plan[row(day)][mealIndex] = recipeName;
    }

    public String getMeal(DayOfWeek day, int mealIndex) {
        return plan[row(day)][mealIndex];
    }

    public void removeRecipe(String recipeName) {
        for (String[] meals : plan) {
            for (int i = 0; i < meals.length; i++) {
                if (recipeName.equals(meals[i])) {
                    meals[i] = null;
                }
            }
        }
    }

    // numbers the day from 1-7 starting from monday
    private int row(DayOfWeek day) {
        return day.getValue() - 1;
    }
}
