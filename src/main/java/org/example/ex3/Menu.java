package org.example.ex3;
public class Menu {
    VolumeSettings volumeSettings;
    String otherVars = "Calass Vars";

    public Menu(){
        this.volumeSettings = VolumeSettings.getInstance();
    }

}