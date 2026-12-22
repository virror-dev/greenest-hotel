package se.greenest.model;

// Arv: Palm ärver från Plant
public class Palm extends Plant {
    private static final double LITERS_PER_METER = 0.5;

    public Palm(int id, String name, double lengthMeters) {
        super(id, name, PlantType.PALM, lengthMeters);
    }

    public Palm(String name, double lengthMeters) {
        super(name, PlantType.PALM, lengthMeters);
    }

    @Override
    public double calculateDailyLiquidLiters() {
        return LITERS_PER_METER * getLengthMeters();
    }

    @Override
    public LiquidType getLiquidType() {
        return LiquidType.TAP_WATER;
    }
}
