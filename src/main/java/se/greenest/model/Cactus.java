package se.greenest.model;

public class Cactus extends Plant {
    private static final double DAILY_LIQUID_LITERS = 0.02;

    public Cactus(int id, String name, double lengthMeters) {
        super(id, name, PlantType.CACTUS, lengthMeters);
    }

    public Cactus(String name, double lengthMeters) {
        super(name, PlantType.CACTUS, lengthMeters);
    }

    @Override
    public double calculateDailyLiquidLiters() {
        return DAILY_LIQUID_LITERS;
    }

    @Override
    public LiquidType getLiquidType() {
        return LiquidType.MINERAL_WATER;
    }
}
