package org.example.ex1;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Getter
@Setter
public class GameCharacter {
    CharacterType characterType;
    int Hp;
    int attack;
    int defense;
    ArrayList<String> ListOfObjects;
    GameCharacter(){
        this.setListOfObjects( new ArrayList<String>());
    }

    public static GameCharacter factoryGuardian(){
        GameCharacter newGuardian = new GameCharacter();
        initGuardian(newGuardian);
        return newGuardian;
    }
    private static void initGuardian(GameCharacter characterToInit){
        characterToInit.setCharacterType(CharacterType.Guardian);
        characterToInit.setHp(100);
        characterToInit.setDefense(25);
        characterToInit.setAttack(33);
        List<String> listOfEquippment = Arrays.asList("sord", "shield", "armor");
        listOfEquippment.forEach(item ->{
            characterToInit.getListOfObjects().add(item);
        });
    }
    public static GameCharacter factoryArcher(){
        GameCharacter newArcher = new GameCharacter();
        initArcher(newArcher);
        return newArcher;
    }
    private static void initArcher(GameCharacter characterToInit){
        characterToInit.setCharacterType(CharacterType.Archer);
        characterToInit.setHp(55);
        characterToInit.setDefense(12);
        characterToInit.setAttack(30);
        List<String> listOfEquippment = Arrays.asList("arrow", "archerClothes");
        listOfEquippment.forEach(item ->{
            characterToInit.getListOfObjects().add(item);
        });
    }
    private void characterInfo(){
        System.out.println(this.getCharacterType());
        System.out.println(this.getAttack());
        System.out.println(this.getHp());
        System.out.println(this.getDefense());
        this.getListOfObjects().forEach(item ->{
            System.out.println(item);
        });
    }

    public static void main(String[] args){
        GameCharacter archer = factoryArcher();
        GameCharacter guardian = factoryGuardian();
        System.out.println(archer.toString());
        archer.characterInfo();
        System.out.println("-".repeat(20) + "GUARDIAN" + "-".repeat(20));
        System.out.println(guardian.toString());
        guardian.characterInfo();;
    }


}
