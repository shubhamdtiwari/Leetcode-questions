package JavaLeet.Recursion;

public class noRedceToZero1342 {
    public static void main(String[] args) {
        int n = 14;
        // System.out.println(steps(14,0));
        System.out.println(steps(14));

    }
    static int steps(int n, int c){
        if(n == 0){
            return c;
        }
        if(n % 2 == 0){
            c++;
            return steps(n / 2, c);
        }else if(n % 2 == 1){
            c++;
            return steps(n - 1, c);
        }
        return c;
    }

    static int steps(int n){
        if(n == 0){
            return 0;
        }
        int count = n % 2 == 0 ? steps(n / 2) : steps(n - 1);
        count++;

        return count;
    }
}
