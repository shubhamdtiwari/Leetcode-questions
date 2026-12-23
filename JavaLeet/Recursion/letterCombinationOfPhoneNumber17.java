package JavaLeet.Recursion;

import java.util.ArrayList;
import java.util.List;

public class letterCombinationOfPhoneNumber17 {
    public static void main(String[] args) {
        System.out.println();
    }

    static List<String> comb(String p, String up) {
        if (up.isEmpty()) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        int digit = up.charAt(0) - '0';

        ArrayList<String> list = new ArrayList<>();
        int range = digit * 2;

        if(digit == 9){
            range += (digit - 1);
        }else {
            range +=  digit - (digit == 7 || digit == 8 ? 2 : 3);
        }

        for(int i = ((digit - 2) * 3) + (digit == 9 || digit == 8 ? 1 : 0); i < range; i++){
            char ch = (char)('a' + i);
            list.addAll(comb(p + ch, up.substring(1)));
        }
        return list;
    }
}
