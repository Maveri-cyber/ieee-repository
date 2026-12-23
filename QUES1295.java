import java.util.Scanner;

public class QUES1295 {
    public int findNumbers(int[] nums) {
        int count = 0;

        for (int num : nums) {
            int digits = 0;

            do {
                digits++;
                num = num / 10;
            } while (num != 0);

            if (digits % 2 == 0) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = input.nextInt();
        }

        input.close();

        QUES1295 obj = new QUES1295();
        System.out.println(obj.findNumbers(nums));
    }
}