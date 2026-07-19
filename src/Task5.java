import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class Task5 {

    public static int countStudents(int[] students, int[] samsas) {

        int count0 = 0; // для круглых
        int count1 = 0; // для квадратных

        for (int student : students) {
            if (student == 0) {
                count0++;
            } else {
                count1++;
            }
        }


        for (int samsa : samsas) {
            if (samsa == 0) {

                if (count0 == 0) {
                    break;
                }
                count0--;
            } else {

                if (count1 == 0) {
                    break;
                }
                count1--;
            }
        }

        return count0 + count1;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.println("Введите предпочтения студентов (через пробел): ");
        String[] studentsInput = scanner.nextLine().trim().split("\\s+");
        int[] students = new int[studentsInput.length];
        for (int i = 0; i < studentsInput.length; i++) {
            students[i] = Integer.parseInt(studentsInput[i]);
        }


        System.out.println("Введите типы самсы в стопке (через пробел, от вершины к низу): ");
        String[] samsasInput = scanner.nextLine().trim().split("\\s+");
        int[] samsas = new int[samsasInput.length];
        for (int i = 0; i < samsasInput.length; i++) {
            samsas[i] = Integer.parseInt(samsasInput[i]);
        }

        // Вычисляем результат
        int unableToEat = countStudents(students, samsas);
        System.out.println("Output: " + unableToEat);

        scanner.close();
    }
}
