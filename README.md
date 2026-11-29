# meal-planner
Repository for meal planner program
## Project Goal

## The Problem
Many people struggle with dieting and don't know where to start in order 
to make meal planning easier for those who want to better their health
this program allows a convenient layout for
 people to plan their meals for the next week with their favorite foods
so that dieting doesn't have to be boring.

## MVP Scope
- add and save recipes
- weekly meal plan
- grocery list
- saved data

## Future Plans
- search recipes from API
- pantry tracking
- scale recipes by serving
- nutrition/calorie information
- favorites list(implemented)

## Tech Stack
- Language: Java
- Libraries:  Java Standard Library
   - java.time
   = java.nio.file
   - java.lang.IO
- Data Storage: plain text files
- Tools: Terminal, Git/Github

## Instructions for cloning repo to run the program in current srare
- check java version using java -version making sure it is 25 or higher
- clone the repo using git clone https://github.com/krithikb40/meal-planner.git
- cd into meal planner using cd meal-planner
- compile the code using javac -d out src/*.java
- run the program using java -cp out Main

## Example run with input and output (How it should go)
- Type '1' to add a recipe and enter the name of any dish such as Salad, Tacos, Burgers and type each ingredient pressing enter after each one
Expected Output: Saved (dish)
- Add a new recipe which shares an ingredient
Expected Output: Saved (new dish)
- Type '6' to plan dinner for any day (ex. monday) then type '2' for dinner then '1' for the first dish
Expected Output: Monday dinner is now (dish)
- Repeat Same process for another day with the new dish (ex. Tuesday)
Expected Output: Tuesday dinner is now (new dish)
- Type '7' to view the week and the meals should show up in their respective days and slots
- Type '8' to generate the grocery list, duplicate ingredients will combine into one amount (ex. if both recipes use chicken it would add the amounts of chicken for both)
- Type '4' then '1' to favorite the first dish
Expected Output: (dish) added to favorites
Favorites:
  * dish
- Type any invalid input such as 'abc' which should prompt the output: Please enter a number from 1 to 9.

## Roadmap
[x] Set up the Git repo and project folders
[x] Recipe class (name + ingredients)
[x] Weekly meal plan for lunch and dinner
[x] Save and load recipes and the plan as text files
[x] Grocery list that accounts for duplicate ingredients
[x] Menu with input validation

## Schedule features
[x] Favorites list for recipes I make often

## Demo
Link to video: 
