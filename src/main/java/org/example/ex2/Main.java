package org.example.ex2;

public class Main {
    public static void main(String[] args){
        GameCharacter.Builder towerBuilder = GameCharacter.Builder.buildTower(1);
        GameCharacter Tower1 = new GameCharacter(towerBuilder);
        System.out.println(Tower1.toString());
        Tower1.toString();

    }
}
