package oop;

// Abstract Class
// 和Regular Class 一模一样, 有instance/static fields, instance/static methods
// 唯二的区别: (1) 不能被创建: 如果Animal是Abstract, 那就不可以写: Animal Kx = new Animal()
//           (2) 有Abstract Methods

// Abstract Method:
// 只有method header
// 任何child class 都必须完成(implement) 这个method的body




public abstract class Animal {
    //attributes / fields / instance variable
    private String name; //现在Driver里就没法直接使用了, 因为是private, 需要使用Accessor
    private int age;
    public static int numberOfAnimals = 0; // static的意思是绑定在class本身的.而instance variable是跟着每一个独立的                                              instance的

    public Animal(String name, int age){
        this.name = name;
        this.age = age;
        numberOfAnimals += 1;


    }

    // 需要使用Accessor:

    public String getName() {
        System.out.println("我叫" + name);
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        System.out.println("我今年" + age + "岁了");
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String eat(String food){
        return "我在吃" + food;
    }

    public abstract String speak();
}
