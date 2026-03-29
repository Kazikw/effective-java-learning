package org.example.exEnum;

public enum PizzaStatus {

    ORDERED(1), BAKING(15), DELIVERY(30), FINISHED(20);// if use constructor
    //Need to be initialized!
    PizzaStatus(int deliveryTime) {
        this.deliveryTime = deliveryTime;
    }
    int deliveryTime;

    boolean isReadyToEat(PizzaStatus pizzaStatus){
        if (pizzaStatus.equals(FINISHED)){
            return true;
        }
        return false;
    }
    PizzaStatus nextStep(PizzaStatus pizzaStatus){
        int nextStepNumber = PizzaStatus.valueOf(pizzaStatus.name()).ordinal();
        if (nextStepNumber == PizzaStatus.values().length-1){
            return pizzaStatus;
        }
        return PizzaStatus.values()[nextStepNumber];
    }
//    public abstract void dupa();

    public static void main(String[] args){
        PizzaStatus pizzaStatus = PizzaStatus.DELIVERY;
        System.out.println(pizzaStatus);
        pizzaStatus = pizzaStatus.nextStep(pizzaStatus);
        System.out.println(pizzaStatus);
        return;
    }

}
