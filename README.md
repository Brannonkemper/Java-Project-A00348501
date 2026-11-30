# PawStay – Pet Boarding Kennel

A Java console application for a small pet boarding kennel. Receptionists register owners and their pets (dogs, cats and birds), book stays in different room types, plan daily care, search current guests and print invoices.

## How to run

The main project needs **JDK 21 or newer**.

```
javac -d out src\pawstay\*.java
java -cp out pawstay.Main
```

A menu lets you run each user story on its own. To run every story in order (used for the screencast):

```
java -cp out pawstay.Main --all
```

## User stories

| # | User story | Java features |
|---|---|---|
| US1 | Register an owner with a name, phone number and emergency contacts | Custom immutable type (`Owner`), defensive copying, encapsulation |
| US2 | Register a pet with fewer or full details | Constructor overloading, `this()` vs `this.` |
| US3 | Dogs, cats and birds each have their own care needs | Inheritance, sealed abstract class, `super()` vs `super.`, overriding, polymorphism |
| US4 | Record a pet's vaccinations in one call | Varargs |
| US5 | Book a stay by number of nights or by start and end dates | Method overloading, Date API (`LocalDate`, `ChronoUnit`, `DateTimeFormatter`) |
| US6 | Assign a free kennel or report that the kennel is full | Arrays, checked exception (`KennelFullException`) |
| US7 | Reject impossible bookings | Unchecked exception (`InvalidBookingException`) |
| US8 | Choose a room type with its own nightly price | Enums with fields, constructors and methods |
| US9 | Daily care plan suited to each type of pet | Switch expressions, pattern matching with guards, `yield`, sealed exhaustiveness |
| US10 | Price stays and extra services the same way | Interface with default, private and static methods |
| US11 | Fixed booking summaries and extra services | Records, compact constructors, record patterns |
| US12 | Search current guests by any condition | `Predicate` lambdas, `and`/`or`/`negate`, effectively final, method references |
| US13 | Print a formatted invoice | `StringBuilder`, `String` methods, `List`/`ArrayList`, LVTI (`var`) |
| US14 | Show what a method can and can't change | Call-by-value, defensive copying of arrays |
