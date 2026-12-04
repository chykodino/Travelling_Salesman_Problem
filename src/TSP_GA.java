//Now The Main Method which contains the addition of the cities and an evolved route
//for  the Travelling Salesman Problem

import java.io.File;
import java.io.FileNotFoundException;
import java.util.NoSuchElementException;
import java.util.Scanner;

//This creates a tour and Evolves a method
public class TSP_GA {
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();
        if (args.length > 1) {
            System.err.println("Usage: java -cp out TSP_GA [coordinates-file]");
            System.exit(1);
        }
        String inputPath = args.length == 0 ? "src/test1tsp.txt" : args[0];
        try (Scanner scanner = new Scanner(new File(inputPath))) {
            while (scanner.hasNext()) {
                int id = scanner.nextInt();
                int x = scanner.nextInt();
                int y = scanner.nextInt();
                TourManager.addCity(new City(id, x, y));
            }
        } catch (FileNotFoundException ex) {
            System.err.println("Could not open coordinates file: " + inputPath);
            System.exit(1);
        } catch (NoSuchElementException ex) {
            System.err.println("Expected integer triples (city ID, x, y) in: " + inputPath);
            System.exit(1);
        }
        if (TourManager.numberOfStoredCities() < 2) {
            System.err.println("At least two cities are required.");
            System.exit(1);
        }

        //Initialize Population
        Population pop = new Population(50, true);
        System.out.println("Initial Distance: " + pop.getFittestTour().getDistanceTaken());
        long endTime2 = System.currentTimeMillis();
        System.out.println("That took " + (endTime2 - startTime) + " milliseconds");

        //Evolved Population for 100 generations
        pop = GA.evolvePopulation(pop);
        for (int i = 0; i < 100; i++) {
            pop = GA.evolvePopulation(pop);
        }

        //Print Final results
        System.out.println("Finished");
        System.out.println("Final Distance: " + pop.getFittestTour().getDistanceTaken());
        System.out.println("Solution: ");
        System.out.println(pop.getFittestTour());


        //doReallyLongThing();

        long endTime = System.currentTimeMillis();

        System.out.println("That took " + (endTime - startTime) + " milliseconds");
    }
}
