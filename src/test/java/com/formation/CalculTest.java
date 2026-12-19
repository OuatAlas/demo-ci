package com.formation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
class CalculTest {
    @Test
    void additionDeuxEntiers() {
        assertEquals(5, new Calcul().addition(2, 3));
    }
}