package org.example;


import java.io.*;
import java.nio.file.FileAlreadyExistsException;

import static java.lang.Integer.parseInt;

public class Main {
    public static void main(String[] args) {

        //WYJATKI

        String text = null;
//        System.out.println(text.length());

//        int a = 10 / 0;
//
//        System.out.println(a);


/*


                    Throwable = klasa z ktorej wszystko wychodzi
                    /        \
                   /          \
                Error        Exception
                  |          /        \
                  |         /          \
            (VirtualMachine)  RuntimeException  (inne) = np IO Exception
                 Errors       (unchecked)    (checked)
                                  |
                    ┌─────────────┼─────────────┐
                    |             |             |
            NullPointer  NumberFormat  ArrayIndexOutOf
            Exception    Exception      BoundsException

JVM - silnik javy

Przyklady errorow:
OutOfMemoryError =  Brak pamieci
StackOverFlow = nieskonczone zapetlenie
VirtualMachineError = Kiedy JVM sie wysypie



 */
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("buffered.txt"));
        } catch (FileNotFoundException e) {
            System.out.println("Nie ma takiego pliku, wybierz inny!");
        } finally {
            //to co tu damy wykona sie zawsze nizaleznie od tego czy uda sie try czy bedzie exception
            System.out.println("to sie wykona zawsze");
        }

        //try with resources

//normalnie
        try {
            FileReader fileReader = new FileReader("file.txt");//tutaj otwieramy
        } catch (FileNotFoundException e) {
            System.out.println("i cos tam lapienmy");
        } finally {
            //tutaj zawsze robic fileReader.close();

        }

        //z uwyciem try with resources

        try (FileReader fileReader = new FileReader("file.txt");) {
            System.out.println("cos tam robimy");
        } catch (IOException e) {
            System.out.println("cos tam");
        }
        //nie musimy ddab o .close() dlatego ze try with resources implementuje interfejs autoCloseable i robi to z automatu wiec
        // zawsze przy operacji na plikach uzywamy tego bloku

        /*

         */
        //        ZADANIE 1: OBSŁUGA PARSOWANIA ⭐
        //            Napisz metodę która:
        //
        //            Przyjmuje String
        //            Parsuje go na int
        //            Jeśli się nie uda - zwraca wartość domyślną (np. 0)
        //            public static int parseOrDefault(String text, int defaultValue) {
        //                // Twój kod
        //            }
        //
        //            // Test:
        //            System.out.println(parseOrDefault("123", 0));    // 123
        //            System.out.println(parseOrDefault("abc", 0));    // 0
        //            System.out.println(parseOrDefault("", -1));      // -1
        System.out.println("Zadanie 1");
        System.out.println(parseOrDefault("123", 0));
        System.out.println(parseOrDefault("abc", 0));
        System.out.println(parseOrDefault("", -1));


        //ZADANIE 2: WALIDACJA EMAIL ⭐⭐
        //
        //Napisz metodę validateEmail(String email) która:
        //
        //• Sprawdza czy email zawiera "@"
        //• Jeśli nie – rzuca IllegalArgumentException z komunikatem
        System.out.println(validateEmail("bielykovy@zadyma.com"));
        //  System.out.println(validateEmail("cirilla12.pl"));

        //        ZADANIE 3: TRY-CATCH Z WIELOMA WYJĄTKAMI ⭐⭐
//        Napisz metodę która:
//
//        Czyta String z tablicy args (może być ArrayIndexOutOfBoundsException)
//        Parsuje go na int (może być NumberFormatException)
//        Dzieli 100 przez tę liczbę (może być ArithmeticException)
//        Obsłuż wszystkie 3 wyjątki osobno

        String[] test1 = {"5"};
        System.out.println(readStrings(test1));
        String[] test2 = {"0"};
        System.out.println(readStrings(test2));
        String[] test3 = {"blabla"};
        System.out.println(readStrings(test3));
        String[] test4 = {};
        System.out.println(readStrings(test4));

    }

    public static int readStrings(String[] args) {
        try {
            return 100 / Integer.parseInt(args[0]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Pusta tablica!!");
        } catch (NumberFormatException e) {
            System.out.println("Brakuje numerów");
        } catch (ArithmeticException e) {
            System.out.println("Nie dziel cholero przez 0");
        }
        return 0;
    }

    public static String validateEmail(String email) {
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Invalid email!");
        }
        return email;
    }


    public static int parseOrDefault(String text, int defaultValue) {
        try {
            return Integer.parseInt(text);

        } catch (NumberFormatException e) {
            return defaultValue;

        }

    }
}






