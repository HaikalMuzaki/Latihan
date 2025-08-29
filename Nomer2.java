import java.util.Scanner;

public class Nomer2 {
    public static void main (String [] args){
        
        Scanner sc = new Scanner(System.in);

        System.out.print("masukkan angka pertama: ");
        int num1 = sc.nextInt();
        System.out.print("masukkan angka kedua: ");
        int num2 = sc.nextInt();
        System.out.print("masukkan angka ketiga: ");
        int num3 = sc.nextInt();
        System.out.print("masukkan angka keempat: ");
        int num4 = sc.nextInt();

        int i = num1;
        int j = num2;
        int k = num3;
        int l = num4;

        if (i>j){
            if (i>k){
                if (i>l){
                    System.out.println("Angka terbesar adalah " + i);
                    if (l<k){
                        if (l<j){
                            System.out.println("Angka terkecil adalah " + l );
                        } else {
                            if (j<k) {
                                System.out.println("Angka terkecil adalah " + j);
                            } else {
                                System.out.println("Angka terkecil adalah " + k);                              
                            }
                        }
                    } else {
                        if (k<j){
                            System.out.println("Angka terkecil adalah " + k);
                        } else {
                            System.out.println("Angka terkecil adalah " + j);
                        }
                    }
                } else {
                    System.out.println("Angka terbesar adalah " + l);
                    if (k<j) {
                        System.out.println("Angka terkecil adalah " + k);
                    } else {
                        System.out.println("Angka terkecil adalah " + j);
                    }
                }
            } else {
                if (k>l){
                    System.out.println("Angka terbesar adalah " + k);
                    if (j<l){
                        System.out.println("Angka terkecil adalah " + j);
                    } else {
                        System.out.println("Angka terkecil adalah " + l);
                    }
                } else {
                    System.out.println("Angka terbesar adalah " + l);
                    System.out.println("Angka terkecil adalah " + j);
                }
            }
        } else {
            if (j>k){
                if (j>l){
                    System.out.println("Angka terbesar adalah " + j);
                    if (i<k){
                        if (i<l){
                            System.out.println("Angka terkecil adalah " + i);
                        } else {
                            System.out.println("Angka terkecil adalah " + l);
                        }
                    } else {
                        if (k<l){
                            System.out.println("Angka terkecil adalah " + k);
                        } else {
                            System.out.println("Angka terkecil adalah " + l);
                        }
                    }
                } else {
                    System.out.println("Angka terbesar adalah " + l);
                    if (i<k){
                        System.out.println("Angka terkecil adalah " + i);
                    } else {
                        System.out.println("Angka terkecil adalah " + k);
                    }
                }
            } else {
                if (k>l){
                    System.out.println("Angka terbesar adalah " + k);
                    if (i<l){
                        System.out.println("Angka terkecil adalah " + i);
                    } else {
                        System.out.println("Angka terkecil adalah " + l);
                    }
                } else {
                    System.out.println("Angka terbesar adalah " + l);
                    System.out.println("Angka terkecil adalah " + i);
                }
            }
        }
        sc.close();

    }
    
}
