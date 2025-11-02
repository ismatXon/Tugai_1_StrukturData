import java.util.LinkedList;

public class Tugas1 {
    public static void main(String[] args) {
   int StrukturBaris;

   String KataBaru = "Deklarasi tipe data String";

//    System.out.println(KataBaru);

// (07, 10, 20, 23)
    
    int[] empatAngka = {07,10,20,23};
    // for ( int angka : empatAngka){
    //     System.out.print(angka+ " ");
    // }


    // (1, 3, 5, 14, 19, 20, 22, 27, 29
    String[][] Angka = {
        {"1","3","5"},
        {"14","19","20"},
        {"22","27","29"}
    };

    System.out.println("isi Array Angka: ");
    
    // for (int i = 0; i < Angka.length; i++) {
    //     for (int j = 0; j < Angka[i].length; j++) {
    //         System.out.print(Angka[i][j]+"\t");
    //     }
    //     System.out.println();
    // }
// (22, 19, 44, 60, 72)
    LinkedList<Integer> listAngka = new LinkedList<>();

    listAngka.add(22);
    listAngka.add(19);
    listAngka.add(44);
    listAngka.add(60);
    listAngka.add(72);
    
    System.out.println(listAngka);



    }
}
