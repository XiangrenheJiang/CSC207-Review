package oop;

public class Driver {
    public static void main(String[] args) {
        Dog Kexin  = new Dog("Kexin", 6);
        Kexin.setName("Kexin");
        System.out.println(Kexin.eat("芝士🧀"));
        System.out.println(Kexin.numberOfAnimals); // 1,不是最好的写法, 因为numberOfAnimals是属于Animal的, 而不是Kexin
        System.out.println(Animal.numberOfAnimals); // 1

        Cat Pangmi = new Cat("四月", 4);
        Pangmi.setName("四月");
        System.out.println(Pangmi.eat("猫条🐱"));
        System.out.println(Kexin.numberOfAnimals); // 2
        System.out.println(Pangmi.numberOfAnimals); // 2
        System.out.println(Animal.numberOfAnimals); // 2


    }
}
