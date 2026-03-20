## Java Programming Cheatsheet (with sample codes) — incl. OOP

### 1) Project & Entry Point

```java
public class Main {
  public static void main(String[] args) {
    System.out.println("Hello, Java!");
  }
}
```

---

## 2) Types, Variables, and Strings

**Primitives:** `byte short int long float double char boolean`
**Reference types:** `String`, arrays, classes, etc.

```java
int n = 42;
long big = 9_000_000_000L;
double pi = 3.14159;
char c = 'A';
boolean ok = true;

String s = "Java";
String t = s + " 21";               // concatenation
String u = String.format("%s %d", s, 21);
int len = s.length();
boolean has = s.contains("av");
```

---

## 3) Operators & Common Gotchas

```java
int a = 5, b = 2;
int div = a / b;          // 2 (integer division!)
double d = a / (double)b; // 2.5

boolean x = true, y = false;
boolean z = x && y;       // short-circuit
```

---

## 4) Control Flow

### if / switch

```java
int score = 85;
if (score >= 90) System.out.println("A");
else if (score >= 80) System.out.println("B");
else System.out.println("C");

String role = "admin";
switch (role) {
  case "admin" -> System.out.println("Full access");
  case "user"  -> System.out.println("Limited");
  default      -> System.out.println("Unknown");
}
```

### loops

```java
for (int i = 0; i < 3; i++) System.out.println(i);

int k = 0;
while (k < 3) k++;

do { k--; } while (k > 0);
```

---

## 5) Arrays

```java
int[] arr = {10, 20, 30};
System.out.println(arr[0]);

for (int v : arr) System.out.println(v);

int[][] grid = { {1,2}, {3,4} };
System.out.println(grid[1][0]); // 3
```

---

## 6) Collections (List / Set / Map)

```java
import java.util.*;

List<String> names = new ArrayList<>();
names.add("Agus");
names.add("Budi");
System.out.println(names.get(0));

Set<Integer> uniq = new HashSet<>(List.of(1,1,2,3));
System.out.println(uniq.contains(2));

Map<String, Integer> age = new HashMap<>();
age.put("Agus", 30);
age.put("Budi", 25);
System.out.println(age.getOrDefault("Cici", 0));
```

---

## 7) Methods (Overloading + varargs)

```java
static int add(int a, int b) { return a + b; }
static double add(double a, double b) { return a + b; } // overload

static int sum(int... xs) {
  int total = 0;
  for (int x : xs) total += x;
  return total;
}
```

---

# OOP Core

## 8) Class, Object, Fields, Encapsulation

```java
public class Person {
  private String name;           // encapsulated
  private int age;

  public Person(String name, int age) {
    this.name = name;
    this.age = age;
  }

  public String getName() { return name; }
  public int getAge() { return age; }

  public void birthday() { age++; }
}
```

Use:

```java
Person p = new Person("Agus", 30);
p.birthday();
System.out.println(p.getAge());
```

---

## 9) Inheritance + Polymorphism (override)

```java
class Animal {
  public void speak() { System.out.println("..."); }
}

class Dog extends Animal {
  @Override
  public void speak() { System.out.println("Woof"); }
}

Animal a = new Dog(); // polymorphism
a.speak();            // Woof
```

---

## 10) Abstract Class vs Interface

### Abstract class (shared state/behavior)

```java
abstract class Shape {
  public abstract double area();
  public void print() { System.out.println("Area=" + area()); }
}

class Circle extends Shape {
  private final double r;
  Circle(double r) { this.r = r; }
  @Override public double area() { return Math.PI * r * r; }
}
```

### Interface (capability contract)

```java
interface Flyable {
  void fly();
  default void land() { System.out.println("Landing"); }
}

class Bird implements Flyable {
  public void fly() { System.out.println("Flap"); }
}
```

---

## 11) Composition (often better than inheritance)

```java
class Engine {
  void start() { System.out.println("Engine start"); }
}

class Car {
  private final Engine engine = new Engine(); // has-a
  void start() { engine.start(); }
}
```

---

## 12) Static, Final, and Constants

