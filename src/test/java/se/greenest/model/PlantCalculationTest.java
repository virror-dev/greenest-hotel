package se.greenest.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlantCalculationTest {
    private static final double DELTA = 0.0001;

    @Test
    void cactusIggeNeedsFixedLiquid() {
        Plant igge = new Cactus("Igge", 0.5);
        assertEquals(0.02, igge.calculateDailyLiquidLiters(), DELTA);
        assertEquals(LiquidType.MINERAL_WATER, igge.getLiquidType());
    }

    @Test
    void palmLauraNeedsHalfLiterPerMeter() {
        Plant laura = new Palm("Laura", 5.0);
        assertEquals(2.5, laura.calculateDailyLiquidLiters(), DELTA);
        assertEquals(LiquidType.TAP_WATER, laura.getLiquidType());
    }

    @Test
    void carnivorousMeatloafNeedsBaseAndPerMeter() {
        Plant meatloaf = new CarnivorousPlant("Meatloaf", 0.7);
        assertEquals(0.24, meatloaf.calculateDailyLiquidLiters(), DELTA);
        assertEquals(LiquidType.PROTEIN_DRINK, meatloaf.getLiquidType());
    }

    @Test
    void palmOlofNeedsHalfLiter() {
        Plant olof = new Palm("Olof", 1.0);
        assertEquals(0.5, olof.calculateDailyLiquidLiters(), DELTA);
    }
}
