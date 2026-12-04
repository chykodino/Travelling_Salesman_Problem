//This class models the Cities with an ID and an X, Y Coordinates
public class City {
    // This is declared as Private for Data Encapsulation
    private int id;
    private int x;
    private int y;

    City(){}

    // Constructor to Initialize the Class and be Setter Methods
    City(int ID, int X, int Y)
    {
        this.id = ID;
        this.x = X;
        this.y = Y;
    }

    // The Getter Methods to the Private Parameters
    public int getId()
    {
        return this.id;
    }

    public int getX()
    {
        return this.x;
    }

    public int getY()
    {
        return this.y;
    }

    //Calculates the Distance between Current City to Destination City
    public double distanceTo (City destCity){
        int xDistance = Math.abs(getX() - destCity.getX());
        int yDistance = Math.abs(getY() - destCity.getY());

        double distance = Math.sqrt((Math.pow(xDistance, 2)) + (Math.pow(yDistance, 2) ));

        return distance;
    }
}
