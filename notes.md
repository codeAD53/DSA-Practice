# Notes

## Wrapper Classes

Why?
- Java collections only store objects, not primitive data types.
- Primitive data can be used with OOP features.

Converting a primitive into an object is called boxing.
Converting that object back to a primitive is called unboxing.

Java provides wrapper classes:
- Character
- Boolean
- Integer
- Short
- Long
- Byte
- Float
- Double

Common methods of wrapper classes:
1. parseXXX(String): Convert a String to a primitive type.
2. valueOf(String): Convert a String into a wrapper object.
3. valueOf(primitive): Convert a primitive into a wrapper object.
4. xxxValue(): Convert a wrapper object into a primitive type.
   Here, xxx means byte, short, float, or double.
5. toString(): Convert a wrapper object into a String.

```java
int x = 1000;
Integer obj = Integer.valueOf(x);
int y = obj.intValue();
System.out.println(y);

float a = 45.09f;
float f1 = Float.valueOf(a);
System.out.println(f1);
```

## Exception Handling

An abnormal condition that occurs during the execution of a program is called an exception.
The list of methods is called the call stack.
The runtime system searches the call stack for a method that contains a block of code that can handle the exception. This block of code is an exception handler.

Types:
- Checked: The compiler is aware of the exception at compile time, so it should be specified in catch.
  Examples:
  - FileNotFoundException
  - IOException
  - ClassNotFoundException
  - InterruptedException

- Unchecked: Runtime errors or errors internal to the application that it usually cannot anticipate. These usually indicate bugs.
  Examples:
  - ArithmeticException
  - NullPointerException
  - ArrayIndexOutOfBoundsException
  - ClassCastException

try: Used to specify a block where code that may cause an exception should be placed. It must be followed by either catch or finally.
catch: Used to handle the exception and it must be preceded by the try block.
finally: Always executes whether an exception occurred or not. It is used to execute important code such as closing database connections in a finally block.
throw: Explicitly throws an exception to be handled manually in the block.
throws: Used after the method signature to declare which type of exception may occur.

Object -> Throwable -> Error -> unchecked
        -> Exception -> Runtime -> unchecked
            -> Compile time - checked

In rainy days, we are aware that it can start raining at any time, so we need to carry an umbrella — checked exception.
But even if we carry our umbrella, someone throws water on us, and in that case the umbrella becomes useless — that is an Error.

## Java Generics

Java Generics is a feature introduced in Java 5 that allows classes, methods, and interfaces to work with different types.

(List) ArrayList
- Type safety: Generics ensure that you only put intended types into a collection.
- No explicit casting: Retrieval code becomes cleaner because the compiler handles the casting based on your declaration.

A generic method can be defined for any type of class instead of a specific name.
- Powerful for utility logic
- They work with object types, not primitive types

Restrictions of generics:
- No generic arrays
- No instanceof
- No generic exceptions

Switch statement: In Java, switch is commonly used for integers and characters and supports the null case.

## Arrays

Memory allocation in an array: Address = base address + index × size. The size here is the size of the element, not the array size.

Efficiency: Direct access to any element using its index is O(1).
Data organization: Groups related data items under a single variable name.
Optimization:
Foundation:

Static size and type restriction.

Types:
- 1D: arranged linearly in a single row
- 2D
- Jagged array

Allocating memory is done at runtime. Arrays are objects because we use the new keyword.

```java
ClassName obj = new ClassName();
```

obj is a reference to that object.

```java
float decimal = new float{123.2, 6.7, 12.7}; // Java says this is useless
```

## Sliding Window

Sliding Window is a technique used to solve DSA problems. It works only on linear data structures.

When analyzing contiguous subarrays, such as the sum of every 3 elements, the brute-force approach recalculates the sum from scratch for every step. This creates redundant nested loops and high computational waste due to overlaps, causing scalability issues.

## Searching Techniques

- Linear Search (sorted / unsorted)
- Binary Search (sorted)

Time complexity: The number of operations being executed in a logic. It does not deal with constant operations, such as a single operation O(1).
- Best Case
- Average Case
- Worst Case

## Recursion

- Direct Recursion
- Indirect Recursion
- Tail Recursion: The recursive call is the last call done by the method.
- Non-Tail Recursion: Evaluations remain after the recursive call.

## String in Java

A String (non-primitive) in Java is an object that is a sequence of characters, internally stored as a character array.
String is a reference type. It refers to an object stored in Java heap memory.
java.lang.String
No imports are needed.

