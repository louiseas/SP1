public class Song {

    String[] repertoire;

    Song(String[] repertoire) {
        this.repertoire = repertoire;
    }

    void printRepertoire() {
        System.out.println();
        String[] repertoir = {"Electric Dreams", "Midnight Run", "Broken Strings", "Neon Lights"};
        System.out.println("Repertoire (" + repertoir.length + " songs):");
        for (String songs : repertoir) {
            System.out.println("-" + songs);
        }
        System.out.println();
    }
}
