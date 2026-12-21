package se.greenest.model;

public enum PlantType {
    PALM("Palm"),
    CACTUS("Kaktus"),
    CARNIVOROUS("Köttätande växt");

    private final String displayName;

    PlantType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
