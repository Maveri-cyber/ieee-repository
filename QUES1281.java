public class QUES1281 {
    public int subtractProductAndSum(int n) {
        int product = 1;
        int sum = 0;

        while (n > 0) {
            int digit = n % 10;
            product *= digit;
            sum += digit;
            n /= 10;
        }

        return product - sum;
    }
    public static void main(String args[])
{
     QUES1281 obj = new QUES1281();
     System.out.println(obj.subtractProductAndSum(1281));
}
}

