import java.util.Scanner; 

public class LatihanUKLsulit2 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        System.out.println("Masukkan Jumlah Baris Matriks: ");
        int baris = input.nextInt();
        System.out.println("Masukkan Jumlah Kolom Matriks: ");
        int kolom = input.nextInt();

        int[][] A = new int [baris][kolom];
        int[][] B = new int [baris][kolom];
        int[][] C = new int [baris][kolom];

        System.out.println("Masukkan Elemen-Elemen Matriks A: ");
        for (int i = 0; i < baris; i++){
            for (int j = 0; j < kolom; j++) {
                System.out.println("A[" + i + "]]" + j + "] = ");
                A[i][j] = input.nextInt();
            }
        }
        System.out.println("Masukkan Elemen-Elemen Matriks B:");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.println("B[" + i + "]["  + j + "] =");
                B[i][j] = input.nextInt();
            }
        }
        //Penjumlahan Matriks
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                C[i][j] = A[i][j] + B[i][j];

            }
        }
        System.out.println("Hasil Penjumlahan Matriks (A + B):");
        for (int i = 0; i < baris; i++){
            for (int j = 0; j < kolom; j++) {
                System.out.print(C[i][j] + " ");                
        }
        System.out.println();
    
    }
}

}