Java provides 3 distinct classes:
1. String class: Immutable (cannot be changed after creation)
2. StringBuilder: Mutable (fast and unlocked)
3. StringBuffer: Also mutable and has the same methods as StringBuilder.

The only difference is that StringBuilder is not thread-safe, while StringBuffer is thread-safe.

In threading, Java multithreading is used for multitasking, meaning multiple processes occur, and each process has its own memory.

String is final. You cannot inherit the String class into another class.

Creating a String object:
- Using a String literal
- Using the new keyword

```java
String string = "World";
String string1 = "World";
```

Here, the string constant pool (inside the heap) is a special area created by the JVM when we create a String literal. It points the variable to an existing object to save memory. The JVM checks the constant pool; if two objects have the same value, they point to the same memory. The SCP does not allow duplicate objects to be stored.

```java
String string1 = new String("Hello");
String string2 = new String("Hello");
```

These will point to different memory locations because they are stored in the heap, where duplicates are allowed.

Reference variables are stored in the stack, while objects are stored in the heap.

== compares references (shallow comparison), while equals compares the actual data (deep comparison).

### Methods in the String Class
- charAt(int index)
- concat(String s)
- equalsIgnoreCase(String s): Performs case-insensitive comparison
- length()
- isEmpty(): Returns true or false
- toUpperCase()
- toLowerCase()
- compareTo(String): Returns an int value (0, -1, 1) lexicographically between two strings
- substring(int beginIndex)
- substring(int beginIndex, int endIndex)
- replace(char old, char new)
- replaceFirst(String old, String new): Replaces the first occurrence of old with new
- replaceAll(String old, String new): Replaces all occurrences
- split(", ")
- contains(String): Returns boolean
- startsWith(String): Returns boolean
- endsWith(String): Returns boolean
- trim()
- toCharArray(): Returns char[]

### StringBuilder
- append(): Adds at the end of a string
- insert(4, " "): Inserts at a specified position

### String vs StringBuilder vs StringBuffer
- String: Thread-safe by default, but lower performance due to slow modification
- StringBuilder: Not thread-safe, but faster due to less overhead
- StringBuffer: Thread-safe, but slower due to synchronization overhead

## Why Not C?

C does not provide built-in features of classes and built-in data structures.
C++ has the Standard Template Library.

## Collection Framework

A collection is a group of objects bundled into a single logical unit. A framework provides built-in optimized libraries for data structures and classes.

- Interface hierarchy
- Bulk operations
- Array operations
- Basic operations
- Using for-each loops
- Using iterators
- Positional access
- Search

The Collection Framework provides well-designed interfaces and classes for storing and manipulating groups of data as a single unit, called a collection.
It provides a convenient API for many ADTs (Abstract Data Types) such as maps, sets, lists, trees, and hashtables.
It also provides a standard programming interface to many common abstractions without burdening the programmer with too many procedures and interfaces.

Because of OOP design, the classes in the framework encapsulate both the data structures and algorithms associated with the ADTs.

(Bottom to Top) Acquire the feature of iteration like for loops.

java.land.iterable
java.util.Collection -> java.util.Set -> java.util.SortedSet and java.util.NavigableSet (Added in Java SE 6)
java.util.List
java.util.Queue
java.util.Deque (Added in Java SE 6)

Does not acquire the feature of iterator
java.util.Map
java.util.SortedMap
java.util.NavigableMap (Added in Java SE 6)

java.util.Iterable
Super interface
for-each loop
hasNext()
Object next();
remove();

```text
Iterable
Collection
List      Queue      Set      SortedSet
-ArrayList -PriorityQueue -HashSet -TreeSet
-Vector(Stack) -LinkedHashSet
-LinkedList(Priority Queue)
```

java.util.Collection
- int size()
- boolean isEmpty()
- Iterator<E> iterator()
- Object[] toArray()
- <E> E[] toArray(T array[])
  May throw ArrayStoreException; think when and why
- boolean add(E obj)
- boolean remove(Object)
- boolean containsAll(Object)
- boolean addAll(Collection<? extends E>)
- boolean removeAll(Collection<?>)
- boolean retainAll(Collection<?>)
- void clear()
- boolean equals(Object)
- int hashCode()

The List interface declares the behavior of a collection that stores a sequence of elements. It may contain duplicate elements and null values.

