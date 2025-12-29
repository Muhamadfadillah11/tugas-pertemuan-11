package Tugaspertemuan11;
enum Level {
    BEGINNER(0), INTERMEDIATE(100), EXPERT(500);

    private final int minPoint;

    // Constructor Enum
    Level(int minPoint) {
        this.minPoint = minPoint;
    }

    public int getMinPoint() {
        return minPoint;
    }
}

public class Latihan2 {
    public static void main(String[] args) {
        for (Level lvl : Level.values()) {
            System.out.println("Level: " + lvl + " | Poin Minimal: " + lvl.getMinPoint());
        }
    }
}