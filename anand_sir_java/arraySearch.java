/*
    Write a java program to implement linear search algorithm.
    The program should take an array of integers and a target integer as 
    input, and return the index of the target integer in the array if 
    found, or -1 if not found.

    array = [45, 12, 89, 102, 6, 78, 57, 22, 204]

    target = 3
    output = -1
    target = 78
    output = 5
                    
     */

public class arraySearch {
    public static void main(String[] args){
        int[] array = {45, 12, 89, 102, 6, 78, 57, 22, 204};  
        int val = 78;
        int index = findRayVal(val, array);
        System.out.println(index);
    }

    public static int findRayVal(int val, int[] array){
        int index = -1;
        for (int i = 0; i < array.length; i++){
            if (array[i] == val)
                index = i;
        }
        return index;
    }
}


