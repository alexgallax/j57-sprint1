package edu.praktikum.sprint1;

public class DragonCargo {

    private double shipWeight = 4.0;
    private double maxCargo = 6.0;
    private double cargoWeight;

    public DragonCargo(double cargoWeight) {
        this.cargoWeight = cargoWeight;
    }

    public boolean systemCheck() {
        return cargoWeight <= maxCargo;
    }

    public void launch() {
        System.out.println("Dragon взлетел");
    }
}
