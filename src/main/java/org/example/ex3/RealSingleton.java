package org.example.ex3;

import java.io.ObjectStreamException;

public enum RealSingleton {
    INSTANCE;
    float music;
    float effects;
    float shoots;

    RealSingleton() {
        this.music = (float) Math.random();
        this.effects = (float) Math.random();
        this.shoots = (float) Math.random();
    }}
