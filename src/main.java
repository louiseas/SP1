import java.util.Random;

public class main{
   void main() {
        //SP1 BandSim

       //Alt gik galt da jeg startede på klasser og objekter:(

//Iteration 1

        String bandName = "The static waves";
        int fans = 8500;
        int maxFans = 15000;
        int fameLevel = 2;
        int experiencePoints = 3200;
        double money = 4750.50;
        boolean isActive = true;
        String status = " Test";
        String[] genre = {"R", "E", "H", "P"};
        String[] repertoir = {"Electric Dreams", "Midnight Run", "Broken Strings", "Neon Lights"};







        // Iteration 2 - Control structures

        //Status check

        if (fans < 0.25 * maxFans) {
            System.out.println("WARNING: Losing relevance! Consider a comeback strategy");
        }
        if (fans <= 0) {
            isActive = false;
            System.out.println("The band has broken up...");
        }


        //Hvis fans er under 25% af max fans, udskriv “WARNING: Losing relevance! Consider a comeback strategy.”

        //Hvis bandet har 0 eller færre fans, sæt isActive til false og udskriv “The band has broken up…”

        //Udskriv forskellige beskeder baseret på genre (‘R’, ‘E’, ‘H’, ‘P’)


        //Fame system:

        //
        //Hvis XP er over en threshold (fx 2000 * current fame level), udskriv “Ready to level up!”
        int thresHold = 2000 * fameLevel;
        if (experiencePoints >= thresHold) {
            status = "Ready to level up!";
            System.out.println(status);
        }


        //Print alle sange og tæl hvor mange
        System.out.println("Repertoire (" + repertoir.length + " songs):");
        for (String songs : repertoir) {
            System.out.println("-" + songs);
        }
        System.out.println();


        //Random event:

        System.out.println();
        System.out.println("=======RANDOM EVENT=======");
        Random randomEvent = new Random();
        int eventType = randomEvent.nextInt(4);
        if (eventType == 1) {
            System.out.println("Great review! " + fans + "->" + (fans += 500));
        } else if (eventType == 2) {
            System.out.println("Quiet week. Nothing happens");
        } else if (eventType == 3) {
            System.out.println("Scandal! " + fans + "->" + (fans -= 300));

        }


    }

    }








