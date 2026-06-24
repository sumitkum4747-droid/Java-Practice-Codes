import java.util.*;

public class FourSum {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the Size of an Array : ");
        int size = sc.nextInt();

        int nums[] = new int[size];

        System.out.print("Enter the Target : ");
        int target = sc.nextInt();

        for (int i = 0; i < size; i++) {
            System.out.print("Enter the digits : ");
            nums[i] = sc.nextInt();
        }

        for (int i = 0; i < size - 3; i++) {
            for (int j = i + 1; j < size - 2; j++) {
                for (int k = j + 1; k < size - 1; k++) {
                    for (int l = k + 1; l < size; l++) {

                        if (nums[i] + nums[j] + nums[k] + nums[l] == target) {
                            System.out.println("{ " + nums[i] + " " + nums[j] + " " + nums[k] + " " + nums[l] + " }");
                        }
                    }
                }
            }
        }
    }
}
