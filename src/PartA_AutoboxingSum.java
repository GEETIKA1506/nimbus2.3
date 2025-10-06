//EXPERIMENT 2.2

import java.util.*;

public class PartA_AutoboxingSum {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        int sum = 0;
        for (Integer num : numbers) {
            sum += num;
        }

        System.out.println("Sum of numbers: " + sum);
    }
}
