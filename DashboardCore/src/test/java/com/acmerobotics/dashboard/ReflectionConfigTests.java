package com.acmerobotics.dashboard;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.acmerobotics.dashboard.config.reflection.ReflectionConfig;
import com.acmerobotics.dashboard.config.variable.CustomVariable;
import org.junit.jupiter.api.Test;

public class ReflectionConfigTests {
    public static class Gains {
        public static int shared = 0;
        public double p = 1.0;
    }

    public static class ArrayOfObjects {
        public static Gains[] GAINS = {new Gains()};
    }

    @Test
    public void objectsInsideArraysExposeInstanceFields() {
        CustomVariable root = ReflectionConfig.createVariableFromClass(ArrayOfObjects.class);
        CustomVariable gains =
                (CustomVariable) ((CustomVariable) root.getVariable("GAINS")).getVariable("0");

        assertEquals(1, gains.size());
        assertEquals(1.0, gains.getVariable("p").getValue());
    }
}
