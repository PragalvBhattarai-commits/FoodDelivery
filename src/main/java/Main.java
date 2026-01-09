import java.util.*;

public class Main{
    public static void main(String[] args){
        // Create Restaurant objects
        ArrayList<List<String>> mcDonaldsmenu = new ArrayList<>();
        mcDonaldsmenu.add(List.of("burger", "10.00"));
        mcDonaldsmenu.add(List.of("fries", "3.0"));
        mcDonaldsmenu.add(List.of("coke", "2"));
        Restaurant mcDonalds = new Restaurant("McDonald's", mcDonaldsmenu);

        Scanner sc = new Scanner(System.in);
        Double total = 0.0;
        boolean session = true;
        String userRestaurant = "";
        while (session){
            System.out.println("--------------");
            System.out.println("1. view menu");
            System.out.println("2. order");
            System.out.println("3. exit");
            String userResponse = sc.nextLine();

            switch (userResponse){
                case "1":
                    mcDonalds.viewMenu();
                    break;
                case "2":
                    total = orderFood(mcDonalds);
                    System.out.println("thanks for ordering, your total: $" + total);
                    session = false;
                    break;
                case "3":
                    System.out.println("Thanks for visiting!");
                    session = false;
                    break;
            }
        }

    }

    // helper to order food
    public static Double orderFood(Restaurant restaurant){
        boolean session = true;
        Scanner sc = new Scanner(System.in);
        double total = 0.0;
        while (session){
            restaurant.viewMenu();
            System.out.println("type your order, or exit");
            String userResponse = sc.nextLine();
            switch (userResponse){
                case "exit":
                    session = false;
                    break;
                default:
                    total += restaurant.getPrice(userResponse);
                    break;
            }
        }
        return total;
    }

}