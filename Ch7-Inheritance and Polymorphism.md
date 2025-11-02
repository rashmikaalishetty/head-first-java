### Inheritance

![Inheritance](images/Inheritance.png)

I made the Amoeba class override the rotate() method of the rotate() and playSound() methods of the superclass Shape. Overriding just means that a subclass redefines one of its inherited methods when it needs to change or extend the behavior of that method.

An inheritance relationship means that the subclass inherits the members(instance variables & methods) of the superclass.

**Instance variables are not overridden because they
don’t need to be. They don’t define any special behavior, so a subclass can give an inherited instance variable any value it chooses.**

Invoking a method on a reference to a subclass object means the JVM starts looking first in the subclass. If the JVM doesn't find the version of the method in subclass, it starts walking back up the inheritance hierarchy until it finds the match(Lowest match wins).

### Using IS-A and HAS-A

when one class inherits from another, we say that the subclass
extends the superclass. When you want to know if one thing should extend another, apply the IS-A test.

If class B extends class A, class B IS-A class A. This is true anywhere in the inheritance tree. If class C extends class B, class C passes the IS-A test for both B and A.

**Keep in mind that the inheritance IS-A relationship works in only one direction!**

```note
Q.What if the superclass wants to use the subclass version of the method?

A.There’s no sort of reverse or backward inheritance. Think about it, children inherit from parents, not the other way around.
```

```note
Q. In a subclass, what if I want to use BOTH the superclass version and my overriding subclass version of a method?

A.You can do this! And it’s an super.

public void roam() {
super.roam();
roam(), // my own roam stuff
}

It’s like saying, “first go run the superclass version, then come back and finish with my own code
```

How to know what a subclass can inherit from its superclass

A superclass can choose whether or not it wants a subclass to inherit a particular member by the level of access the particular member is given.

There are four access levels moving from most restrictive to least, the four access levels are:
![accessModifiers](images/acess-modifiers.png)

**Access levels control who sees what, and are crucial to having well-designed, robust Java code.**

```note
public members are inherited
private members are not inherited
```

### Rules for a better Inheritance design

1. DO use inheritance when one class is a more specific type of a superclass. Example: Willow is a more specific type of Tree, so Willow extends Tree makes sense.

2. DO consider inheritance when you have behavior that should be shared among multiple classes of the same general type. Example: Square, Circle, and Triangle all need to rotate and play sound, so putting that functionality in a superclass Shape.

3. DO NOT use inheritance just so that you can reuse code from another class, if the relationship between the superclass and subclass violate either of the above two rules.

4. DO NOT use inheritance if the subclass and superclass do not pass the IS-A test.

### Advantages of Inheritance

You get a lot of OO mileage by designing with inheritance. You can get rid of duplicate code by abstracting out the behavior common to a group of classes, and sticking that code in a superclass.

That way when you need to modify it, you have only one place to update, and the change is magically reflected in all the classes that inherit that behavior.

**Just deliver the newly changed superclass, and all classes that extend it will automatically use the new version.**

### How Polymorphism works

Dog myDog = new Dog();
![object](images/object.png)

But with polymorphism, the reference type and the object type can be different.
![poly](images/polymorphism.png)

With polymorphism, the reference type can be a superclass of the
actual object type.

![Animal](images/AnimalEx.png)

**You can have polymorphic arguments and return types.**

![Args](images/PolymorphicArguments.png)

```note
If I write my code using polymorphic arguments, where I declare the method parameter as a superclass type, I can pass in any subclass object at runtime. Cool. Because that also means I can write my code, go on vacation, and someone else can add new subclass types to the program and my methods will still work
```

**With polymorphism, you can write code that doesn’t have to change when you introduce new subclass types into the program.**

```note
Q. Can you extend any class? Or is it like class members where if the class is private you can’t inherit it

A. There are three things that can prevent a class from being subclassed.

1. Access control.
2. A final class means that it’s the end of the inheritance line. Nobody, ever, can extend a final class.
3. If a class has only private constructors, it can’t be subclassed.

```

### Rules for overriding

The methods are the contract.
Remember, the compiler looks at the reference type to decide whether you can call a particular method on that reference.

Appliance appliance = new Toaster();

With an Appliance reference to a Toaster, the compiler cares only if class Appliance has the method you’re invoking on an Appliance reference. But at runtime, the JVM does not look at the reference type (Appliance) but at the actual Toaster object on the heap.

1. Arguments must be the same, and return types must be compatible.

**Remember, a subclass object is guaranteed to be able to do anything its superclass declares,so it’s safe to return a subclass where the superclass is expected.**

2. The method can’t be less accessible.

That means the access level must be the same, or friendlier. You
can’t, for example, override a public method and make it private.

### Overloading a method

Method overloading is nothing more than having two methods with the same name but different argument lists.

**It has nothing to do with inheritance and polymorphism.**

1. The return types can be different.

2. You can’t change ONLY the return type.

3. You can vary the access levels in any direction.
