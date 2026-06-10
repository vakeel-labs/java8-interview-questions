package section1;

import java.util.stream.IntStream;

// Print multiplication table of N using IntStream.rangeClosed() — no for-loop
public class Q10_MultiplicationTableIntStream {

    public static void main(String[] args) {

        int n = 5;
        IntStream.rangeClosed(1, 10).forEach(x ->
            System.out.printf("%d x %d = %d%n", n, x, n * x));
        // use IntStream.rangeClosed(1, 10) and print each row
        // Expected:
        //   5 x  1 =  5
        //   5 x  2 = 10
        //   ...
        //   5 x 10 = 50
    }
}
