import java.util.Scanner;

public class Nomer3 {
    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan sebuah kalimat: ");
        String kalimat = sc.nextLine();

        int length = kalimat.length();

        int startind = (int) (Math.random() * length);
        int endind = (int) (Math.random()*length);

        if (startind > endind) {
            int temp = startind;
            startind = endind;
            endind = temp;
        }

        String comparison = kalimat.substring(startind, endind+1);


        System.out.print("Apa substring dari indeks " + startind + " hingga " + endind + "? ");
        String jawaban = sc.nextLine();
        if (jawaban.equals(comparison)) {
            System.out.print("BENARR!!! Keren, kamu sudah bisa string dan indexing");
        } else {
            System.out.print("Kurang tepat. jawaban yang benar adalah: " + comparison);
        }

        sc.close();
    }
}
