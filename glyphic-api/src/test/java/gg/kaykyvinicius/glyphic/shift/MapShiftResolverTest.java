package gg.kaykyvinicius.glyphic.shift;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MapShiftResolverTest {

    @Test
    void resolvesRegisteredShift() {
        ShiftResolver resolver = MapShiftResolver.builder()
                .shift("menu_profile", -8)
                .build();

        assertEquals(-8, resolver.resolve("menu_profile"));
    }

    @Test
    void unknownIdFallsBackToZeroByDefault() {
        ShiftResolver resolver = MapShiftResolver.builder().build();

        assertEquals(0, resolver.resolve("does_not_exist"));
    }

    @Test
    void unknownIdFallsBackToConfiguredDefault() {
        ShiftResolver resolver = MapShiftResolver.builder()
                .defaultShift(-4)
                .build();

        assertEquals(-4, resolver.resolve("does_not_exist"));
    }
}