- void add(int, E)
- boolean addAll(Collection<? extends E>)
- E get(int)
- int indexOf(Object)
- int lastIndexOf(Object)
- ListIterator<E> listIterator()
- E remove(int)

java.util package is used for importing Collection.

Map -> LinkedHashMap, TreeMap, Hashtable, HashMap (all have non-duplicate keys; TreeMap is sorted and LinkedHashMap preserves insertion order)
LinkedHashMap can be used as a doubly linked list.
TreeMap -> AVL (Balanced Trees)

## What Are Data Structures?

A data structure is a way of organizing all data items that considers not only the elements stored, but also their relationship with each other.
In computer science, a data structure is a particular way of storing and organizing data in a computer so that it can be used efficiently.

Data structures mainly specify:
- Organizing data
- Accessing methods
- Degree of associativity
- Processing alternatives for the information

Efficiency: Proper choice of data structures makes programs efficient in terms of time and space.
Reusability: Data structures are reusable; once we implement a particular data structure, we can use it in any other place or requirement.
Abstraction.

Assembly language / low-level BCPL has low support for data structures.
Modern / high-level languages provide better support.

## Linked List

A linked list is a collection of data elements called nodes.
A node is a basic element that consists of data and the address of the next node.
head is a reference variable that stores the first element of the linked list.
null indicates the last element.

```java
class Node {
    int data;
    Node next;
}
```

Operations:
- Creation: Used to create a node when required; memory is allocated for one node.
- Insertion: At the beginning, end, or specific position
- Deletion
- Searching
- Traversing

A doubly linked list is a type of linked list where each node consists of 3 components:
- prev: Reference to the previous node
- data: The data item
- next: Reference to the next node

## Stack

A stack is a linear data structure that works on the principle of LIFO (Last In, First Out) or FILO (First In, Last Out).
It is implemented using arrays and linked lists.

Operations:
- push: Add to the top of the stack
- pop: Remove and return the top element from the stack
- peek: Display the top element of the stack
- isEmpty: Check whether the stack is empty or not
- isFull: Check whether the stack is full or not

Applications of a stack:
- Expression evaluation
- Backtracking
- Function calls
- Parentheses checking
- String reversal
- Syntax parsing
- Memory management
- Undo/redo operations
- Browser history

## Parentheses Checking Using Stack

Initialize an empty stack.
Iterate through each character of the expression from beginning to end one by one.
1. Store the current character in a variable ch.
2. If ch is an opening bracket, push it onto the stack.
3. Else if the current character is a closing bracket and the top of the stack contains an opening bracket of the same type, then remove the top of the stack.
4. If the stack is empty, return true; else return false.

## Expression Evaluation

An expression is a combination of operands and operators.
Evaluation of an expression means computing the value of a mathematical expression.

Example: 3 + 4 * 8

- Infix: a + b
- Prefix: +ab
- Postfix: ab+

### Algorithm
1. If the character is an operand, push it to the operand stack.
2. If the character is an operator:
   1. If the operator stack is empty, push it onto the operator stack.
   2. Else if the operator stack is not empty:
      1. If the character's precedence is greater than or equal to the precedence of the operator at the top of the stack, push the character onto the operator stack.
      2. If the character's precedence is less than the precedence of the operator at the top of the stack, then do the process:
         1. Pop two values from the top of the operand stack and store them in x and y.
         2. Pop the operator from the stack.
         3. Perform the arithmetic operation between x and y and store the result in z.
         4. Push the result onto the operand stack.
      3. Continue this process until the character's precedence is less than the stack top or the stack is empty.
3. If the character is "(", push it onto the operator stack.
4. If the character is ")", do the process until the corresponding "(" is encountered in the operator stack, then pop the "(".

Once the expression iteration is completed and the operator stack is not empty, continue the process until the operator stack is empty. The values left in the operand stack are the final result.

## Postfix Expression

Postfix expression is also called Reverse Polish Notation.

The operator is placed after the operands.
It is commonly used in computer science, stack-based algorithms, and calculators.
It eliminates the need for parentheses and operator precedence rules.

### Algorithm
1. Create an operand stack.
2. Iterate through each character of the expression one by one and perform the following steps until all characters are processed.
3. If the character is an operand, push it onto the operand stack.
4. If the character is an operator, pop two values from the stack, perform the operation, and push the result back onto the stack.
5. After the entire expression is traversed, pop the final result from the stack.
