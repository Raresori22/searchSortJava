# Searching and Sorting Testbed

A menu-based Java console program for the Programming Languages 3 course. It demonstrates searching and sorting algorithms.

## How to run

Requires Java (JDK) installed.

**Command line:**

```
javac Main.java
java Main
```

**IntelliJ:** Clone the repository, then in IntelliJ choose **File → Open** and select the project folder. Open `Main.java` and click the green **Run** button in the top right corner (or right-click `Main.java` → **Run 'Main.main()'**).

## What it does

The program shows a menu and keeps running until you choose `q`/`Q`:

1. **Linear searching**: searches for a value in the list 0–9 by checking each element in turn.
2. **Binary searching**: searches the same list by repeatedly halving the search range.
3. **O(n²) sorting**: sorts 10 random numbers with exchange sort and prints them before and after sorting.
4. **O(n log n) sorting**: sorts 10 random numbers with quicksort and prints them before and after sorting.
5. **Sorting performance**: not implemented.

Non-numeric input in the search options is rejected with a prompt to enter a number.
