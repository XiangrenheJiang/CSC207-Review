package oop;

public class Cat extends Animal { // 代表它是Animal的child class
    public Cat(String name, int age){
        super(name, age);
        System.out.println("我是胖咪" + name + "!");
    }

    @Override
    public String speak() {
        return "喵~";
    }
}
