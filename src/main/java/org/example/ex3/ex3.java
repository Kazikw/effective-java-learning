package org.example.ex3;

import java.lang.reflect.Constructor;

public class ex3 {
    public static void main(String[] args){
        //breaking Singleton
        VolumeSettings legalInstance = VolumeSettings.getInstance();
        try {
            Constructor<VolumeSettings> constructor = VolumeSettings.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            VolumeSettings illegalInstance = constructor.newInstance();
            System.out.println("Hash legalnego obiektu:   " + legalInstance.hashCode());
            System.out.println("Hash nielegalnego obiektu: " + illegalInstance.hashCode());//na sile da sie obejsc
        } catch (Exception e) {
            throw new RuntimeException(e);
        }


        //normal use
        GamePlay gamePlay = new GamePlay();
        Menu menu = new Menu();
//        while (menu.volumeSettings.hashCode() == gamePlay.volumeSettings.hashCode()){
//            System.out.println("If falls in inf loop. VolumeSettings is Singleton");
//            menu = new Menu();
//            gamePlay = new GamePlay();
//        }
    }
}