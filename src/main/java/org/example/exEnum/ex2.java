package org.example.exEnum;

public class ex2 {

    public enum Operation{
        ADD{
//            @Override
            public double apply(double x, double y) {
                return x+y;
            }
        }, SUBTRACT{
            @Override
            public double apply(double x, double y) {
                return x-y;
            }
        }
        , MULTIPLY{
            public double apply(double x, double y){
                return x*y;
            }
        }, DIVIDE{
            @Override
            public double apply(double x, double y) {
                if (y == 0){
                    throw new ArithmeticException("divideing by zero");
                }
                else {
                    return x/y;
                }
            }
        };

        public abstract double apply(double x, double y);

    }

    public static void main(String[] args) {
        int a = 10;
        int b = 2;
        Operation[] operations = Operation.values();
        for (Operation op: operations){
            System.out.println(op.apply(a,b));
        }
        b = 0;
        for (Operation op: operations){
            System.out.println(op.apply(a,b));
        }
    }
}
