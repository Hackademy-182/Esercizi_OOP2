import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {

        ArrayList<Dish> dishes = new ArrayList<>();
        dishes.add(new Dish("Pasta al pomodoro", "Pasta, pomodoro, basilico", 8.50));
        dishes.add(new Dish("Pizza margherita", "Farina, mozzarella, pomodoro", 7.00));
        dishes.add(new Dish("Lasagna", "Pasta, carne, besciamella", 9.50));
        dishes.add(new Dish("Risotto ai funghi", "Riso, funghi, parmigiano", 10.00));

        
        ArrayList<Drink> drinks = new ArrayList<>();
        drinks.add(new Drink("Coca Cola", "Acqua, zucchero, caffeina", 3.00));
        drinks.add(new Drink("Aranciata", "Acqua, succo d'arancia, zucchero", 2.50));
        drinks.add(new Drink("Birra", "Acqua, malto, luppolo", 4.50));
        drinks.add(new Drink("Vino rosso", "Uva fermentata", 5.00));


        Restaurant r = new Restaurant("Il Buon Gusto", dishes, drinks);
        r.dishes = dishes;
        r.drinks = drinks;

        
        r.stampaMenu();
    }
}
