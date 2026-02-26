public class Band {
    String name;
    int fans;
    int maxFans;
    int fameLevel;
    int experiencePoints;
    double money;
    boolean isActive;
    String status;
    String[] genre;
    String[] repertoire;

    Band(String name, String[] genre, int fans, int fameLevel) {
        this.name = name;
        this.genre = genre;
        this.fans = fans;
        this.maxFans = 15000;
        this.fameLevel = 1;
        this.experiencePoints = 0;
        this.money = 0;
        this.isActive = true;
        this.status = "Test";
        this.repertoire = new String[]{"Electric Dreams", "Midnight Run", "Broken Strings", "Neon Lights"};

    }

    void printBandProfile() {
        //print stats:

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
        String bandProfile = "===BAND PROFILE===";
        System.out.println(bandProfile);
        String name = "Name: " + bandName;
        System.out.println(name);
        String rock = "Genre: " + genre[0];
        System.out.println(rock);
        String fame = "Fame Level: " + fameLevel;
        System.out.println(fame);
        String fansNum = "Fans: " + fans + "/15000";
        System.out.println(fansNum);
        String xP = "XP: " + experiencePoints;
        System.out.println(xP);
        String moneyX = "Money: " + "$" + money;
        System.out.println(moneyX);
        String active = "Active: " + isActive;
        System.out.println(active);
        System.out.println("Status:" + status);
        System.out.println();
    }


    void gainFans(int amount) {
        System.out.println();
        int fans = 8500;
        int maxFans = 15000;

        fans += amount;
        if (fans > maxFans) {
            fans = maxFans;
        }
        System.out.println("Gained " + amount + " fans!");
        System.out.println();
    }

    void loseFans(int amount) {
        System.out.println();
        int fans = 8500;
        int maxFans = 15000;

        fans -= amount;
        if (fans <= 0) {
            fans = 0;
            boolean isActive = false;
            System.out.println("The band has broken up!");
        } else {
            System.out.println("The band has lost " + amount + " fans.");
        }
        System.out.println();
    }


    void earnMoney(double amount) {
        System.out.println();
        double money = 4750.50;
        money += amount;
        System.out.println("The band has earned " + amount + "£");
        System.out.println();
    }

    boolean spendMoney(double amount) {
        System.out.println();
        double money = 4750.50;
        if (money >= amount) {
            money -= amount;
            return true;
        } else {
            return false;
        }
    }

    void addXP(int amount) {
        System.out.println();
        int experiencePoints = 3200;
        experiencePoints += amount;
        System.out.println("The band gained " + amount + " XP!");
        System.out.println("Total XP: " + experiencePoints);
        if (experiencePoints >= 500) {
            levelUp(5000);
        }
        System.out.println();
    }

    void levelUp(int amount) {
        System.out.println();
        int maxFans = 15000;
        int fameLevel = 2;
        int experiencePoints = 3200;
        fameLevel++;
        experiencePoints = 0;
        maxFans += amount;
        System.out.println("LEVEL UP");
        System.out.println("New fame level: " + fameLevel);
        System.out.println("Max fans increased: " + maxFans);
        System.out.println();
    }

    boolean isLosingRelevance() {
        System.out.println();
        int fans = 8500;
        int maxFans = 15000;
        double threshold = maxFans * 0.25;

        if (fans < threshold) {
            return true;
        } else {
            return false;
        }

    }

    boolean isActive() {
        int fans = 8500;
        return fans > 0;
    }

    double getFanPercentage() {
        int fans = 8500;
        int maxFans = 15000;
        return (double) fans / maxFans * 100;


    }

    String getStatusTitle() {
        System.out.println();
        int fameLevel = 2;
        if (fameLevel == 1) {
            return "Unknown - Playing in garages";
        } else if (fameLevel == 2) {
            return "Local Hero - Small venues await";
        } else if (fameLevel == 3) {
            return "Rising Star - Festival invitations coming in";
        } else {
            return "Superstar - Stadium glory!";
        }

    }




}
