import java.util.ArrayList;

// Stavo svolgendo l'esercizio come richiesto, ma avrei dovuto utilizzare degli array col contenuto predefinito ed immutabile, quindi ho preferito cercare il modo di renderli dinamici e l'IA mi ha consigliato di usare ArrayList. Se è sbagliato chiedo venia, correggetemi.

public class Restaurant {
    public String name;
    public ArrayList<Dish> dishes;
    public ArrayList<Drink> drinks;

    public Restaurant(String name, ArrayList<Dish> dishes, ArrayList<Drink> drinks) {
        this.name = name;
        this.dishes = dishes;
        this.drinks = drinks;
    }
    
    public void stampaMenu() {
    System.out.println(name);

    
    System.out.println("PIATTI:");
    for (Dish d : dishes) {
        System.out.println(d.dishName + ": " + d.dishIngredients + " - " + d.dishPrice);
    }

    
    System.out.println("\nDRINK:");
    for (Drink dr : drinks) {
        System.out.println(dr.drinkName + ":  " + dr.drinkIngredients + " - " + dr.drinkPrice);
    }
}

// vorrei spiegato come si scrive il foreach in Java perchè mi sembra diverso 
    
}

