import java.util.*;
public class Restaurant {
    // Menu and name for each restaurant
    private HashMap<String, Double> RestaurantMenu = new HashMap<>();
    private final String name;

    //constructor
    // Restaurant("McDonald's", [["burger", "10.00"], ["fries", "3.0"], ["Coke", "2"]]
    public Restaurant(String name, ArrayList<List<String>> menu){
        this.name = name;
        assignMenuToHashMap(menu);
    }

    // Helper function to put items:prices into Menu
    public void assignMenuToHashMap(ArrayList<List<String>> menu){
        for (List<String> menuItem: menu){
            String itemName = (String) menuItem.get(0);
            String itemPrice = (String) menuItem.get(1);
            Double price = Double.parseDouble(itemPrice);
            RestaurantMenu.put(itemName, price);
        }
    }

    // getter functions
    public String getName(){
        return name;
    }
    // prints out menu
    public void viewMenu(){
        String itemName;
        Double itemPrice;
        int counter = 1;
        for (String key : RestaurantMenu.keySet()){
            itemName = key;
            itemPrice = RestaurantMenu.get(key);
            System.out.println(counter + ". " + itemName + ": $" + itemPrice);
            counter+=1;
        }
    }
    // gets price from menu
    public Double getPrice(String itemName){
        return RestaurantMenu.get(itemName);
    }
}

