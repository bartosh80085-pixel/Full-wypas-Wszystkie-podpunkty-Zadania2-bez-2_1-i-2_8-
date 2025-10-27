import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int wybor;

        do {
            System.out.println("\n=== MENU ZADAŃ ===");
            System.out.println("1 - Zadanie 2_2: Wypisywanie liczby");
            System.out.println("2 - Zadanie 2_3: Suma dwóch liczb");
            System.out.println("3 - Zadanie 2_4: Kalkulator");
            System.out.println("4 - Zadanie 2_5: Liczby parzyste do 100");
            System.out.println("5 - Zadanie 2_6: Test liczby pierwszej");
            System.out.println("6 - Zadanie 2_7: Porównanie dwóch liczb");
            System.out.println("7 - Zadanie 2_9: TrzyPięć");
            System.out.println("0 - Zakończ program");
            System.out.print("Wybierz zadanie: ");

            while (!scanner.hasNextInt()) {
                System.out.println("Podaj liczbę całkowitą!");
                scanner.nextLine();
            }
            wybor = scanner.nextInt();
            scanner.nextLine(); // czyszczenie bufora

            switch (wybor) {
                case 1:
                    zadanie2_2();
                    break;
                case 2:
                    zadanie2_3(scanner);
                    break;
                case 3:
                    zadanie2_4(scanner);
                    break;
                case 4:
                    zadanie2_5();
                    break;
                case 5:
                    zadanie2_6(scanner);
                    break;
                case 6:
                    zadanie2_7(scanner);
                    break;
                case 7:
                    zadanie2_9();
                    break;
                case 0:
                    System.out.println("Koniec programu.");
                    break;
                default:
                    System.out.println("Nieprawidłowy wybór!");
            }
        } while (wybor != 0);

        scanner.close();
    }

    // Zadanie 2_2 – wypisywanie liczby
    public static void zadanie2_2() {
        int liczba = 42;
        System.out.println("Wartość zmiennej to: " + liczba);
    }

    // Zadanie 2_3 – suma dwóch liczb
    public static void zadanie2_3(Scanner scanner) {
        System.out.print("Podaj pierwszą liczbę: ");
        double a = scanner.nextDouble();
        System.out.print("Podaj drugą liczbę: ");
        double b = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Suma wynosi: " + (a + b));
    }

    // Zadanie 2_4 – kalkulator
    public static void zadanie2_4(Scanner scanner) {
        System.out.println("Wybierz operację:");
        System.out.println("1 - Suma");
        System.out.println("2 - Różnica");
        System.out.println("3 - Iloczyn");
        System.out.println("4 - Iloraz");
        System.out.print("Twój wybór: ");

        int wybor = scanner.nextInt();
        System.out.print("Podaj pierwszą liczbę: ");
        double a = scanner.nextDouble();
        System.out.print("Podaj drugą liczbę: ");
        double b = scanner.nextDouble();
        scanner.nextLine();

        switch (wybor) {
            case 1:
                System.out.println("Suma = " + (a + b));
                break;
            case 2:
                System.out.println("Różnica = " + (a - b));
                break;
            case 3:
                System.out.println("Iloczyn = " + (a * b));
                break;
            case 4:
                if (b == 0)
                    System.out.println("Błąd: nie można dzielić przez 0!");
                else
                    System.out.println("Iloraz = " + (a / b));
                break;
            default:
                System.out.println("Nieprawidłowy wybór!");
        }
    }

    // Zadanie 2_5 – liczby parzyste do 100
    public static void zadanie2_5() {
        System.out.println("Liczby parzyste od 0 do 100:");
        for (int i = 0; i <= 100; i++) {
            if (i % 2 == 0)
                System.out.print(i + " ");
        }
        System.out.println();
    }

    // Zadanie 2_6 – test liczby pierwszej
    public static void zadanie2_6(Scanner scanner) {
        System.out.print("Podaj liczbę: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        if (n < 2) {
            System.out.println(n + " nie jest liczbą pierwszą.");
            return;
        }

        boolean pierwsza = true;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                pierwsza = false;
                break;
            }
        }

        if (pierwsza)
            System.out.println(n + " jest liczbą pierwszą.");
        else
            System.out.println(n + " nie jest liczbą pierwszą.");
    }

    // Zadanie 2_7 – porównanie dwóch liczb
    public static void zadanie2_7(Scanner scanner) {
        System.out.print("Podaj pierwszą liczbę (całkowitą, parzystą, różną od zera, w zakresie <-10;10>): ");
        int a = scanner.nextInt();
        System.out.print("Podaj drugą liczbę (całkowitą, parzystą, różną od zera, w zakresie <-10;10>): ");
        int b = scanner.nextInt();
        scanner.nextLine();

        if (a == 0 || b == 0) {
            System.out.println("Błąd: liczby muszą być różne od zera!");
        } else if (a % 2 != 0 || b % 2 != 0) {
            System.out.println("Błąd: liczby muszą być parzyste!");
        } else if (a < -10 || a > 10 || b < -10 || b > 10) {
            System.out.println("Błąd: liczby muszą być w zakresie <-10;10>!");
        } else {
            if (a > b)
                System.out.println("Większa liczba to: " + a);
            else if (b > a)
                System.out.println("Większa liczba to: " + b);
            else
                System.out.println("Obie liczby są równe.");
        }
    }

    // Zadanie 2_9 – TrzyPięć
    public static void zadanie2_9() {
        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0 && i % 5 == 0)
                System.out.println("TRZY-PIĘĆ");
            else if (i % 3 == 0)
                System.out.println("TRZY");
            else if (i % 5 == 0)
                System.out.println("PIĘĆ");
            else
                System.out.println(i);
        }
    }
}
