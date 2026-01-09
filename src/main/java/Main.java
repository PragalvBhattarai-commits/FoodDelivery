import java.util.*;

public class Main{
    public static void main(String[] args){
        // Create Restaurant objects
        ArrayList<List<String>> mcDonaldsmenu = new ArrayList<>();
        mcDonaldsmenu.add(List.of("burger", "10.00"));
        mcDonaldsmenu.add(List.of("fries", "3.0"));
        mcDonaldsmenu.add(List.of("Coke", "2"));
        Restaurant mcDonalds = new Restaurant("McDonald's", mcDonaldsmenu);
    }
}