### Math methods

If you try to make an instance of class Math:

Math mathObject = new Math();
![MathError](images/MathErros.png)

Methods in the Math class don’t use any instance
variable values. And because the methods are “static,” you don’t need to have an instance of Math. All you need is the Math class.

#### The difference between regular (non-static) and static methods

The keyword static lets a method run without any
instance of the class.A static method means “behavior not dependent on an instance variable, so no instance/object is required. Just the class.”

#### Call a static method using a class name

Math.min(88,86);

#### Call a non-static method using a reference variable name

Song t2 = new Song();
t2.play();

#### What it means to have a class with static methods

Often (although not always), a class with static methods is not meant to be instantiated.This does not mean that a class with one or more static
methods should never be instantiated.

#### Static methods can’t use non-stati (instance) variables!

If you try to use an instance variable from
inside a static method, the compiler thinks,
“I don’t know which object’s instance variable you’re talking about!” If you have ten Duck objects on the any of them.

![Error](images/StaticError.png)

#### Static methods can’t use non-static methods, either!

What do non-static methods do? They usually use instance variable state to affect the behavior of the method. A getName() method returns the value of the name variable. Whose name? The object used to invoke the getName() method.

Q. What if you call a non-static method from a static method that doesn't use any instance variable?

A.No, bcoz what if in the future you want to change tha implementation of that method.

### Static variable: value is the same for ALL instances of the class

Imagine you wanted to count how many Duck instances are being created while your program is running. How would you do it? Maybe an instance variable that you increment in the constructor?

```note
class Duck {
int duckCount = 0;
public Duck() {
duckCount++; //this would always set duckCount to 1 each time a Duck was made
}
}
```

No, that wouldn’t work because duckCount is an instance variable, and starts at 0 for each Duck.

You need a class that’s got only a single copy of the variable, and all instances share that one copy. That’s what a static variable gives you: a value shared by all instances of a class. In other words, one value per class, instead of one value per instance.

```note
Static variables are shared.

All instances of the same
class share a single copy of
the static variables.

instance variables: 1 per instance
static variables: 1 per class
```

### Initializing a static variable

Static variables are initialized when a class is loaded.

And there are two guarantees about static initialization:

- Static variables in a class are initialized before any object of that class can be created.

- Static variables in a class are initialized before any static method of the class runs.

**static int playerCount = 0;**

The playerCount is initialized when the class is loaded.We explicitly initialized to 0 but we don't need to as by default it gets default values just like instance variables.

### static final variables are constants

A variable marked final means that—once initialized—it can never change.

public static final double PI = 3.141592653589793;

The variable is marked **public** so that any code can access it.

The variable is marked **static** so that you don’t need an instance of class Math

The variable is marked **final** because PI doesn’t change

### Initialize a final static variable:

1. `At the time you declare it`:

```note
public class ConstantInit2 {
public static final int X_VALUE = 25;
}
```

final variables are constants, so the name should be all uppercase, with an underscore separating the words.

2. `In a static initializer:`

```note
public class ConstantInit3 {
public static final double VAL;
static {
VAL = Math.random();
}
}
```

This code runs as soon as the class is loaded, before any static method is called and even before any static variable can be used.

**If you don’t give a value to a final variable
in one of those two places:**

```note
public class ConstantInit3 {
public static final double VAL;
}

ConstantInit3.java:2: error: vari- able VAL not initialized in the default constructor
public static final double VAL;
^
1 error
```

### final isn’t just for static variables

You can use the keyword final to modify non-static
variables too, including instance variables, local
variables, and even method parameters. In each case, it means the same thing: the value can’t be changed. But you can also use final to stop someone from overriding a method or making a subclass.

- A final variable means you can’t change its value.
- A final method means you can’t override the method.
- A final class means you can’t extend the class (i.e., you can’t make a subclass).

Q. A static method can’t access a non-static variable. But can a non-static method access a static variable?

A.Of course. A non-static method in a class can always call a static method in the class or access a static variable of the class.

Q. Why would I want to make a class final? Doesn’t that defeat the whole purpose of OO?

A.Yes and no. A typical reason for making a class final is for security. You can’t, for example, make a subclass of the String class. Imagine the havoc if someone extended the String class and substituted their own String subclass objects,
polymorphically, where String objects are expected. If you need to count on a particular implementation of the methods in a class, make the class final.

### Wrapper classes

#### Wrapping a primitive

Sometimes you want to treat a primitive like an object. For example, collections like ArrayList only work with Objects:

`wrapping a value`

int i = 288;
Integer iWrap = new Integer(i); //Give the primitive to the wrapper constructor. That’s it.

`unwrapping a value`

int unWrapped = iWrap.intValue(); //All the wrappers work like this. Boolean has a booleanValue(), Character has a charValue(), etc.

**Java will Autobox primitives for you**

![AutoBoxing](images/AutoBoxing.png)

### Fun with autoboxing

`Method arguments`
If a method takes a wrapper type, you can pass a reference to a wrapper or a primitive of the matching type. And of course the reverse is true—if a method takes a primitive, you can pass in either a compatible primitive or a reference to a wrapper of that primitive type.

`Return values` - Same with return values

`Boolean expressions`Any place a boolean value is expected, you can use either an expression that evaluates to a boolean (4 > 2), a primitive boolean, or a reference to a Boolean wrapper.

`Operations on numbers`

```note
Integer i = new Integer(42);
i++;
And that means you can also do things like:
Integer j = new Integer(5);
Integer k = j + 3;
```

the compiler simply converts the object to its primitive type before the operation.

`Assignments`
Integer intVal = x;

### But wait! There’s more! Wrappers have static utility methods too!

the wrappers have a bunch of really useful static methods.

For example, the parse methods take a String and give you back a primitive value.

String s = "2";
int x = Integer.parseInt(s);

```note
But if you try to do this:
String t = "two";
int y = Integer.parseInt(t);

Uh-oh. This compiles just fine, but anything that can't be parsed as a number will cause NumberFormatException
```
