# Java Programming Solutions

A collection of standalone Java practice examples covering arrays, strings, collections, searching, sorting, recursion and object-oriented programming. Each example uses fixed sample inputs for easy verification. Compatible with Java 8+.

## Run an example

```bash
javac LargestElement.java
java LargestElement
```

## Solutions

| Program | Time | Auxiliary space |
|---|---|---|
| [LargestElement](LargestElement.java) | O(n) | O(1) |
| [Fibonacci](Fibonacci.java) | O(n) | O(1) |
| [RemoveDuplicates](RemoveDuplicates.java) | O(n) expected | O(n) |
| [CharacterFrequency](CharacterFrequency.java) | O(n) expected | O(n) |
| [ReverseString](ReverseString.java) | O(n) | O(n) |
| [Palindrome](Palindrome.java) | O(n) | O(1) |
| [Factorial](Factorial.java) | O(n) | O(n) |
| [PrimeCheck](PrimeCheck.java) | O(sqrt(n)) | O(1) |
| [BinarySearch](BinarySearch.java) | O(log n) | O(1) |
| [SumOfDigits](SumOfDigits.java) | O(log n) | O(1) |
| [ArrayFrequency](ArrayFrequency.java) | O(n) expected | O(n) |
| [BubbleSort](BubbleSort.java) | O(n^2) | O(1) |
| [QueueUsingStacks](QueueUsingStacks.java) | O(1) amortized per operation | O(n) |
| [MethodOverloading](MethodOverloading.java) | O(1) | O(1) |
| [MethodOverriding](MethodOverriding.java) | O(1) | O(1) |

## Notes

These are educational examples, not production applications. Complexity refers to the algorithm, excluding input storage and console output. Hash-based operations assume typical hashing performance. Factorial uses small nonnegative inputs to avoid overflow; binary search requires sorted input. Queue removal requires a nonempty queue.
