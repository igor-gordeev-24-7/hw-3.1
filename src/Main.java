import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1) Сумма от 1 до N Ввод: одно целое N (N ≥ 1). Вывести: сумму 1 + 2 + … + N.
//        int number = sc.nextInt();
//        int sum = 0;
//        int i = 1;
//
//        while (i <= number) {
//            sum += i;
//            i++;
//        }
//        System.out.println(sum);

        // 2) Сумма квадратов нечётных ≤ N Ввод: N. Вывести: 1² + 3² + 5² + ... ≤ N. Подсказка: шаг цикла i += 2.
//        int number = sc.nextInt();
//        int sum = 0;
//        int i = 1;
//
//        while (i <= number) {
//            sum += i * i;
//            i += 2;
//        }
//        System.out.println(sum);

        // 3) Факториал N (0 ≤ N ≤ 20) Ввод: N. Вывести: N!. Подсказка: используйте long
//          int number = sc.nextInt();
//          long factorial = 1;
//          for (int i = 1; i <= number; i++) {
//              factorial *= i;
//          }
//          System.out.println(factorial);

        // 4) Среднее арифметическое N чисел Ввод: N, затем N целых. Вывести: среднее с точностью, например, до 3 знаков.
//        System.out.println("Введите число");
//        int num = sc.nextInt();
//        int sum = 0;
//
//        for (int i = 0; i < num; i ++) {
//            sum += sc.nextInt();
//        }
//
//        double average = (double) sum / num;
//        System.out.printf("%.3f%n", average);

        // 5) Подсчёт положительных из N вводимых Ввод: N, затем N целых. Вывести: сколько из них > 0.
//          System.out.println("Введите число");
//          int num = sc.nextInt();
//          int positiveCount = 0;
//          int negativeCount = 0;
//          for (int i = 0; i < num ; i++) {
//              int nextNum = sc.nextInt();
//              if(nextNum % 2 != 0) {
//                  positiveCount++;
//              } else {
//                  negativeCount++;
//              }
//          }
//          System.out.println("Положительных чисел: " + positiveCount + "\nОтрицательных: " + negativeCount);

        // 6) Степени двойки до N Ввод: N (N ≥ 1). Вывести: 1 2 4 8 ... пока число ≤ N. Подсказка: for (long x = 1; x <= N; x *= 2).
//            System.out.println("Введите число");
//            int num = sc.nextInt();
//            for (long x = 1; x <= num; x *= 2) {
//                System.out.println(x);
//            }

        // 7) Сумма цифр числа Ввод: неотрицательное целое n. Вывести: сумму его цифр. Подсказка: for (; n > 0; n /= 10) sum += n % 10; (обработайте n==0 отдельно).
//          System.out.println("Введите число");
//          int num = sc.nextInt();
//          int sum = 0;
//
//          if(num == 0) {
//              sum = 0;
//          } else {
//              for (; num > 0; num /= 10) {
//                  sum += num % 10;
//              }
//          }
//          System.out.println(sum);

        // 8) Разворот числа Ввод: одно число n. Вывести: n в обратном порядке.
//            System.out.println("Введите число");
//            int num = sc.nextInt();
//            int reversed = 0;
//
//            while (num > 0) {
//                int last = num % 10;
//                System.out.println("last" + last);
//
//                reversed = reversed * 10 + last;
//                System.out.println("reversed" + reversed);
//
//
//                num /= 10;
//                System.out.println("num" + num);
//
//            }
//            System.out.println(reversed);

        // 9) Проверка числа на простоту Ввод: n (n ≥ 2). Вывести: YES, если простое, иначе NO. Подсказка: проверять делители до i*i ≤ n (один for).
//            System.out.println("Введите число");
//            int num = sc.nextInt();
//            int i = 2;
//            boolean flag = true;
//3
//            while (i < num) {
//                if (num % i == 0) {
//                    flag = false;
//                    break;
//                }
//                i++;
//            }
//            System.out.println(flag ? "YES" : "NO");

        // 10) Арифметическая прогрессия Ввод: a, d, n. Вывести: первые n членов прогрессии: a, a+d, a+2d, .... Подсказка: печатайте с пробелом, заканчивайте переводом строки.

//          int a = sc.nextInt();
//          int d = sc.nextInt();
//          int n = sc.nextInt();
//
//          for (int i = 0; i < n; i++) {
//              int term = a + i * d;
//              System.out.print(term + " ");
//          }
//
//          System.out.println();
    }
}