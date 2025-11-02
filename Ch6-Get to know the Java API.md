### ArrayList

ArrayList is one of a gazillion classes in the Java library.

`add(E e)` - Appends the specified element to the end of this list.

`remove(int index)`- Removes the element at the specified position.

`remove(Object o)` - Removes the first occurrence of the specified element.

`contains(Object o)` - Returns true if this list contains the specified element.

`isEmpty()`- Returns “true” if the list contains no elements.

`indexOf(Object o)` - Returns either the first index of the element, or -1.

`size()` - Returns the number of elements in this list.

`get(int index)` - Returns the element at the specified position.

### ArrayList Vs Array

**1.A plain old array has to know its
size at the time it’s created**

new String[2]; - needs a size

new ArrayList<String>(); - No size required (although you can give an initial size if you want to).

**2.To put an object in a regular array,
you must assign it to a specific
location.**

myList[1] = b; - needs an index

myList.add(b); - no need of an index

**3.Arrays use array syntax that’s not
used anywhere else in Java.**

myList[1] - The array brackets [ ] are special syntax used only for arrays.

But ArrayLists are plain old Java objects, so they
have no special syntax.

**4.ArrayLists are parameterized.**
We just said that unlike arrays, ArrayLists have
no special syntax. But they do use something
special—**parameterized types**.

ArrayList<String> - it’s a way to force the
compiler to allow only a specific type of object
(the type in angle brackets) in the ArrayList.

### Short-Circuit Operators ( && , || )

Let’s say that you have a reference
variable and you’re not sure whether it’s been assigned to an object. If you try to call a method using this null reference variable (i.e., no object has been assigned), you’ll get a NullPointerException. So, try this:

```note
if (refVar != null &&
refVar.isValidType()) {
// do ‘got a valid type’ stuff
}
```

### Non-Short-Circuit Operators ( & , | )

& and | operators act like their && and || counterparts, except that they force the JVM to always check both sides of the expression typically used for manipulating bits.

### JAVA API

In the Java API, classes are grouped into packages.Every class in the Java library belongs to a package.

ArrayList is in the package called **java.util**

When using the JAVA classes, you have indicate the full name of the library class you want to use, and that means package name + class name.

Ex:System (System.out.println),String, and Math (Math.random()) all belong to the java.lang package.

#### You have to tell Java which ArrayList you want to use. You have two options:

1. Import

```note
import java.util.ArrayList;
public class MyClass {... }
```

2. TYPE

Type the full name everywhere in your code. Each time you use it. Everywhere you use it

```note
When you declare and/or instantiate it:
java.util.ArrayList<Dog> list = new java.util.ArrayList<Dog>();

When you use it as an argument type:
public void go(java.util.ArrayList<Dog> list) { }

When you use it as a return type:
public java.util.ArrayList<Dog> foo() {...}
```

#### Uses of packages

1. They help the overall organization of a
   project or library rather than just large pile of classes.

2. Packages give you a name-scoping, to help prevent collisions

3. Packages provide a level of
   security, because you can restrict
   the code you write so that only
   other classes in the same package
   can access it.

**Q. Does import make my class
bigger? Does it actually compile the
imported class or package into my
code?**

An import is simply
the way you give Java the full name of a
class.

**Q: OK, how come I never had to import the String class? Or System?**

Remember, you get the java.lang package sort of “pre-imported” for free. Because the classes in java.lang are so fundamental, you don’t have to use the full name. There is only one java.lang. String class and one java.lang.System
class, and Java darn well knows where
to find them.

### How to discover the API

1. Browse a book
2. Use the HTML API docs
