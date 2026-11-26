package Day3;

public class Question21 {
    public static void printSpiral(int a[][], int r, int c) {
        int srow = 0;
        int scol = 0;
        int erow = r - 1;
        int ecol = c - 1;
        while (srow <= erow && scol <= ecol) {
            for (int i = scol; i <= ecol; i++) {
                System.out.println(a[srow][i]);
            }
            srow++;
            for (int i = srow; i <= erow; i++) {
                System.out.println(a[i][ecol]);
            }
            ecol--;
            if (srow <= erow) {
                for (int i = ecol; i >= scol; i--) {
                    System.out.println(a[erow][i]);
                }
                erow--;
            }
            if (scol <= ecol) {
                for (int i = erow; i >= srow; i--) {
                    System.out.println(a[i][scol]);
                }
                scol++;
            }
        }
    }

    public static void main(String[] args) {
        int[][] arr = {{1,2,3}, {4,5,6}, {7,8,9}};

        printSpiral(arr, 3, 3);

    }
}
