package org.example.exEnum;

import lombok.Getter;

//@Setter
@Getter
enum OrderStatus{
    NEW("nowe zamowienie", false),
    PAID(),
    SHIPPED("dostawa", false),
    DELIVERED("dostarczone", true),
    CANCELLED("anulowana ", true);
    String description;// private final; immutability
    boolean isFinal;
    //        public OrderStatus(){}
    OrderStatus(){}
    OrderStatus(String okDescription, Boolean isFinal){
        this.isFinal = isFinal;
        this.description = okDescription;
    }
}
public class ex1 {
    public static void main(String[] args) {
//        OrderStatus orderStatus;
//        for (order: OrderStatus.values();;){
//            System.out.println("Iteracja po enumach"+ );
//        }
        OrderStatus[] orderStatuses = OrderStatus.values();
        for (OrderStatus orderStatuse: orderStatuses){
            System.out.println(orderStatuse + " " + orderStatuse.getDescription());
        }
    }

}
