### Serious Polymorphism

#### Interface

It's a 100% abstract class.What’s an abstract class?It’s a class that can’t be instantiated

We know we can say:

1. Wolf aWolf = new Wolf();
2. Animal aHippo = new Hippo();
3. Animal aAnimal = new Animal();

It makes sense to create a Wolf object or a Hippo object or a Tiger object, but what exactly is an Animal object? What shape is it? What color, size, number of legs.

We need an Animal class, for inheritance and polymorphism. But we want programmers to instantiate only the less abstract subclasses of class Animal, not Animal itself. We want Tiger objects and Lion objects, not Animal objects by marking the class as
**abstract**

```note
Making a class abstract is easy—put the keyword
abstract before the class declaration:

abstract class Canine extends Animal {
public void roam() { }
}
```

**An abstract class means that nobody can ever make a new instance of that class. You can still use that abstract class as a declared reference type, for the purpose of polymorphism,**

![abstract](images/abstract.png)

### Abstract vs. Concrete

A class that’s not abstract is called a concrete class.

You don’t make an instance of a generic Component and put it on the screen; you make a JButton. In other words, you instantiate only a concrete subclass of Component, but never Component itself.

### Abstract methods

Besides classes, you can mark methods abstract, too.

An abstract class means the class must be **extended**; an abstract method means the method
must be **overridden**.

You might decide that some (or all) behaviors in an
abstract class don’t make any sense unless they’re implemented by a more specific subclass.What would a
generic eat() method look like?

**An abstract method has no body! Just end the declaration with the semicolon**

public abstract void eat();

**If you declare an abstract method, you MUST
mark the class abstract as well. You can’t have
an abstract method in a non-abstract class.**

If you put even a single abstract method in a class, you have to make the class abstract. But you can mix both abstract and non-abstract methods in the abstract class.

#### Use of abstract methods

So with an abstract method, you’re saying, “All subtypes of this type have THIS method” for the benefit of polymorphism.

#### Polymorphism in action

Every class in Java extends class **Object**.
Class Object is the mother of all classes; it’s the superclass of everything.

**Any class that doesn’t explicitly extend another
class, implicitly extends Object.**

So, since Dog extends Canine, it doesn’t directly extend Object (although it does extend it indirectly), and the same is true for
Canine, but Animal does directly extend Object.

![Object](images/extendsObject.png)

#### So what’s in this ultra-super-megaclass Object?

1. equals(Object o)
2. getClass()
3. hashCode()
4. toString()

and still more

```note
Q. Is class Object abstract?

A. No. Well, not in the formal Java sense anyway. Object is a non-abstract class because it’s
got method implementation code that all classes can inherit and use out of the box, without having to override the methods

Q. Then can you override the methods in Object?

A. Some of them. But some of them are marked final, which means you can’t override them.

Object o = new Ferrari();
o.goFast(); //Not legal!

bcoz at compile time itself, it check if goFast method is in Object class, if its not there it would say symbol not found error, though it works ar runtime, it wouldn't reach there only
```

#### Using polymorphic references of type Object has a price

```note
ArrayList<Object> myDogArrayList = new ArrayList<Object>();

Dog aDog = new Dog();
myDogArrayList.add(aDog);
Dog d = myDogArrayList.get(0);

NO!! Won’t compile!! When you use ArrayList<Object>, the get() method returns Object. The compiler knows only that the object inherits from Object( somewhere in its inheritance tree) but it doesn't know its a dog.

Everything comes out of an ArrayList<Object> as a reference of type Object, regardless of what the actual object is or what the reference type was when you added the object to the list.
```

**The compiler decides whether you can call a method based on the reference type, not the actual object type.**

Polymorphism means **many forms.**

#### Casting oobjects

Casting an object reference back to its real type.

```note
Object o = al.get(index);
Dog d = (Dog) o;
d.roam();
```

If you’re not sure it’s a Dog, you can use the instanceof operator to check. Because if you’re wrong when you do the cast, you’ll get a **ClassCastException** at runtime and come to a grinding halt.

```note
if (o instanceof Dog) {
Dog d = (Dog) o;
}
```

### Multiple Inheritance

![MultipleInheritance](images/Multiple%20Inheritance.png)

it can be a Really Bad Thing

But it isn’t possible, because multiple inheritance has a problem known as The Deadly Diamond of Death.

![DeadlyDiamondOfDeath](images/DeadlyDiamondOfDeath.png)

### Interface to the rescue!

The way in which interfaces side-step the DDD is surprisingly simple: make all the methods abstract! That way, the subclass must implement the methods
(remember, abstract methods must be implemented by the first concrete subclass), so at runtime the JVM isn’t confused about which of the two inherited versions it’s supposed to call.

**To DEFINE an interface:**

public interface Pet {...}

**To IMPLEMENT an interface:**

public class Dog extends Canine implements Pet {...}

```note
**Example**
public interface Pet {
public abstract void beFriendly();
public abstract void play();
}

Interfaces are implicitly public and abstract, so mentioning them is optional.
```

#### Purpose of Interface

The main purpose of interfaces is polymorphism because if you use interfaces instead of concrete
classes (or even abstract classes) as arguments and return types, you can pass anything that implements that interface.

if you write your code using interfaces, you don’t even have to give anyone a superclass to extend.

**Classes from different inheritance trees can implement the same interface.**

```note
When you use a class as a polymorphic type (like an array of type Animal or a method that takes a Canine argument), the objects you can stick in that type must be from the same inheritance tree.

But when you use an interface as a polymorphic type(like an array of Pets), the objects can be from anywhere in the inheritance tree. The only requirement is that the objects are from a class that implements the interface.
```

**Allowing classes in different inheritance trees to implement a common interface is crucial in the Java API.**

```note
Extend only one, but implement two.

Single Parents Only!! A Java class can have only one parent (superclass), and that parent class defines who you are. But you can implement multiple interfaces
```

How do you know whether to make a class, a subclass, an abstract class, or an interface?

- Make a class that doesn’t extend anything
  (other than Object) when your new class doesn’t
  pass the IS-A test for any other type.

- Make a subclass (in other words, extend a class) only when you need to make a more specific version of a class and need to override or add new behaviors.

- Use an abstract class when you want to define a template for a group of subclasses, and you have at least some implementation code that all subclasses could use and when you want to guarantee that nobody can make objects of that type.

- Use an interface when you want to define a role that other classes can play, regardless of where those classes are in the inheritance tree.
