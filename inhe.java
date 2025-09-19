public class inhe{
    public static void main(String[] args) {
        BabyDog d=new BabyDog();
        d.weep();
        d.bark();
        d.eat();
    }
}

class Animal{
    void eat(){
        System.out.println("eating 123");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("barking");
    }
}

class BabyDog extends Dog{
    void weep(){
        System.out.println("weeping");
    }
}