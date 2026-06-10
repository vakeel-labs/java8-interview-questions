package section4;

import java.util.List;
import java.util.Optional;

// Chain Optional map(), filter(), orElse() to safely transform a nullable string
public class Q49_OptionalChaining {

    public static void main(String[] args) {

        // chain: ofNullable → map(trim) → filter(not empty) → map(capitalise first letter) → orElse("N/A")
        Optional<String> name1 = Optional.ofNullable("alice");  // Expected: Alice
        Optional<String> name2 = Optional.ofNullable("  ");     // Expected: N/A  (blank after trim)
        Optional<String> name3 = Optional.ofNullable(null);     // Expected: N/A

        for (Optional<String> opt : List.of(name1, name2, name3)) {
            String out = opt
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .map(s -> Character.toUpperCase(s.charAt(0)) + s.substring(1).toLowerCase())
                    .orElse("N/A");
            System.out.println(out);
        }

        // also demonstrate orElse() vs orElseGet():
        // orElse(value)        — evaluates value ALWAYS (eager)
        // orElseGet(supplier)  — evaluates supplier ONLY when Optional is empty (lazy)


// orElse vs orElseGet
        Optional<String> present = Optional.of("Alice");
        Optional<String> empty = Optional.empty();

        System.out.println("=== orElse (EAGER) ===");

        // present optional with orElse
        String r1 = present.orElse(expensiveDefault());
        System.out.println(r1);
        // >>> expensiveDefault() was CALLED!   ← called even though value exists!
        // Alice

        // empty optional with orElse
        String r2 = empty.orElse(expensiveDefault());
        System.out.println(r2);
        // >>> expensiveDefault() was CALLED!
        // Default Name


        System.out.println("=== orElseGet (LAZY) ===");

        // present optional with orElseGet
        String r3 = present.orElseGet(() -> expensiveDefault());
        System.out.println(r3);
        // NO call made!  ← skipped because value exists
        // Alice

        // empty optional with orElseGet
        String r4 = empty.orElseGet(() -> expensiveDefault());
        System.out.println(r4);
        // >>> expensiveDefault() was CALLED!   ← only called when empty
        // Default Name


    }

    private static String expensiveDefault() {
        System.out.println("printing default value");
        return "default value";
    }
}
