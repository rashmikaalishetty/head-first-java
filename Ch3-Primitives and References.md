### Primitives and References

Primitives hold fundamental values including integers, booleans, and floating-point numbers.

Object references hold - references to objects

```note
int x = 24;
byte b = x;
//won’t work!!

After all, the value of x is 24, and 24 is definitely small enough to fit into a byte.but all the compiler cares about is that you’re trying to put a big thing into a small thing, and there’s the possibility
of spilling.
```

You can assign a value to a variable in one of several ways including:

- type a literal value after the equals sign (x=12, isGood = true, etc.)
- assign the value of one variable to another (x = y)
- use an expression combining the two (x = y + 43)

The compiler won’t let you put a value from a large cup into a small one. But what about
the other way—pouring a small cup into a big one? **No problem.**

### Rules for naming variables

- It must start with a letter, underscore (\_), or
  dollar sign ($). You can’t start a name with a
  number.

- After the first character, you can use numbers as well. Just don’t start it with a number.

- It can be anything you like, subject to those two rules, just so long as it isn’t one of Java’s reserved words.

### The eight primitive types are:

boolean char byte short int long float double
Be Careful! Bears Shouldn’t Ingest Large
Furry Dogs - mnemonic

### References

- An object reference variable holds bits that represent a way to access an object.

- It doesn’t hold the object itself, but it holds something like a pointer. Or an address.

Objects live in one place and one place only—the
garbage-collectible **heap**!

**All references for a given JVM will be the same size regardless of the objects they reference, but each JVM might have a different way of
representing references**

```note
Book b = new Book();
Book c = new Book();
Book d = c;

Both c and d refer to the same object.The c and d variables hold
two different copies of the same value. Two remotes
programmed to one TV.

c = b;

Both b and c refer to the same object.The c variable no longer
refers to its old Book object.
```

### Life and death on the heap

```note
Book b = new Book();
Book c = new Book();
b = c;

Both b and c refer to the same object. Object 1 is abandoned
and eligible for Garbage Collection (GC).

c = null;

This makes c a null reference, meaning it doesn’t refer to anything. But it’s still a reference variable, and another Book object can still be assigned to it.

Object 2 still has an active reference (b), and as long as it does, the object is not eligible for GC.
```

### Arrays

The array is an object, even though it’s an array of primitives.

1. Declare an int array variable. An array variable is a remote control to an array object.

   int[] nums;

2. Create a new int array with a length of 7, and assign it to the previously declared int[] variable nums.

   nums = new int[7];

3. Give each element in the array some int value.Remember, elements in an int array are just int variables.

![Arrays](images/Array.png)
