import java.util.ArrayList;
import java.util.Collections;

public class Tour {
    //Holds the Tours of the Cities
    private ArrayList trip = new ArrayList<City>();

    private double fitnessScore = 0;
    private int distanceTaken = 0;

    //This is a Default Constructor that Creates a Blank Tour
    Tour(){
        for (int i = 0; i < TourManager.numberOfStoredCities(); i++) {
         trip.add(null);
        }
    }

    // This is a Constructor to Create a Tour when its Starts
    Tour(ArrayList tourTrip){
        this.trip = tourTrip;
    }

    //Sets a City in a certain position within a Tour
    public void setCity(int tripPosition, City setCity){
        trip.set(tripPosition, setCity);
        //If the tours have been changed, then reset the fitness and distance
        fitnessScore = 0;
        distanceTaken = 0;
    }

    //Gets a City from the Tour
    public City getCity(int tripPosition){
        return (City) trip.get(tripPosition);
    }

    //Creates a random Individual(City) from the TourManager
    public void generateIndividualCity(){
        //Loop through all the destination cities and include them in the Tour
        for (int cityIndexNo = 0; cityIndexNo < TourManager.numberOfStoredCities(); cityIndexNo++){
         setCity(cityIndexNo, TourManager.getCity(cityIndexNo));
        }

        //Randomly Shuffle the Tour to Reorder it
        Collections.shuffle(trip);
    }

    // Get the tours Fitness Score (The Higher the Fitness Score the Better the Tour)
    public double getFitnessScore(){
        if (fitnessScore == 0){
            fitnessScore = 1 / (double) getDistanceTaken();
        }
        return fitnessScore;
    }

    public int tourSize(){
        return trip.size();
    }

    public int getDistanceTaken(){
        if (distanceTaken == 0){
            int tripDistance = 0;

            //Loop Through the Tour's Cities
            for(int cityIndexNo = 0; cityIndexNo < tourSize(); cityIndexNo++)
            {
                //Get The City we Travelling From: Initial Position
                City startCity = getCity(cityIndexNo);
                //The City we are Travelling to: Destination Position
                City endCity;

                // If it is the Last City, set the End City to the Start City
                if (cityIndexNo + 1 < tourSize()){
                    endCity = getCity(cityIndexNo + 1);
                }
                else{
                    endCity = getCity(0);
                }
                // Get the Distance between the Two Cities
                tripDistance += startCity.distanceTo(endCity);
            }

            distanceTaken = tripDistance;
        }
        return distanceTaken;
    }

    public boolean isContainCity(City isCity){
        return trip.contains(isCity); // Collection Method to Check if the Object is Empty
    }

    @Override
    //Printing Format for the Output Display
    public String toString(){
       /*String geneString = "|";
       for (int i = 0; i < tourSize(); i++){
           geneString += getCity(i) + "|";
       }
       return geneString;*/

       StringBuilder str = new StringBuilder(String.valueOf(getCity(0).getId()));

        for (int i = 1; i < tourSize(); i++) {
            str.append("-->").append(getCity(i).getId());
        }
        str.append("-->" + getCity(0).getId());
        return str.toString();
    }
}