```java
class MathUtil {
  public static final double EPS = 1e-9;
  public static int clamp(int x, int lo, int hi) {
    return Math.max(lo, Math.min(hi, x));
  }
}
```

---

## 13) equals / hashCode / toString (important for collections)

```java
import java.util.Objects;

class Point {
  final int x, y;
  Point(int x, int y) { this.x = x; this.y = y; }

  @Override public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof Point p)) return false;
    return x == p.x && y == p.y;
  }

  @Override public int hashCode() { return Objects.hash(x, y); }

  @Override public String toString() { return "Point(" + x + "," + y + ")"; }
}
```

---

## 14) Exceptions (try/catch/finally + custom)

```java
try {
  int v = Integer.parseInt("123");
} catch (NumberFormatException e) {
  System.err.println("Bad number: " + e.getMessage());
} finally {
  // cleanup
}

class ValidationException extends RuntimeException {
  ValidationException(String msg) { super(msg); }
}
```

---

## 15) I/O: Files (Read/Write)

```java
import java.nio.file.*;
import java.io.IOException;

Path p = Paths.get("notes.txt");
Files.writeString(p, "hello\n", StandardOpenOption.CREATE, StandardOpenOption.APPEND);

String content = Files.readString(p);
System.out.println(content);
```

---

## 16) Date/Time (java.time)

```java
import java.time.*;

LocalDate today = LocalDate.now();
LocalDateTime now = LocalDateTime.now();
Instant ts = Instant.now();

Duration d = Duration.between(ts.minusSeconds(10), ts);
System.out.println(d.getSeconds());
```

---

# Modern Java Essentials

## 17) Lambdas + Streams (filter/map/reduce)

```java
import java.util.*;
import java.util.stream.*;

List<Integer> nums = List.of(1,2,3,4,5);

List<Integer> evensSquared = nums.stream()
  .filter(n -> n % 2 == 0)
  .map(n -> n * n)
  .toList();

int sum = nums.stream().reduce(0, Integer::sum);
System.out.println(evensSquared);
System.out.println(sum);
```

---

## 18) Generics

```java
class Box<T> {
  private T value;
  Box(T value) { this.value = value; }
  T get() { return value; }
}

Box<String> b = new Box<>("Hi");
System.out.println(b.get());
```

---

## 19) Concurrency Quickstart

### Thread + Runnable

```java
Thread t = new Thread(() -> System.out.println("Run in thread"));
t.start();
t.join(); // wait
```

### ExecutorService (recommended)

```java
import java.util.concurrent.*;

ExecutorService pool = Executors.newFixedThreadPool(4);

Future<Integer> f = pool.submit(() -> 1 + 2);
System.out.println(f.get());

pool.shutdown();
```

---

## 20) Common OOP/Design Patterns (mini snippets)

### Singleton (simple)

```java
class Config {
  private static final Config INSTANCE = new Config();
  private Config() {}
  public static Config getInstance() { return INSTANCE; }
}
```

### Factory

```java
interface Payment { void pay(); }
class CardPayment implements Payment { public void pay(){ System.out.println("Card"); } }
class PaymentFactory {
  static Payment create(String type) {
    return switch(type) {
      case "card" -> new CardPayment();
      default -> throw new IllegalArgumentException("Unknown");
    };
  }
}
```

### Strategy

```java
interface DiscountStrategy { double apply(double price); }
class NoDiscount implements DiscountStrategy { public double apply(double p){ return p; } }
class TenPercent implements DiscountStrategy { public double apply(double p){ return p * 0.9; } }

class Checkout {
  private final DiscountStrategy ds;
  Checkout(DiscountStrategy ds) { this.ds = ds; }
  double total(double price) { return ds.apply(price); }
}
```

---

## 21) Clean Code quick rules (Java flavor)

* Prefer **composition** over inheritance unless “is-a” is strong.
* Keep classes small, methods single-purpose.
* Use `final` for fields where possible.
* Override `equals/hashCode` for objects used as Map keys / Set items.
* Avoid `null` where practical (consider `Optional` for returns).

---

If kamu mau, aku bisa buat versi cheatsheet ini jadi **1 halaman PDF** (layout rapi untuk print) atau **markdown** untuk repo GitHub (dengan table of contents + snippets).
