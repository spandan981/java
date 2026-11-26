class Animal
{
void eat()
{
	System.out.println("eating...");
}
}
class Dog extends Animal
{
void bark()
{
	System.out.println("barking...");
    }
}
class Cat extends Animal
{
void meow()
{
	System.out.println("meowing...");
    }
}
class Cow extends Animal
{
	void disp()
	{
		System.out.println("cow is sleeping");
	}
}
class TestInheritance3
{
public static void main(String args[])
{
Cat c=new Cat();			
c.meow();	//meowing...
c.eat();			//eating...
Cow d = new Cow();
d.disp();
d.eat();
Dog e = new Dog();
e.eat();
e.bark();
}
}
