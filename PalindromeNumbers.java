public class PalindromeNumbers {
    public static void main(String[] args) {
        int count = 0;
        int number = 1;
        while (count < 5) {
            if (isPalindrome(number)) {
                System.out.println(number);
                count++;
            }
            number++;
        }
    }
    static boolean isPalindrome(int number) {
        int original = number;
        int reversed = 0;
        while (number > 0) {
            reversed = reversed * 10 + number % 10;
            number /= 10;
        }
        return original == reversed;
    }
}