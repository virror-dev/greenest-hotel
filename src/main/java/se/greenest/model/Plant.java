package se.greenest.model;

// Interface: Plant implementerar Waterable
public abstract class Plant implements Waterable {
    private final int id;
    private final String name;
    private final PlantType plantType;
    private final double lengthMeters;

    public Plant(int id, String name, PlantType plantType, double lengthMeters) {
        this.id = id;
        this.name = name;
        this.plantType = plantType;
        this.lengthMeters = lengthMeters;
    }

    public Plant(String name, PlantType plantType, double lengthMeters) {
        this(0, name, plantType, lengthMeters);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public PlantType getPlantType() {
        return plantType;
    }

    public double getLengthMeters() {
        return lengthMeters;
    }

    @Override
    public String toString() {
        return name + " (" + plantType.getDisplayName() + ", " + lengthMeters + " m)";
    }
}
