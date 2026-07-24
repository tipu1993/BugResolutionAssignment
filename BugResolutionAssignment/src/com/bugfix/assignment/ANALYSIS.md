# Task 2 Analysis

## 1. What is the exact cause of ConcurrentModificationException in Java?

ConcurrentModificationException occurs when we modify a collection while iterating over it using a for-each loop or an Iterator. Since the collection changes during iteration, Java detects it and throws this exception.

## 2. What code pattern at line 142 most likely triggered this error?

The most likely reason is removing an element from the list inside a for-each loop.

Example:

for (Transaction tx : transactions) {
    if (tx.isInvalid()) {
        transactions.remove(tx);
    }
}

## 3. Provide the minimal code change (one or two lines) that resolves this safely.

Use an Iterator and call `iterator.remove()` instead of `list.remove()`.

Example:

```java
Iterator<Transaction> iterator = transactions.iterator();

if (iterator.next().isInvalid()) {
    iterator.remove();
}