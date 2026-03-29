package org.example.ex3;

import java.lang.reflect.Constructor;

public class EnumHack {
    public static void main(String[] args) {
        try {
            // 1. Pobieramy legalną instancję
            VolumeSettings legalInstance = VolumeSettings.INSTANCE;
            System.out.println("Legalny obiekt pobrany.");

            // 2. Pobieramy tablicę wszystkich konstruktorów (bo Enum ukrywa parametry)
            Constructor<?>[] constructors = VolumeSettings.class.getDeclaredConstructors();
            Constructor<?> constructor = constructors[0]; // Bierzemy pierwszy (i jedyny) konstruktor

            // 3. Próbujemy zdjąć zabezpieczenia!
            constructor.setAccessible(true);
            System.out.println("Zabezpieczenia private zdjęte...");

            // 4. Moment prawdy - próbujemy stworzyć drugi obiekt Enuma!
            // Przekazujemy "HACK" i 1, bo Enum pod spodem wymaga Stringa i inta
            System.out.println("Próbuję wymusić utworzenie drugiego obiektu...");
            VolumeSettings illegalInstance = (VolumeSettings) constructor.newInstance("HACK", 1);

            System.out.println("Jeśli widzisz ten napis, to Java została pokonana!");

        } catch (Exception e) {
            // Łapiemy błąd, żeby zobaczyć, jak Java się broni
            System.err.println("BŁĄD! Ochrona Javy zadziałała:");
            e.printStackTrace();
        }
    }
}