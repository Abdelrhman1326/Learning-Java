import java.util.*;

public class test {
    public static void main(String[] args) {
        int[] array = new int[5];
        for (int i = 0; i < array.length; i++) {
            array[i] = array.length - i;
        }

        for (int num : array)
            System.out.print(num + " ");
        System.out.println();

        Arrays.sort(array, 0, 2);
        for (int num : array)
            System.out.print(num + " ");
        System.out.println();

        int[] b = Arrays.copyOfRange(array, 0, 3);
        for (int num : b)
            System.out.print(num + " ");
        System.out.println();
    }
}