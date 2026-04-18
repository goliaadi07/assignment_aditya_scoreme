## 1. What is the exact cause of ConcurrentModificationException in Java?
ConcurrentModificationException occurs when a collection object is modified while iterating.

## 2. What code pattern at line 142 most likely triggered this error?
for (Transaction t : list) {
    list.remove(t);
}

## 3. Provide the minimal code change (one or two lines) that resolves this safely.
list.removeIf(t -> condition);
