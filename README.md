# Power of Two Max Heap

## Project Description

This project implements a custom **Power of Two Max Heap** in Java.

Unlike a traditional binary heap, each parent node has **2^childrenPower** children, where `childrenPower` is specified through the constructor.

The heap satisfies the max-heap property and supports efficient insertion and deletion of the maximum element.

---

## Features

- Max Heap implementation
- Dynamic branching factor (2^childrenPower)
- Insert operation
- Pop Maximum operation
- Heapify Up
- Heapify Down
- Efficient ArrayList-based storage
- Handles duplicate and negative values

---

## Constructor

```java
PowerOfTwoMaxHeap(int childrenPower)
```

Example:

```java
PowerOfTwoMaxHeap heap = new PowerOfTwoMaxHeap(2);
```

This creates a heap where every parent has:

```
2² = 4 children
```

---

## Methods

### Insert

```java
heap.insert(40);
```

Adds a value while maintaining the heap property.

Time Complexity:

```
O(log n)
```

---

### Pop Maximum

```java
heap.popMax();
```

Removes and returns the maximum element.

Time Complexity:

```
O(log n)
```

---

## Sample Output

```
Heap:
[90, 65, 40, 10, 70, 15, 35, 55]

Maximum Element:
90

Removing Elements:
90
70
65
55
40
35
15
10
```

---

## Project Structure

```
Power of maxheap
│
├── Main.java
├── PowerOfTwoMaxHeap.java
├── README.md
```

---

## Technologies Used

- Java
- ArrayList
- VS Code

---

## Complexity Analysis

| Operation | Complexity |
|-----------|------------|
| Insert | O(log n) |
| Pop Max | O(log n) |
| Peek | O(1) |
| Space | O(n) |

---

## How to Compile

```
javac Main.java PowerOfTwoMaxHeap.java
```

---

## How to Run

```
java -cp . Main
```

---

## Author

Rajeev Sritam Mohapatra

MCA Student

Regional College of Management, Bhubaneswar