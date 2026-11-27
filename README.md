Chapter 12 — Predator-Prey Simulator

Author: Garry Ovide
Date: November 27, 2026
Development Environment: BlueJ
Project: Foxes and Rabbits Version 2

Project Overview

This project demonstrates inheritance, abstraction, polymorphism, and code refactoring in Java. The original foxes-and-rabbits simulation was improved by moving shared functionality into the Animal superclass and introducing a new predator, the Wolf.

Exercise 12.45 — Age Refactoring

Moved the age field from the Fox and Rabbit classes into the Animal superclass. Added methods to access and modify the animal's age.

Exercise 12.46 — Breeding Eligibility

Moved the canBreed() method into the Animal superclass. Introduced the abstract getBreedingAge() method so each animal subclass can specify its own breeding age.

Exercise 12.47 — Age Increment

Moved the incrementAge() method into the Animal superclass. Introduced the abstract getMaxAge() method to support different maximum ages for each animal species.

Exercise 12.48 — Breeding Refactoring

Moved the breed() method into the Animal superclass. Introduced the abstract getBreedingProbability() and getMaxLitterSize() methods.

These changes reduce code duplication and improve maintainability.

Exercise 12.51 — New Animal: Wolf

Created a Wolf class that extends Animal. Wolves age, reproduce, hunt, move, and die.

Wolf Characteristics and Assumptions


Characteristic                   Value

Breeding age                     15

Maximum age                      150

Breeding probability             5%

Maximum litter size              2

Rabbit food value                9

Fox food value                   15

Initial creation probability     0.5%

Display color                    Gray

Prey                             Rabbits and foxes




Wolves hunt both rabbits and foxes but do not hunt other wolves. They eat the first living prey encountered without preferring one species over another.

Eating prey resets the wolf's food level to the corresponding food value. Wolves lose one unit of food during each simulation step.

Wolves die from starvation, old age, or overcrowding. Newborn wolves begin at age zero with 15 units of food and occupy available adjacent locations.

Initially populated wolves have random ages and food levels.

Simulator Modifications

The Simulator class was modified to:

Include a Wolf creation probability.

Create wolves during population initialization.

Store wolves in the existing Animal collection.

Display wolves in gray.

Update documentation to include all three animal species.

Simulation Testing

Experiment 1 — Wolf Creation Probability: 2%

Species          Step 0          Step 25         Step 100         Step 300

Rabbit           788             2419            836              2325

Fox              170             72              1                0

Wolf             165             245             218              573

The fox population became extinct by Step 300. Wolves became the dominant predator.

Experiment 2 — Wolf Creation Probability: 0.5%

Species                     Step 0                 Step 100             Step 300

Rabbit                      775                    998                  5684

Fox			    180                    8                    74

Wolf                        35                     65                   203

Reducing the initial Wolf creation probability improved the survival of foxes in the revised experiment. All three species survived through 300 simulation steps.

The final Wolf creation probability was therefore set to 0.005. Long-term population stability is not guaranteed because simulation outcomes may vary.

Conclusion

The project successfully demonstrates inheritance, abstraction, polymorphism, and refactoring. Moving common functionality into the Animal superclass reduces duplicated code and makes adding new animal species easier.

The Wolf subclass was successfully integrated into the simulation, and all three animal species survived through 300 steps in the revised experiment.
