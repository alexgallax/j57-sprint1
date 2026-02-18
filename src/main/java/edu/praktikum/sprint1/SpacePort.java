package edu.praktikum.sprint1;

public class SpacePort {

    public void launchShip(Soyuz soyuz) {
        if (soyuz.systemCheck()) {
            soyuz.launch();
        }
    }

    public void launchShip(Soyuz soyuz, int count) {
        for (int i = 0; i < count; i++) {
            launchShip(soyuz);
        }
    }

    public void launchShip(DragonCargo dragonCargo) {
        if (dragonCargo.systemCheck()) {
            dragonCargo.launch();
        }
    }
}
