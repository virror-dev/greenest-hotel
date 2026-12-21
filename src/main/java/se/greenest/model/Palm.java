package se.greenest.model;

public class Palm extends Plant {
    public Palm(int id, String name, double lengthMeters) {
        super(id, name, PlantType.PALM, lengthMeters);
    }

    public Palm(String name, double lengthMeters) {
        super(name, PlantType.PALM, lengthMeters);
    }

    @Override
    public double calculateDailyLiquidLiters() {
        return 0.5 * getLengthMeters();
    }

    @Override
    public LiquidType getLiquidType() {
        return LiquidType.TAP_WATER;
    }
}
