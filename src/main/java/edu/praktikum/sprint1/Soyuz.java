package edu.praktikum.sprint1;

public class Soyuz {

    private int crewSize = 3;
    private double shipWeight = 7.5;

    public Soyuz() {

    }

    public Soyuz(int crewSize) {
        this.crewSize = crewSize;
    }

    public boolean systemCheck() {
        return crewSize > 0;
        /**
         * Другой вариант:
         * if (crewSize > 0) {
         *     return true;
         * } else {
         *     return false;
         * }
         */
    }

    public void launch() {
        System.out.println("Союз запущен");
    }
}
