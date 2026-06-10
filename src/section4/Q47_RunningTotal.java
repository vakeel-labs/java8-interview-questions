package section4;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

// Compute cumulative running sum without a loop — use AtomicInteger side-effect inside map()
public class Q47_RunningTotal {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        // AtomicInteger running = new AtomicInteger(0);
        // map(n -> running.addAndGet(n))  — works correctly for sequential streams only
        // Expected: [1, 3, 6, 10, 15]

        AtomicInteger atomicInteger = new AtomicInteger();
        List<Integer> collect = numbers.stream()
                .map(atomicInteger::addAndGet)
                .collect(Collectors.toList());
        System.out.println(collect);
    }
}
/*
Problem with Normal int inside Stream
java// ❌ This will NOT compile
int running = 0;
List<Integer> result = numbers.stream()
    .map(n -> {
        running += n;    // ERROR! Cannot modify local variable inside lambda
        return running;
    })
    .collect(Collectors.toList());

Rule: Lambda can only use variables that are effectively final (never changed)


Why AtomicInteger Works
java// ✅ This works
AtomicInteger running = new AtomicInteger(0);
numbers.stream()
    .map(running::addAndGet)   // running variable itself never reassigned
                               // only its INTERNAL value changes
int running = 0        →   running = 1  ← reassigning variable ❌
AtomicInteger running  →   running.addAndGet() changes INSIDE value ✅
                           variable itself stays same reference

Features of AtomicInteger
FeatureMeaning Thread-safeSafe to use in parallel streams
MutableInternal value can changeSame reference Variable itself never reassigned
addAndGet(n) Add + return new value in one step

 */
