public class Hierarchial{
    public static void main(String args[]) {
        Fish shark = new Fish();
        shark.eat();
        shark.breathe();
    }

}

 //Base class
    class Animal {
        String color;

        void eat() {
            System.out.println("eats");
        }

        void breathe() {
            System.out.println("Breathes");
        }
    }
    
    //derived class
    class Fish extends Animal {
        int fins;

        void swim() {
            System.out.println("swims in water");
        }
    }


    class bird extends Animal {
        int legs;

        void fly() {
            System.out.println("fly");
        }
    }

    
     //derived class
    class Mammal extends Animal {
        int legs;

        void walk() {
            System.out.println("walks");
        }
    
    }
    
