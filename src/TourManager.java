import java.util.ArrayList;

//This Class is Manages the Cities by Arrays. It also Holds the number of destinations also
public class TourManager {
    private static ArrayList destinationCity = new ArrayList<City>();

    //Add The City to the ArrayList/Manager
    public static void addCity(City newCity){
        destinationCity.add(newCity);
    }

    //Retrieves a City from the ArrayList through the index
    public static City getCity(int index){
        return (City) destinationCity.get(index);
    }

    //Returns the size of the ArrayList to Indicate the Number of Cities stored in the Manager
    public static int numberOfStoredCities(){
        return destinationCity.size();
    }
}
