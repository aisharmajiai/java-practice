# Java Practice

A collection of Java 21 coding exercises built with Maven. The examples cover
common logical problems, sorting algorithms, and Java Stream API usage.

## Requirements

- JDK 21
- Maven

## Build

```powershell
mvn clean package
```

## Run an Example

The project does not use an application framework or external dependencies.
Each example with a `main` method can be run by compiling the project and
passing its fully qualified class name to `java`.

```powershell
mvn clean compile

# General entry point
java -cp target/classes com.practice.Main

# Logical problems
java -cp target/classes com.practice.logical.FirstUniqueChar
java -cp target/classes com.practice.logical.GroupAnagrams
java -cp target/classes com.practice.logical.LongestSubstring
java -cp target/classes com.practice.logical.MoveZeros
java -cp target/classes com.practice.logical.Palindrome
java -cp target/classes com.practice.logical.SecondLargest
java -cp target/classes com.practice.logical.TwoSumArray

# Sorting algorithms
java -cp target/classes com.practice.sorting.BubbleSorting
java -cp target/classes com.practice.sorting.MergeSorting

# Stream and collection examples
java -cp target/classes com.practice.streams.FirstNonRepeating
java -cp target/classes com.practice.streams.PaidOrders
```

## Project Structure

```text
src/main/java/com/practice/
├── Main.java
├── logical/       # Array, string, and general logic exercises
├── sorting/       # Bubble sort and merge sort implementations
└── streams/       # Java Stream and collection examples
```

## Topics

- Logical problem solving
- Bubble sort and merge sort
- HashMap and LinkedHashMap usage
- HashSet and sliding window algorithms
- Java streams
- First unique or non-repeating character algorithms
