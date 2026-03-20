//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;

void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    IO.println(String.format("Hello and welcome!"));

    System.out.println("Hello Apa Kabar ?");

    for (int i = 1; i <= 5; i++) {
        //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
        // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
        IO.println("i = " + i);
    }

    int score = 85;
    if (score >= 90) System.out.println("A");
    else if (score >= 80) System.out.println("B");
    else System.out.println("C");

    String role = "admin";
    switch (role) {
        case "admin" -> System.out.println("Full access");
        case "user"  -> System.out.println("Limited");
        default      -> System.out.println("Unknown");
    }

    for (int i = 0; i < 3; i++) System.out.println(i);

    int k = 0;
    while (k < 3) k++;

    do { k--; } while (k > 0);

    int hasil1 = add( 10, 20);
    double hasil2 = add(3.14, 2.17);
    int rarata = sum(1,2,3,4,5);

    System.out.println(hasil1);
    System.out.println(hasil2);
    System.out.println(rarata);
}

static int add(int a, int b) { return a + b; }
static double add(double a, double b) { return a + b; } // overload

static int sum(int... xs) {
    int total = 0;
    for (int x : xs) total += x;
    return total;
}