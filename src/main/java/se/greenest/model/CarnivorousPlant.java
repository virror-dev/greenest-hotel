package se.greenest.model;

public class CarnivorousPlant extends Plant {
    private static final double BASE_LIQUID_LITERS = 0.1;
    private static final double LITERS_PER_METER = 0.2;

    public CarnivorousPlant(int id, String name, double lengthMeters) {
        super(id, name, PlantType.CARNIVOROUS, lengthMeters);
    }

    public CarnivorousPlant(String name, double lengthMeters) {
        super(name, PlantType.CARNIVOROUS, lengthMeters);
    }

    @Override
    public double calculateDailyLiquidLiters() {
        return BASE_LIQUID_LITERS + (LITERS_PER_METER * getLengthMeters());
    }

    @Override
    public LiquidType getLiquidType() {
        return LiquidType.PROTEIN_DRINK;
    }
}
