import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        //Звдвча 1
        System.out.println("Task 1");
        int[] weight = new int[3];
        weight[0] = 1;
        weight[1] = 2;
        weight[2] = 3;
        float[] threeFractionalNumbers = {1.57f, 7.654f, 9.986f};
        int arbitrary[] = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11,};

        //Звдвча 2
        System.out.println("Task 2");
        for (int i = 0; i < weight.length; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(weight[i]);
        }
        System.out.println();

        for (int i = 0; i < threeFractionalNumbers.length; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(threeFractionalNumbers[i]);
        }
        System.out.println();

        for (int i = 0; i < arbitrary.length; i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(arbitrary[i]);
        }
        System.out.println();

        //Звдвча 3
        System.out.println("Task 3");

        for (int i = weight.length - 1; i >= 0; i--) {
            if (i < weight.length - 1) {
                System.out.print(", ");
            }
            System.out.print(weight[i]);
        }
        System.out.println();
        for (int i = threeFractionalNumbers.length - 1; i >= 0; i--) {
            if (i < threeFractionalNumbers.length - 1) {
                System.out.print(", ");
            }
            System.out.print(threeFractionalNumbers[i]);
        }
        System.out.println();

        for (int i = arbitrary.length - 1; i >= 0; i--) {
            if (i < arbitrary.length - 1) {
                System.out.print(", ");
            }
            System.out.print(arbitrary[i]);
        }
        System.out.println();

        //Звдвча 4
        System.out.println("Task 4");

        for (int f = 0; f < weight.length; f++) {
            if (weight[f] % 2 != 0) {
                weight[f] += 1;
            }
        }
        System.out.println(Arrays.toString(weight));

        for (int f = 0; f < threeFractionalNumbers.length; f++) {
            if (threeFractionalNumbers[f] % 2 != 0) {
                threeFractionalNumbers[f] += 1;
            }
        }
        System.out.println(Arrays.toString(threeFractionalNumbers));

        for (int f = 0; f < arbitrary.length; f++) {
            if (arbitrary[f] % 2 != 0) {
                arbitrary[f] += 1;
            }
        }
        System.out.println(Arrays.toString(arbitrary));


    }
}
