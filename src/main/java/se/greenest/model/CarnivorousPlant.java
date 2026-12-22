package se.greenest.model;

public class CarnivorousPlant extends Plant {
    public CarnivorousPlant(int id, String name, double lengthMeters) {
        super(id, name, PlantType.CARNIVOROUS, lengthMeters);
    }

    public CarnivorousPlant(String name, double lengthMeters) {
        super(name, PlantType.CARNIVOROUS, lengthMeters);
    }

    @Override
    public double calculateDailyLiquidLiters() {
        return 0.1 + (0.2 * getLengthMeters());
    }

    @Override
    public LiquidType getLiquidType() {
        return LiquidType.PROTEIN_DRINK;
    }
}
