package se.greenest.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class PlantPolymorphismTest {
    private static final double DELTA = 0.0001;

    @Test
    void listOfPlantsGivesCorrectLiquidAndType() {
        List<Plant> plants = new ArrayList<>();
        plants.add(new Cactus("Igge", 0.5));
        plants.add(new Palm("Laura", 5.0));
        plants.add(new CarnivorousPlant("Meatloaf", 0.7));
        plants.add(new Palm("Olof", 1.0));

        double[] expectedLiters = {0.02, 2.5, 0.24, 0.5};
        LiquidType[] expectedTypes = {
            LiquidType.MINERAL_WATER,
            LiquidType.TAP_WATER,
            LiquidType.PROTEIN_DRINK,
            LiquidType.TAP_WATER
        };

        int index = 0;
        for (Plant plant : plants) {
            // Polymorfism: rätt calculateDailyLiquidLiters() anropas per subklass
            assertEquals(expectedLiters[index], plant.calculateDailyLiquidLiters(), DELTA);
            assertEquals(expectedTypes[index], plant.getLiquidType());
            index++;
        }
    }

    @Test
    void factoryCreatesPalm() {
        Plant plant = PlantFactory.createPlant(PlantType.PALM, "Laura", 5.0);
        assertTrue(plant instanceof Palm);
        assertEquals("Laura", plant.getName());
        assertEquals(PlantType.PALM, plant.getPlantType());
    }

    @Test
    void factoryCreatesCactus() {
        Plant plant = PlantFactory.createPlant(PlantType.CACTUS, "Igge", 0.5);
        assertTrue(plant instanceof Cactus);
        assertEquals(PlantType.CACTUS, plant.getPlantType());
    }

    @Test
    void factoryCreatesCarnivorousPlant() {
        Plant plant = PlantFactory.createPlant(PlantType.CARNIVOROUS, "Meatloaf", 0.7);
        assertTrue(plant instanceof CarnivorousPlant);
        assertEquals(0.24, plant.calculateDailyLiquidLiters(), DELTA);
    }
}
