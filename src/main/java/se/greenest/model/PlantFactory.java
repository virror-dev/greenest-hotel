package se.greenest.model;

public class PlantFactory {
    public static Plant createPlant(PlantType type, String name, double lengthMeters) {
        switch (type) {
            case PALM:
                return new Palm(name, lengthMeters);
            case CACTUS:
                return new Cactus(name, lengthMeters);
            case CARNIVOROUS:
                return new CarnivorousPlant(name, lengthMeters);
            default:
                return null;
        }
    }
}
