package JavaLeet.Recursion;

public class noOfStepsToObtainZero2169 {
    public static void main(String[] args) {
        System.out.println(count(13, 9));
        
    }
    static int count(int num1, int num2){
        if(num1 == 0 || num2 == 0){
            return 0;
        }

        int count = num1 >= num2 ? count(num1 - num2, num2) : count(num1, num2 - num1);
        count++;
        return count;
    }
}
