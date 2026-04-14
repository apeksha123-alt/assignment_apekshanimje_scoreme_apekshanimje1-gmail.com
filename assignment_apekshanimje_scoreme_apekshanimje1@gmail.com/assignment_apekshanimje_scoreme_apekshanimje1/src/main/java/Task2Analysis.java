
1.What is the exact cause of ConcurrentModificationException in Java?
Ans:ConcurrentModificationException occurs when a collection (like ArrayList) is modified structurally (add/remove) while it is being iterated using an Iterator, enhanced for-loop, or stream, except through the iterator’s own remove() method.
2. What code pattern at line 142 most likely triggered this error?
Ans:Most likely you are doing modification inside a loop, like:
for (Transaction t : transactions) {
    if (condition) {
        transactions.remove(t); // causes ConcurrentModificationException
    }
}

3. Provide the minimal code change (one or two lines) that resolves this safely.
Ans:
Iterator<Transaction> it = transactions.iterator();
while (it.hasNext()) {
    Transaction t = it.next();
    if (condition) {
        it.remove(); //safe removal
    }
}
