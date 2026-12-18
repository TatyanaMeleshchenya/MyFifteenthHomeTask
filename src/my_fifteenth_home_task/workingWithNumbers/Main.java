package my_fifteenth_home_task.workingWithNumbers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Integer> intList = Arrays.asList(1, 2, 5, 16, -1, -2, 0, 32, 3, 5, 8, 23, 4);

        List<Integer> positives = new ArrayList<>();
        for (Integer x : intList) {
            if (x > 0) {
                positives.add(x);
            }
        }

        List<Integer> evenPositives = new ArrayList<>();
        for (Integer x : positives) {
            if (x % 2 == 0) {
                evenPositives.add(x);
            }
        }

        Collections.sort(evenPositives);

        for (Integer x : evenPositives) {
            System.out.println(x);
        }
    }
}
