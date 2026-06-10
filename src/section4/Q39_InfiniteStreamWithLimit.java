package section4;

import java.util.stream.Stream;

// Generate infinite Fibonacci stream using Stream.iterate() and take first 10
public class Q39_InfiniteStreamWithLimit {

    public static void main(String[] args) {

        // seed: int[]{0, 1}   function: arr -> new int[]{arr[1], arr[0] + arr[1]}
        // map each step to arr[0] to extract the Fibonacci number, limit(10)
        // Expected: 0 1 1 2 3 5 8 13 21 34

        // also show powers of 2 using Stream.iterate(1, n -> n * 2).limit(10)
        // Expected: 1 2 4 8 16 32 64 128 256 512

        Stream.iterate(new int[]{0, 1}, arr -> new int[]{arr[1], arr[0] + arr[1]})
                .limit(10)
                .map(arr -> arr[0])
                .forEach(x -> System.out.println("number - " + x));

        Stream.iterate(1, n -> n * 2).limit(10)
                .forEach(x -> System.out.println("n->" + x));
    }
}
/*
Infinite Stream with Stream.iterate()
How Stream.iterate() Works
Stream.iterate(seed, function)
         ↓
   starts with seed
   each next = function(previous)
   runs FOREVER until .limit() stops it

First Time (Seed) — No Calculation
ROUND 1:
  iterate → just gives [0,1] directly   ← SEED, no calculation
  map     → picks arr[0] = 0
  forEach → prints "0"

From Round 2 onwards — Calculation Happens FIRST, then flows down
ROUND 2:
  iterate → takes previous [0,1]
            calculates → [1, 0+1] = [1,1]   ← CALCULATE FIRST
            then sends [1,1] DOWN ↓
  map     → picks arr[0] = 1
  forEach → prints "1"

ROUND 3:
  iterate → takes previous [1,1]
            calculates → [1, 1+1] = [1,2]   ← CALCULATE FIRST
            then sends [1,2] DOWN ↓
  map     → picks arr[0] = 1
  forEach → prints "1"

Full Pipeline Visual
Stream.iterate(seed)          ← infinite generator
        ↓
    .limit(10)                ← STOP after 10 elements
        ↓
    .map(arr -> arr[0])       ← transform (Fibonacci only)
        ↓
    .forEach(print)           ← terminal operation
 */
