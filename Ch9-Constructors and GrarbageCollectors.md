### Garbage Collection

Once objects are abandoned, the heartless Garbage Collector (gc) can vaporize it, reclaiming the memory that object was using.

#### The Stack and the Heap: where things live

When a JVM starts up, it gets a chunk of memory from the underlying OS and uses it to run your Java program.

![memory](images/memory.png)

#### Types of Variables:

![variables](images/TypesOfVariables.png)

#### Methods are stacked

The method on the top of the stack is always the currently executing method.

If method foo() calls method bar(), method bar() is stacked on top of method foo().

![callStack](images/callStack.png)

#### What about local variables that are objects?

Remember, a non-primitive variable holds a reference to an object, not the object itself

If the local variable is a reference to an object, only the variable (the reference/remote control) goes on the stack.

#### If local variables live on the stack, where do instance variables live?

Instance variables live on the Heap, inside the object they belong to.

![InstanceVariables](images/InstanceVaribales.png)

Remember that the values of an object’s instance variables live inside the object.

If the objects instance variables are primitives, then the Java makes space based on primitive type but if its an object , then it just holds the reference i.e remote control of the object it holds.

#### The miracle of object creation

Are we calling a method named Duck()? Because it sure looks like it.

Duck myDuck = new Duck();

**No.
We’re calling the Duck constructor.**

A constructor does look and feel a lot like a method but it’s not a method.It’s got the code that runs when you say new. In other words, the code that runs when you instantiate an object.

A constructor has the code that runs when you
instantiate an object. In other words, the code that runs when you say new on a class type.
Every class you write has a constructor, even if you don’t write it yourself.

You can write a constructor for your class but if you don’t, **the compiler writes one for you!**

```note
Here’s what the compiler’s default constructor looks like:
public Duck() {
}
```

![Constructor](images/Constructor.png)

The key feature of a constructor is that it runs before the object can be assigned to a reference.

In other words, before anyone can use the remote control for an object, the object has a chance to help construct itself.

### Examples where constructors are used

- Increment a counter to track how many objects of this class type have been made.
- Assign runtime-specific state (data about what’s happening NOW).
- Assign values to the object’s important instance variables.
- Get and save a reference to the object that’s creating the new object.
- Add the object to an ArrayList.
- Create HAS-A objects.

#### Initializing the state of a new Duck

Most people use constructors to initialize the state of an object. In other words, to make and assign values to the object’s instance
variables.

```note
public Duck()
{
size = 34;
}
```

**Instance variables do have a default value. 0 or
0.0 for numeric primitives, false for booleans, and null for references.**

#### Using the constructor to initialize important Duck state

Let the user make a new Duck and set the Duck’s size all in one call. The call to new. The call to the Duck constructor.

The best place to put initialization code is in the constructor. And all you need to do is make a
constructor with arguments

#### Make it easy to make a Duck , Be sure you have a no-arg constructor

Imagine that you want Duck users to have TWO options for making a Duck—one where they supply the Duck size (as the constructor argument) and one where they don’t specify a size and thus get your default Duck size.

You really want TWO ways to
make a new Duck:

```note
public class Duck2 {
int size;
public Duck2() {
// supply default size
size = 27;
}
public Duck2(int duckSize) {
// use duckSize parameter
size = duckSize;
}
}

To make a Duck when you know the size:
Duck2 d = new Duck2(15);

To make a Duck when you do not know
Duck2 d2 = new Duck2();
```

If you have more than one constructor in a class,
it means you have overloaded constructors.

### Overloaded and Default constructors

**Doesn’t the compiler always make a no-arg constructor for you?**
No

Even if you write a constructor with arguments, compiler doesn't automatically include no arg constructor.The compiler gets involved with constructor-making only if you don’t say anything at all about constructors.

`Overloaded constructors` means you have
more than one constructor in your class.

To compile, each constructor must have a
different argument list!

**A constructor that takes a String followed by an int is not the same as one that takes an int
followed by a String.**

![ConstructorArgs](images/ConstructorArgs.png)

Q. Do constructors have to be public?

