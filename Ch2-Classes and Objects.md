When you design a class, think about the objects that
will be created from that class type. Think about :

- things the object knows
- things the object does

Things an object knows about itself are called **instance variables**.They represent an object’s state (the data) and can have unique values for each object of that type.

Things an object can do are called **methods**

![class](images/class.png)

`The Dot Operator (.)`- gives you access to an object’s state and behavior (instance variables and methods).

The two uses of main method:

- to test your real class
- to launch/start your Java application

```note
All objects—no matter when, where, or how they’re created—live on the heap.
```

The Java heap is actually called the **Garbage Collectible Heap**.

When the JVM can “see” that an object can never be used again, that object becomes eligible for **garbage collection.**
