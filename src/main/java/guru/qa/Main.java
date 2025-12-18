package guru.qa;


public class Main {


    public static void main(String[] args) {
    int a = 5;
    int b = 7;
    double c = 15.4;
    int d = Integer.MAX_VALUE;

    System.out.println("Сумма двух переменных равна: " + (a + b));
    System.out.println("Произведение двух переменных равно: " + (a * b));
    System.out.println("Результат вычитания равно: " + (a - b));
    System.out.println("Деление двух переменных равно: " + (b / a));
    System.out.println("Результат выполнения нескольких арифметических операция над int и double: " + ((a + c) / b));
    System.out.println("Результат выполнения логических операций: \na > b: " + (a > b) + "\nc >= b: " + (c >= b));
    System.out.println("Максимальное значение типа данных int: " + d);
    System.out.println("Переполнение при арифметическое операции " + (d + 1));










        }
    }
