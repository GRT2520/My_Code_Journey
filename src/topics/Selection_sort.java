package topics;

import java.util.Arrays;

public class Selection_sort {
    static void main(String[] args) {
        int a[] = {9,2,4,6,5,3,7,10};
        for (int i = 0; i <a.length ; i++) {
            System.out.println(Arrays.toString(a));
            int min =i;
            for (int j = i+1; j <a.length ; j++) {
                if (a[j]<a[min]){
                    min = j;
                }
            }

            if (min != i){
                int temp = a[min];
                a[min]= a[i];
                a[i] = temp;
            }

        }
        System.out.println(Arrays.toString(a));
    }
}
