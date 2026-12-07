package Java.Oops;

public class Diamond {

}

interface A {
    default void show() {
        System.out.println("A");
    }
}

interface B {
    default void show() {
        System.out.println("B");
    }
}

class Child implements A, B {

    @Override
    public void show() {
        A.super.show();
    }
}