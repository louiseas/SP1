public class Venue {

    Venue(int fans, double money){
        //this.fans = fans;
        //this money = money;
    }

    void playGig(int venueCapacity, int attendance) {



        int fans = 8500;
        int maxFans = 15000;
        int fameLevel = 2;
        int experiencePoints = 3200;
        double money = 4750.50;

        System.out.println("=== GIG NIGHT!===");


        double concertAttendance = (double) attendance / venueCapacity * 100;

        System.out.println("Playing at venue (Capacity: " + venueCapacity + ")");
        System.out.println("Attendance: " + attendance + " (" + concertAttendance + " %)");
        System.out.println("Great turnout!");

        if (concertAttendance > 80) {
            System.out.println("Fans: " + fans + "->" + (fans += 200));
            money += 1500;
        } else {
            System.out.println("Fans: " + fans + "->" + (fans += 50));
        }

    }
}
