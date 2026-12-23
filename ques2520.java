import java.util.Scanner;

 class QUES2520 {
    public int countDigits(int num) {
        int temp = num;
        int count = 0;

        while (temp != 0) {
            int digit = temp % 10;

            if (num % digit == 0) {
                count++;
            }

            temp = temp / 10;
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num = input.nextInt();

        QUES2520 obj = new QUES2520();
        System.out.println(obj.countDigits(num));
    }
}
