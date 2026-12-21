package se.greenest.model;

public class Cactus extends Plant {
    public Cactus(int id, String name, double lengthMeters) {
        super(id, name, PlantType.CACTUS, lengthMeters);
    }

    public Cactus(String name, double lengthMeters) {
        super(name, PlantType.CACTUS, lengthMeters);
    }

    @Override
    public double calculateDailyLiquidLiters() {
        return 0.02 * getLengthMeters();
    }

    @Override
    public LiquidType getLiquidType() {
        return LiquidType.MINERAL_WATER;
    }
}
