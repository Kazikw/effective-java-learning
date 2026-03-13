package org.example.ex2;

import lombok.Getter;
import lombok.Setter;
import org.example.ex1.CharacterType;

import java.util.ArrayList;

public class GameCharacter {
    CharacterType characterType;
    int hp;
    int attack;
    int defense;
    int mana;
    int exp;
    int lvl;
    ArrayList<String> ListOfObjects;
    @Setter
    @Getter
    public static class Builder{
        CharacterType characterType;
        int hp;
        int attack;
        //optionals:
        int defense = 0;
        int mana = 0;
        int exp = 0;
        int lvl = 0;
        private Builder(int hp, int attack){
            this.hp = hp;
            this.attack = attack;
        }
        public static Builder buildTower(int lvl){
            Builder newInstance = new Builder(100+50*lvl, 25*lvl);
            newInstance.characterType = CharacterType.TOWER;
            newInstance.lvl = lvl;
            newInstance.setDefense(20);
            return newInstance;
        }
    }
    public GameCharacter(Builder builder){
        this.characterType = builder.getCharacterType();
        this.hp = builder.getHp();
        this.attack = builder.getAttack();
        this.defense = builder.getDefense();
        this.mana = builder.getMana();
        this.exp = builder.getExp();
        this.lvl = builder.getLvl();
    }

    @Override
    public String toString() {
        String outPutString;
        outPutString = "characterType"+ this.characterType +" attack: " + this.attack + " ";
        return outPutString;}
}
