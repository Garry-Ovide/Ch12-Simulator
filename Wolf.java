import java.util.List;
import java.util.Iterator;
import java.util.Random;

/**
 * A simple model of a wolf.
 * Wolves age, move, hunt, breed, and die.
 *
 * Simulation assumptions:
 * - Wolves hunt both rabbits and foxes.
 * - Wolves compete with foxes for food.
 * - Wolves do not hunt other wolves.
 * - Wolves can breed at age 15.
 * - Wolves have a maximum age of 150.
 * - Wolves have a breeding probability of 5%.
 * - Wolves can produce up to two offspring.
 * - Eating a rabbit provides 9 units of food.
 * - Eating a fox provides 15 units of food.
 * - Wolves die from starvation, old age, or overcrowding.
 * - Newborn wolves start at age zero.
 * - Wolves have an initial creation probability of 2%.
 * - Wolves are represented by the color gray.
 *
 * @author Garry Ovide
 * @version 2026.11.24
 */

public class Wolf extends Animal
{
    // Characteristics shared by all wolves.

    // The age at which a wolf can start to breed.
    private static final int BREEDING_AGE = 15;

    // The maximum age of a wolf.
    private static final int MAX_AGE = 150;

    // The likelihood of a wolf breeding.
    private static final double BREEDING_PROBABILITY = 0.05;

    // The maximum number of births.
    private static final int MAX_LITTER_SIZE = 2;

    // The food value of a rabbit.
    private static final int RABBIT_FOOD_VALUE = 9;

    // The food value of a fox.
    private static final int FOX_FOOD_VALUE = 15;

    // A shared random number generator.
    private static final Random rand = Randomizer.getRandom();

    // Individual characteristics.

    // The wolf's current food level.
    private int foodLevel;
    
    /**
     * Create a wolf with either a random age and food level
     * or as a newborn with age zero and a full food level.
     *
     * @param randomAge If true, assign a random age and food level.
     * @param field The field currently occupied.
     * @param location The location within the field.
     */
    public Wolf(boolean randomAge, Field field, Location location)
    {
        super(field, location);

        if(randomAge) {
            setAge(rand.nextInt(MAX_AGE));
            foodLevel = rand.nextInt(FOX_FOOD_VALUE);
        }
        else {
            setAge(0);
            foodLevel = FOX_FOOD_VALUE;
        }
    }
    
    /**
     * Return the wolf's breeding age.
     *
     * @return The breeding age.
     */
    @Override
    protected int getBreedingAge()
    {
        return BREEDING_AGE;
    }

    /**
     * Return the wolf's maximum age.
     *
     * @return The maximum age.
     */
    @Override
    protected int getMaxAge()
    {
        return MAX_AGE;
    }

    /**
     * Return the wolf's breeding probability.
     *
     * @return The breeding probability.
     */
    @Override
    protected double getBreedingProbability()
    {
        return BREEDING_PROBABILITY;
    }

    /**
     * Return the maximum number of wolves born at one time.
     *
     * @return The maximum litter size.
     */
    @Override
    protected int getMaxLitterSize()
    {
        return MAX_LITTER_SIZE;
    }
    
    /**
     * Perform the wolf's activities during a simulation step.
     * A wolf ages, becomes hungry, breeds, hunts, and moves.
     *
     * @param newWolves A list to receive newly born wolves.
     */
    @Override
    public void act(List<Animal> newWolves)
    {
        incrementAge();
        incrementHunger();
        
        if(isAlive()) {
            giveBirth(newWolves);
            
            // Look for rabbits or foxes to eat.
            Location newLocation = findFood();

            // If no food is found, look for a free location.
            if(newLocation == null) {
                newLocation = getField().freeAdjacentLocation(getLocation());
            }

            // Move to the new location if possible.
            if(newLocation != null) {
                setLocation(newLocation);
            }
            else {
                // The wolf dies due to overcrowding.
                setDead();
            }
        }
    }
    
    /**
     * Increase the wolf's hunger by decreasing its food level.
     * The wolf dies if its food level reaches zero or below.
     */
    private void incrementHunger()
    {
        foodLevel--;
        if(foodLevel <= 0) {
            setDead();
        }
    }
    
    /**
     * Look for rabbits or foxes adjacent to the wolf's location.
     * Only the first living prey encountered is eaten.
     *
     * @return The location of the food, or null if none is found.
     */
    private Location findFood()
    {
        Field field = getField();
        List<Location> adjacent = field.adjacentLocations(getLocation());
        Iterator<Location> it = adjacent.iterator();

        while(it.hasNext()) {
            Location where = it.next();
            Object animal = field.getObjectAt(where);

            // Check whether the animal is a rabbit.
            if(animal instanceof Rabbit) {
                Rabbit rabbit = (Rabbit) animal;

                if(rabbit.isAlive()) {
                    rabbit.setDead();
                    foodLevel = RABBIT_FOOD_VALUE;
                    return where;
                }
            }

            // Check whether the animal is a fox.
            else if(animal instanceof Fox) {
                Fox fox = (Fox) animal;

                if(fox.isAlive()) {
                    fox.setDead();
                    foodLevel = FOX_FOOD_VALUE;
                    return where;
                }
            }
        }

        return null;
    }
    
    /**
     * Check whether the wolf can give birth during this step.
     * Newborn wolves are placed in free adjacent locations.
     *
     * @param newWolves A list to receive newly born wolves.
     */
    private void giveBirth(List<Animal> newWolves)
    {
        // Get the current field.
        Field field = getField();

        // Get a list of free adjacent locations.
        List<Location> free = field.getFreeAdjacentLocations(getLocation());

        // Determine the number of births.
        int births = breed();

        // Create newborn wolves in available locations.
        for(int b = 0; b < births && free.size() > 0; b++) {
            Location loc = free.remove(0);
            Wolf young = new Wolf(false, field, loc);
            newWolves.add(young);
        }
    }
}