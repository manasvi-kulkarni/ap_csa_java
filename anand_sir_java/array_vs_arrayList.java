import java.util.ArrayList;

public class array_vs_arrayList {
    public static void main (String args[]){
        int[] array = new int[6];
        array[0] = 1;
        array[1] = 2;
        array[2] = 3;
        array[3] = 4;
        array[4] = 5;
        array[5] = 6;

        for (int i = 0; i < 6; i++){
            System.out.println(array[i]);
        }

        ArrayList<Integer> intArrayList = new ArrayList<Integer>();

        intArrayList.add(1);
        intArrayList.add(2);
        intArrayList.add(3);
        intArrayList.add(4);
        intArrayList.add(5);
        intArrayList.add(6);
        intArrayList.add(7);
        intArrayList.add(8);
        intArrayList.add(9);
        intArrayList.add(10);

        // for (int i = 0; i < intArrayList.size(); i++){
        System.out.println(intArrayList);

        int[][] twoDArray = new int[3][3];

        twoDArray[0][0] = 1;
        twoDArray[0][1] = 0;
        twoDArray[0][2] = 1;
        twoDArray[1][0] = 1;
        twoDArray[1][1] = 0;
        twoDArray[1][2] = 0;
        twoDArray[2][0] = 1;
        twoDArray[2][1] = 0;
        twoDArray[2][2] = 1;

        for (int i = 0; i < twoDArray.length; i++){
            for (int j = 0; j < twoDArray[i].length; j++){
                System.out.print(twoDArray[i][j] + " ");
            }
            System.out.println();
        }

        int sum = 0;
        for (int i = 0; i < twoDArray.length; i++){
            for (int j = 0; j < twoDArray[i].length; j++){
                sum += twoDArray[i][j];
            }
        }
        System.out.println("Sum of the objects in the 2-D array is: " + sum);
    }
}

// find the sum of all the elements diagonally in the 2-D array