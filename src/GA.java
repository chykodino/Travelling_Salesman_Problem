//This Class is what Handles the Evolution of the Population
public class GA {
    //GA Parameters
    private static final double mutationRate = 0.015;
    private static final int tournamentSize = 5;
    private static final boolean elitism = true;

    //Evolves a Population over a generation
    public static Population evolvePopulation(Population pop){
        Population newPopulation = new Population(pop.populationSize(), false);

        //Keep the best individual Population if elitism is enabled
        int elitismOffset = 0;
        if (elitism){
            newPopulation.saveInitializedTour(0, pop.getFittestTour());
            elitismOffset = 1;
        }

        //Crossover Population
        //Loops Through the new Population's Size and creates Individual generation from
        //current Population
        for (int i = elitismOffset; i < newPopulation.populationSize(); i++) {
            //This Selects the Parents for the Crossover
            Tour parent1 = tournamentSelection(pop);
            Tour parent2 = tournamentSelection(pop);

            //Crossover the Parents to get new Generation/Individuals
            Tour child = crossover(parent1, parent2);

            //Add the child to the new population
            newPopulation.saveInitializedTour(i, child);
        }

        //Mutates the New Population a bit to add some new genetic Material
        for (int i = elitismOffset; i < newPopulation.populationSize(); i++) {
            mutate(newPopulation.getTour(i));
        }

        return newPopulation;
    }

    //Mutate a Tour using Swap Mutation
    private static void mutate(Tour mutateTour){
        //Loops through the tour cities
        for (int tourPos1 = 0; tourPos1 < mutateTour.tourSize(); tourPos1++) {
            //Apply the Mutation Rate
            if(Math.random() < mutationRate){
                //Get the second random position in the tour
                int tourPos2 = (int) (mutateTour.tourSize() * Math.random());

                //Get the cities that at target position in the tour
                City city1 = mutateTour.getCity(tourPos1);
                City city2 = mutateTour.getCity(tourPos2);

                //Swap them with each other
                mutateTour.setCity(tourPos2, city1);
                mutateTour.setCity(tourPos1, city2);
            }
        }
    }

    //Applies the Crossover to Parent set to create child
    public static Tour crossover(Tour parent1, Tour parent2){
        //Creates new Child Tour
        Tour child = new Tour();

        //Gets the Start and End sub Tour positions for parent1's tour
        int startPos = (int) (Math.random() * parent1.tourSize());
        int endPos = (int) (Math.random() * parent1.tourSize());

        //Loops and Add the sub tour from parent1 to our child
        for (int i = 0; i < child.tourSize(); i++) {
            //If the Start position is less than the end position
            if (startPos < endPos && i > startPos && i < endPos){
                child.setCity(i, parent1.getCity(i));
            }
            //IF the Start Position is Greater than the End position
            else if (startPos > endPos){
                if (!(i < startPos && i > endPos)){
                    child.setCity(i, parent1.getCity(i));
                }
            }
        }

        //Loops through the parent2's city tour
        for (int i = 0; i < parent2.tourSize(); i++) {
            //if the Child doesn't have the city, then add it..
            if(!child.isContainCity(parent2.getCity(i))){
                //Loops through to find a spare position in the child's tour
                for (int j = 0; j < child.tourSize(); j++) {
                    //Spare Position found, add city
                    if (child.getCity(j) == null){
                        child.setCity(j, parent2.getCity(i));
                        break;
                    }
                }
            }
        }

        return child;
    }

    private static Tour tournamentSelection(Population pop){
        //Creates a Tournament Population
        Population tournament = new Population(tournamentSize, false);
        //For Each place in the Tournament get a random candidate tour and add it
        for (int i = 0; i < tournamentSize; i++) {
            int randomID = (int) (Math.random() * pop.populationSize());
            tournament.saveInitializedTour(i, pop.getTour(randomID));
        }

        //Get the Fittest Tour
        Tour fittest = tournament.getFittestTour();
        return fittest;
    }
}
