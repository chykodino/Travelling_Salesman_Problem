public class Population {
    //Holds the Population of Tours
    Tour [] tours; // The Instance of the Tour Class...

    //Constructs a Population ( Holds the whole Search Space)
    public Population(int populationSize, boolean initialize){
        tours = new Tour[populationSize];
        //When There is no Population, we need to initialize it
        if(initialize){
            //Loops and create Individual Population
            for (int i = 0; i < populationSize; i++) {
                Tour newInitialTour = new Tour(); // A new Instance of Tour Class...
                newInitialTour.generateIndividualCity();
                saveInitializedTour(i, newInitialTour);
            }
        }
    }

    //Saves the Tour(Keeping a Copy)
    public void saveInitializedTour(int index, Tour saveTour){
        tours[index] = saveTour;
    }

    //Gets a Tour from The Population
    public Tour getTour(int index){
        return tours[index];
    }

    //Gets the best Tour from the Population by comparing and setting the Fittest
    public Tour getFittestTour(){
        Tour fittestTour = tours[0];//Sets the initial Population as Fittest..

        //Loops through the Individual Population to locate the Fittest
        for (int i = 0; i < populationSize(); i++) {
            if (fittestTour.getFitnessScore() <= getTour(i).getFitnessScore()){
                fittestTour = getTour(i);
            }
        }
        return fittestTour;
    }

    //Gets the Population Size
    public int populationSize(){
        return tours.length;
    }
}
