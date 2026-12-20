# Software Systems Development – Java Lab Work

My weekly lab solutions for the Software Systems Development module, written in Java 21.

| Folder | Topic | What it shows |
|---|---|---|
| `week01-basic-oo` | Basic OO | Abstract classes, inheritance, `super`, overriding, `toString()` |
| `week02-interfaces` | Interfaces | `Counter` interface, `WordProcessor` implementation, polymorphism |
| `week03-documentation` | Clean code | Refactoring names, visibility modifiers, layout |
| `week03-general-oo` | Combined OO | Class hierarchy from a UML model, interface, custom exceptions |
| `week04-exceptions` | Exceptions | Custom checked exception, try/catch |
| `week06-junit-testing` | Testing | JUnit 5 tests incl. `@ParameterizedTest` and `@RepeatedTest`; 2 bugs found and fixed |
| `week07-lists-stacks` | Collections | `ArrayList`, `Iterator.remove()`, sorting with two stacks |
| `week08-sets-maps` | Collections | `HashSet` for unique emails, `Map` word counter |
| `week09-complexity` | Big-O | O(n) max finder, O(n²) grid |
| `week09-sorting` | Sorting | `Comparator` anonymous classes with `Collections.sort` |
| `week10-streams` | Functional style | Streams: `filter`, `map`, `sorted`, `average`, `IntStream`, `Stream.generate` |

## How to run
Each folder is self-contained. Compile and run its `Driver` class, e.g.

```bash
cd week02-interfaces
javac *.java
java Driver
```

Week 6 needs JUnit 5 (in Eclipse: right-click `TriangleTest` → Run As → JUnit Test).

## Notes
- **Week 4:** using an exception to end a loop works, but is bad practice: exceptions are for unexpected errors, not normal control flow.
- **Week 6:** `getPerimeter()` added `sideB` twice, and `getAverageLength()` was missing brackets. Very large sides overflow `int`.
- **Week 9:** `findMax` is O(n); `NumberGrid.output` is O(n²).
