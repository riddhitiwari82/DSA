import java.util.*;

public class Checksorted {
    void solution(int arr[]){

    boolean isSorted = true;
        for(int i =0;i<arr.length-1;i++){
            if(arr[i]>arr[i+1]){
                isSorted = false;
                break;
            }
        }
        System.out.println("Is the array sorted? " + isSorted);
    }
    public static void main(String[] args) {
        Checksorted obj = new Checksorted();
        int arr[] = {1, 2, 3, 4, 5};
        obj.solution(arr);
    }
}
