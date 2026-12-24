# Software Systems Development – Java Lab Work

My weekly lab solutions for the Software Systems Development module, written in Java 21.

| Folder | Topic | What it shows |
|---|---|---|
| `Basic-OO` | Basic OO | Abstract classes, inheritance, `super`, overriding, `toString()` |
| `Interfaces` | Interfaces | `Counter` interface, `WordProcessor` implementation, polymorphism |
| `Documentation` | Clean code | Refactoring names, visibility modifiers, layout |
| `General-OO` | Combined OO | Class hierarchy from a UML model, interface, custom exceptions |
| `Exceptions` | Exceptions | Custom checked exception, try/catch |
| `JUnit-Testing` | Testing | JUnit 5 tests incl. `@ParameterizedTest` and `@RepeatedTest`; 2 bugs found and fixed |
| `Lists-and-Stacks` | Collections | `ArrayList`, `Iterator.remove()`, sorting with two stacks |
| `Sets-and-Maps` | Collections | `HashSet` for unique emails, `Map` word counter |
| `Algorithm-Complexity` | Big-O | O(n) max finder, O(n²) grid |
| `Sorting` | Sorting | `Comparator` anonymous classes with `Collections.sort` |
| `Streams` | Functional style | Streams: `filter`, `map`, `sorted`, `average`, `IntStream`, `Stream.generate` |

## How to run
Each folder is self-contained. Compile and run its `Driver` class, e.g.

```bash
cd Interfaces
javac *.java
java Driver
```

`JUnit-Testing` needs JUnit 5 (in Eclipse: right-click `TriangleTest` → Run As → JUnit Test).

## Notes
- **Exceptions:** using an exception to end a loop works, but is bad practice: exceptions are for unexpected errors, not normal control flow.
- **JUnit testing:** `getPerimeter()` added `sideB` twice, and `getAverageLength()` was missing brackets. Very large sides overflow `int`.
- **Algorithm complexity:** `findMax` is O(n); `NumberGrid.output` is O(n²).
