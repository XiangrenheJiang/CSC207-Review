package oop;

//Access Modifier
//default: package only
//public: entire project
//private: only this class
//protected: only this class and all its child classes + same package

public class Dog extends Animal {
    public Dog(String name, int age){
        super(name, age);
        System.out.println("我是小狗" + name + "~");
    }

    @Override
    public String speak() {
        return "汪汪汪~~~";
    }


}
