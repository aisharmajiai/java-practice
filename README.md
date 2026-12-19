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
java -cp target/classes com.practice.logical.LRUCache
java -cp target/classes com.practice.logical.LruCacheWitLinkedHashMap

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
- LRU cache implementations
- HashSet and sliding window algorithms
- Java streams
- First unique or non-repeating character algorithms

## LRU Cache Examples

The project contains two LRU (Least Recently Used) cache implementations:

- [LRUCache.java](src/main/java/com/practice/logical/LRUCache.java) uses a
  `HashMap` for O(1) key lookup and a doubly linked list for O(1) recency
  updates. The node after `head` is the most recently used entry, and the
  node before `tail` is the least recently used entry.
- [LruCacheWitLinkedHashMap.java](src/main/java/com/practice/logical/LruCacheWitLinkedHashMap.java)
  uses `LinkedHashMap` access-order mode. `removeEldestEntry` removes the
  oldest entry whenever the cache size exceeds its configured capacity.

Both implementations make `get` operations update recency and evict the least
recently used entry when inserting beyond capacity.
