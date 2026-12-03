package src;

public class Students {
 public static void main(String args[]){
    class Animal {
                void eat() {
                    System.out.println("Eating");
                }
            }

    class Dog extends Animal {
                void bark() {
                    System.out.println("Barking");
                }
            }

            //No need to create object for Animal because it is inherited to Dog class

    Dog obj=new Dog();    
    obj.eat();
    obj.bark();
 }
}
