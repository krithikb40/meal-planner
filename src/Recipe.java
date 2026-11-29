import java.util.List;

public class Recipe {
   private final String name;
   private final List<String> ingredients;
   
   //Stores the name and ingredient list and remembers them.

   public Recipe(String name, List<String> ingredients) {
        this.name = name;
        this.ingredients = List.copyOf(ingredients);
    }

    public String name() {
        return name;
    }

    public List<String> ingredients() {
        return ingredients;
    }
}
