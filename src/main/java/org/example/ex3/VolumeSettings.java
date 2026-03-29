package org.example.ex3;

public class VolumeSettings {
    float music;
    float effects;
    float shoots;
    public static  final VolumeSettings INSTANCE = new VolumeSettings();
    private VolumeSettings(){
        this.music = (float) (Math.random()%100/100);
        this.effects = (float) (Math.random()%100/100);
        this.shoots = (float) (Math.random()%100/100);

    }
    public static VolumeSettings getInstance(){
        return INSTANCE;
    }
}