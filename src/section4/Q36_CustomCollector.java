package section4;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collector;

// Write a custom Collector that joins strings in reverse order — use Collector.of(supplier, accumulator, combiner, finisher)
public class Q36_CustomCollector {

    public static void main(String[] args) {

        List<String> letters = Arrays.asList("a", "b", "c");
        // use LinkedList as accumulator with addFirst() to prepend each element
        // Expected: "cba"

        List<String> words = Arrays.asList("Java", "Streams", "are", "fun");
        // Expected: "funareStreamsjava"

        Collector<String, LinkedList<String>, Object> collector = Collector.of(
                LinkedList::new,
                LinkedList::addFirst,
                (a, b) -> {
                    b.addAll(a);
                    return b;
                },
                list -> String.join("", list)
        );

        Object collect = words.stream().collect(collector);
        System.out.println(collect);
    }
}


/*
Input List:  ["a", "b", "c"]
                    │
            ┌───────▼────────┐
            │  Supplier      │  →  creates: []
            └───────┬────────┘
                    │
            ┌───────▼────────────────────────┐
            │  Accumulator (addFirst)        │
            │  "a" → [a]                     │
            │  "b" → [b, a]                  │
            │  "c" → [c, b, a]               │
            └───────┬────────────────────────┘
                    │
            ┌───────▼────────┐
            │  Finisher      │  →  "cba"
            │  join("","")   │
            └────────────────┘

Understanding the Custom Collector
What is a Collector?
A Collector tells the Stream how to accumulate elements into a result. Collector.of() lets you build a custom one with 4 parts:
Collector.of(supplier, accumulator, combiner, finisher)

The 4 Parts Explained
1. Supplier — "Create the container"
LinkedList::new

Creates a fresh, empty LinkedList at the start
Think of it as: "What box do I put things into?"


2. Accumulator — "How to add each element"
LinkedList::addFirst

For each element in the stream, it calls addFirst() — which prepends to the front
This is the key trick that causes reversal

Stream: "a" → "b" → "c"

After "a":  [a]
After "b":  [b, a]      ← b goes to FRONT
After "c":  [c, b, a]   ← c goes to FRONT

3. Combiner — "Merge two containers (for parallel streams)"
java(a, b) -> { b.addAll(a); return b; }

Only used in parallel streams when the stream is split into chunks
Merges two partial LinkedLists together
In sequential streams (like here), this is never called


4. Finisher — "Convert container to final result"
list -> String.join("", list)

Takes the final LinkedList and joins all elements into one String
[c, b, a] → "cba"

 */