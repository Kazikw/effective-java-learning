package org.example.ex3;

public class GamePlay {
    VolumeSettings volumeSettings;
    int x;
    int y;
    GamePlay(){
        this.volumeSettings = VolumeSettings.getInstance();
        x = 10;
        y = 10;
    }
}