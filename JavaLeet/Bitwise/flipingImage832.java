package JavaLeet.Bitwise;

import java.util.Arrays;

public class flipingImage832 {
    public static void main(String[] args) {
        int[][] image = {{1,1,0},{1,0,1},{0,0,0}};

        int[][] ans =  flipingImage(image);

        for(int[] row : ans){
            System.out.println(Arrays.toString(row));
        }
    }

    static int[][] flipingImage(int[][] image){
        for(int[] row : image){
            for (int i = 0; i < (image[0].length + 1) / 2; i++) {
                int temp = row[i] ^ 1; // for reversing
                row[i] = row[image[0].length - i - 1] ^ 1;
                row[image[0].length - i - 1] = temp;
            }
        }
        return image;
    }
}
