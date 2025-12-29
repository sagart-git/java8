package com.sample.functional.interfaces;

@FunctionalInterface
public interface ArithmaticOperation {
    public abstract double performOperation(double a,double b);

    default void showInfo(){
        System.out.println("This if functional interface \n " +
                " - Here @FunctionalInterface annotation used to tell compiler\n" +
                " this is functional interface if any other abstract method added then\n " +
                "compiler will throw compilation error\n" +
                " - By default if interface contain only 1 abstract method then it will be \n" +
                "treated as functional interface.\n" +
                " - Functional interface can contain n number of static and default methods\n");
    }

    static void staticMethod(){
        System.out.println("This method is static method from ArithmaticOperation interface");
    }
    static void staticMethod1(){
        System.out.println("This method is static method from ");
    }
}