A. No. Constructors can be public, protected, private, or default (which means no access modifier at all)

#### The role of superclass constructors in an object’s life

**All the constructors in an object’s
inheritance tree must run when you
make a new object.**

Even abstract classes have constructors. Although
you can never say new on an abstract class, an abstract class is still a superclass, so its
constructor runs when someone makes an instance of a concrete subclass.

When a constructor runs, it immediately calls its
superclass constructor, all the way up the chain until you get to the class Object constructor.

![Chaining](images/ConstructorChaining.png)

The Hippo constructor is invoked first but the superclass Animal constructor will finish first.

### How do you invoke a superclass constructor?

You just put super()

```note
public class Duck extends Animal{
  int size;
  pubic Duck(int newSize){
    super();
    size = newSize;
  }
}
```

Q. And how is it that we’ve gotten away without calling super() before?

A. Our good friend the compiler puts in a call to super() if you don’t.

**The compiler inserted call to super() is always a no-arg call. If the superclass has overloaded constructors, only the no-arg constructor is called.**

### Can the child exist before the parents?

while the Hippo constructor is the first to be invoked (it’s the first thing on the Stack), it’s the last one to complete! Each subclass constructor immediately invokes its own superclass constructor, until the Object
constructor is on the top of the Stack.

### Superclass constructors with arguments

![Superwithargs](images/SuperclasswithArgs.png)

### Invoking one overloaded constructor from another

Just imagine that the keyword **this** is a reference to the current object.You can say **this()** only within a constructor, and it must be
the first statement in the constructor!

Every constructor can have a call to super() or this(), but never both!

### Objects lifespan

Q. So if an object’s life depends on the
reference variable’s life, how long does a variable live?

A. That depends on whether the variable is a local variable or an instance variable.

````note
1. A local variable lives only within the method that declared the variable.

public void read() {
int s = 42;
// ‘s’ can be used only
// within this method.
// When this method ends,
// ‘s’ disappears completely.
}

```note
An instance variable lives as long as the object
does. If the object is still alive, so are its instance variables.

public class Life {
int size;

public void setSize(int s) {
size = s;
// ‘s’ disappears at the
// end of this method,
// but ‘size’ can be used
// anywhere in the class
}
}

Variable ‘s’ (this time a method parameter) is in scope only within the setSize() method.But instance variable size is scoped to the life of the object as opposed to the life of the method.
````

### The difference between life and scope for local variables:

`Life`
A local variable is alive as long as its Stack
frame is on the Stack. In other words, until the
method completes.

`Scope`
A local variable is in scope only within the
method in which the variable was declared.
When its own method calls another, the variable is alive, but not in scope until its method
resumes. You can use a variable only when
it is in scope.

```note
public void doStuff(){
  boolean b = true;
  go(4);
}
public void go(int x) {
int z = x + 24;
crazy();
// imagine more code here
}

public void crazy() {
char c = 'a';
}
```

![Example](images/ScopeCallStack.png)

### Objects reference lifecycle

An object becomes eligible for GC when its last live reference disappears.

```note
Three ways to get rid of an object’s reference:

1 The reference goes out of scope, permanently

void go() {
Life z = new Life();  //reference ‘z’ dies at end of method.
}
2 The reference is assigned another object
Life z = new Life();
z = new Life(); //The reference is explicitly set to null the first object is abandoned when z is ‘reprogrammed’ to a new object.

3 Reference is explicitly set to null
Life z = new Life();
z = null; //the first object is abandoned when z is deprogrammed.
```

### Object-killer #1

Reference goes out of scope, permanently.

```note
public class StackRef {
public void foof() {
barf();
}
public void barf() {
Duck d = new Duck();
}
}
```

![Objkiller1](images/ObjectKiller1.png)

### Object Killer 2

Assign the reference to another object

```note
public class ReRef {
Duck d = new Duck();
}
public void go() {
d = new Duck();
}
```

### Object Killer 3

Explicitly set the reference to null

```note
public class ReRef {
Duck d = new Duck();
public void go() {
d = null;
}
}
```
