# Colllection FrameWorks

###### `what is collection?`

- it also a class and interface present in the java library(collection Framework)

###### `The Root Interface of the collection Framework is______?`

- Iterable

###### `Pre-requisties for learning collection Frameworks?`

- packages:- packages are including by using "import"
- Interface:- by using interfaces object will not be created & it is a bluprint
- Class:- by using Class object will be created & implement will takes place
- Wrapper Classes:- a set of class that convert primitive datatypes into objects or vice-versa
- Generics:-Generics are a language feature that allows you to write classes, interfaces, and methods with type parameters
  ex:- List \<Wrapper Classes\> here \<Wrapper Class\> is generic
- Objects:-a specific instance of a class, created and stored in memory at runtime

# `Collection FrameWorks`

![Alt text](Collection%20framework.png "This is a logo")

# `1.List`

- Orderd Collections
- Can contain duplicate elements.
- Maintains insertion order.

##### `Code`

[Lists Code And Syntax](Lists/)

# `2.Array List`

-Fast random access (get(index) is O(1)).

-Slow insertion/deletion in the middle (O(n) because elements need to shift.

- Not synchronized (thread-unsafe).
- process is fast

##### `Code`

[Array List And Syntax](ArrayList/)

# `3.Linked List`

-Fast insertion/deletion at any position (O(1) if node reference is known).

-Slow random access (get(index) is O(n)).

-Can be used as a Queue or Deque.

##### `Code`

[Linked List](LinkedList/)

# `4.Vector`

-Very similar to ArrayList.

-Synchronized (thread-safe).

-Slower than ArrayList because of synchronization overhead.

-Legacy class (old, from Java 1.0).

##### `Code`

[Vector](Vector/)

# `5.Stack`

- it is Synchronized and thread Safe
- It is based on Last in First out(LIFO) like example

```bash
Imagine you have a pile of books:

You add books one by one on top of each other.

When you need a book, you take the top book first.
```

- Operation in the Stack

```bash
push => Value add
pop => for Deleting or Remove value
peek => check which one is on top
```

##### `code`

[Stack](Stack/)

# `6.Set`

- it is unOrdered collections
- it contains unique values and doesn't allows duplicate values

##### `code`

[Sets](Sets/)

# `7.hashSet`
- Unique elements only
- No guaranteed order
- Fast (hashing is used for storage)

##### `code`
[hashSet](HashSet/)

# `8.LinkedHashSet`
- Unique elements only
- Maintains insertion order
- Slightly slower than HashSet due to linked list for order

##### `code`
[LinkedHashSet](LinkedHashSet/)

# `9.TreeSet`
- Unique elements only (no duplicates)
- Automatically sorted (natural order or using a Comparator)
- Use case: When you need unique elements in sorted order.

##### `code`
[Treeset](Treeset/)


