package src;

import java.util.Arrays;

public class andrewNovoDz0902 {
    public static void main(String[] args) {
        /*1. Создайте массив из всех нечётных чисел от 1 до 30,
        выведите его на экран в строку, а затем этот же массив
        выведите на экран тоже в строку, но в обратном порядке(30 29 28 27 … 7 5 3 1).*/

        int[] a = new int[]{1, 3, 5, 7, 9, 11, 13, 15, 17, 19, 21, 23, 25, 27, 29};
        System.out.print("Задача 1" + "\n" + "Прямой порядок: ");
        for(int i = 0; i <= a.length - 1; i++){
            System.out.print(a[i]);
            if(i < a.length - 1){
                System.out.print(", ");
            }
        }
        System.out.print("\n" + "Обратный порядок: ");
        for(int i = a.length - 1; i>=0; i--){
            System.out.print(a[i]);
            if(i>0){
                System.out.print(", ");
            }
        }
        System.out.println("\n" + "\n" + "Задача 2");
        /*2.
        Создайте массив из всех чётных чисел от 2 до 25 и выведите элементы массива
        на экран сначала в строку, отделяя один элемент от другого пробелом, а затем
        в столбик (отделяя один элемент от другого началом новой строки).
        Перед созданием массива подумайте, какого он будет размера.*/
        int size =0;
        for(int i=2; i<=25; i++){
            if(i%2 == 0) {
                size++;
            }
        }
        System.out.print("Размер массива: " + size + "\n");

        int[] mas = new int[size];

        int asd = 0;
        for (int i = 2; i <= 25; i++) {
            if (i % 2 == 0) {
                mas[asd] = i;
                asd++;
            }
        }
        System.out.print("Вывод массива встроку отделяя каждый элемент пробелом: ");
        for(int i=0; i < mas.length; i++){
            System.out.print(mas[i] + " ");
        }
        System.out.println();
        System.out.print("Вывод всех элементов массива в столбик: " + "\n");
        for(int i=0; i < mas.length; i++){
            System.out.println(mas[i]);
        }

        /*3. Создайте массив из 100 элементов
        Заполните массив случайным числами и выведите максимальное, минимальное и среднее значение.
        Для генерации случайного числа испольуйте метод Math.random()*/
        System.out.println("\n" + "Задача 3");
        double[] numbers = new double[100];
        for(int i = 0; i<numbers.length; i++){
            numbers[i] = Math.round(Math.random() * 100);
        }
        double max = numbers[0];
        double min = numbers[0];
        double sum =0;
        for(int i = 0; i < numbers.length; i++){
            if(numbers[i] < min){
                min = numbers[i];
            }
            if(numbers[i] > max){
                max = numbers[i];
            }
            sum += numbers[i];
        }
        double average = sum/numbers.length;
        System.out.println("Максимальное значение: " + max +
                "\n" + "Минимальное значение: " + min +
                "\n" + "Среднее значение: " + average);

        /*4. Вывести в консоль все числа от 1 до 100,
        которые делятся на 5 без остатка. Используем цикл do-while.*/

        System.out.println("\n" + "Задача 4 ");
        int n5 =1;
        do{
            if(n5 % 5 == 0){
                System.out.print(n5);
                if(n5<100){
                    System.out.print(", ");
                }
            }
            n5++;
        }while(n5<=100);

        /*5. Задать целочисленный массив, состоящий из элементов 0 и 1.
        Например: [ 1, 1, 0, 0, 1, 0, 1, 1, 0, 0 ].
        С помощью цикла и условия заменить 0 на 1, 1 на 0;*/


        System.out.println("\n" + "\n" + "Задача 5");
        int[] mas5 = {1, 0, 1, 1, 1, 0, 1, 0, 0, 1, 0, 1};
        System.out.println("Массив изначально: " + Arrays.toString(mas5));
        for(int i = 0; i < mas5.length; i++){
            if(mas5[i]==1){
                mas5[i]=0;
            }else if(mas5[i]==0){
                mas5[i]=1;
            }
        }
        System.out.println("Массив после: " +"     "+ Arrays.toString(mas5));

        /*6. Создать квадратный двумерный целочисленный массив 3x3 ,
        и с помощью цикла(-ов) заполнить его диагональные элементы единицами;*/

        System.out.println("\n" + "Задача 6");
        int[][] tmas = {{22, 24 ,26}, {16, 34, 34}, {71, 24,81}};
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                if(i == j || i + j == 2){
                    tmas[i][j]=1;
                }
            }
        }
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                System.out.print(" " + tmas[i][j] + " ");
            }
            System.out.println();
        }
    }
}
