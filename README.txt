Lecture 3 | Object-oriented programming in Java

Part 1. Comparing class relationships

+----------------+-----------------------+----------------------+----------------------+
| Aspect         | Inheritance           | Composition          | Aggregation          |
+----------------+-----------------------+----------------------+----------------------+
| Relationship   | Is a kind of          | Owns a part          | Has a reference to   |
| Example        | Car is a Vehicle      | Car owns an Engine   | Car has a Driver     |
+----------------+-----------------------+----------------------+----------------------+
| Lifetime       | One object with       | The part belongs to  | The driver exists    |
|                | two compatible types  | one car for its life | independently        |
+----------------+-----------------------+----------------------+----------------------+
| Java mechanism | extends and @Override | Private final field  | Setter accepts an    |
|                |                       | created internally   | external object      |
+----------------+-----------------------+----------------------+----------------------+
| Useful when    | A subtype can replace | Each whole needs     | An object can move   |
|                | its base type         | its own part         | between owners       |
+----------------+-----------------------+----------------------+----------------------+

Part 2. Running Main.java

From the repository directory with a JDK installed, run

    javac Main.java
    java Main

Expected output

    Vehicle type: Car
    Dana drives. Engine start #1
    Dana drives. Engine start #2
    No driver assigned. Engine stays off.
    Dana drives. Engine start #1

The Vehicle reference calls the overridden Car.type() method. Dana moves
from the first car to the second. The start count returns to 1 because
the second car has its own engine. Removing Dana leaves the first car
without a driver, so its engine does not start again.
