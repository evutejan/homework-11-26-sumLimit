public class Main {
    public static int sumLimit (int a, int b){
        int sum = a + b;
        int aDigits = String.valueOf(a).length();
        int sumDigits = String.valueOf(sum).length();

        if (sumDigits == aDigits) {
            return sum;
        } else return a;
    }
    public static void main(String[] args) {
        System.out.println(sumLimit (2, 3)); //5
        System.out.println(sumLimit (8, 3)); //8
        System.out.println(sumLimit (8, 1)); // 9
    }
}
