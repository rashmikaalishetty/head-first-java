The lure of **write-once/run-anywhere** is just too strong in Java.

### The way Java works

`source code` ->

`compiler`: checks for syntax errors and wont let you compile until its satisfied that everything will run correctly ->

`output code` : compiler creates a java **bytecode**. The compiled bytecode is platform independent.

`JVM`: all devices will have JVM , it reads and runs the bytecode.

### What you’ll do in Java

You’ll type a source code file, compile it using
the javac compiler, and then run the compiled
bytecode on a Java virtual machine.

**Compared to C and Rust, Java uses a lot
of memory.**

### Exercise

`int size = 27;` - declare an integer variable named ‘size’ and give it the value 27

`String name = "Fido"; `- declare a string of characters variable named ‘name’ and give it the value “Fido”

`Dog myDog = new Dog(name, size);` - declare a new Dog variable ‘myDog’ and make the new Dog using ‘name’ and ‘size’

`x = size - 5;
if (x < 15) myDog.bark(8);` - subtract 5 from 27 (value of ‘size’) and assign it to a variable named ‘x’, if x (value of 22) is less than 15, tell the dog to bark 8 times

```note
while (x > 3) {
myDog.play();
}
```

keep looping as long as x is greater than 3...

`int[] numList = {2, 4, 6, 8};` - declare a list of integers variable ‘numList’, and put 2,4,6,8 into the list.

`System.out.print("Hello");` - print out “Hello” at the command line

`System.out.print("Dog: " + name);` - print out “Dog: Fido” (the value of ‘name’ is “Fido”) at the command line

`String num = "8";` - declare a character string variable ‘num’ and give it the value of “8”

`int z = Integer.parseInt(num);` - convert the string of characters “8” into an actual numeric value 8

```note
try {
readTheFile("myFile.txt");
} catch (FileNotFoundException ex) {
System.out.print("File not found.");
}
```

`try keyword` : try to do something...maybe the thing we’re trying isn’t guaranteed to work

`catch` : this must be where you find out if the thing you tried didn’t work.

if the thing we tried failed, print “File not found” out at the command line

### Code structure in Java

![codeStructure](images/CodeStructure.png)

### Anatomy of a class

When the JVM starts running, it looks for the class you gave to command line and then looks for main method and runs it.

Every Java application has to have at least `one class`, and at least `one main` method (not one main per class; just one main per application).

![main Method Anatomy](images/mainAnatomy.png)

### Writing a class with a main()

Running a program means telling the Java Virtual Machine (JVM) to `Load the MyFirstApp class`, then start executing its main() method. Keep running till all the code in main is finished.”

The **main()** method is where your program starts running.

```note
In my other language I can do a boolean test on an integer.In Java, can I say something like:

int x = 1;
while(x) {

}

error: incompatible types: int cannot be converted to boolean
                while (x) {

No. A boolean and an integer are not compatible types in Java. Since the result of a conditional test must be a boolean, the only variable you can directly test (without using a comparison operator) is a boolean. For example,you can say:

boolean isHot = true;
while(isHot) { }
```
