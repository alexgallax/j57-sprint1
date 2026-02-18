package edu.praktikum.sprint1;

public class Main {

    public static void main(String[] args) {
        Soyuz soyuz1 = new Soyuz();
        Soyuz soyuz2 = new Soyuz(2);
        DragonCargo dragonCargo = new DragonCargo(2.5);

        SpacePort spacePort = new SpacePort();

        spacePort.launchShip(soyuz1);
        spacePort.launchShip(soyuz1, 5);
    }
}
