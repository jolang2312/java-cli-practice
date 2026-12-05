import java.util.Scanner;

public class praktikum_atm {
    public static void main(String [] args){
        //input
        Scanner jolang23 = new Scanner (System.in);
        //switch-case (nested if)
        int saldo = 500000, nominal_uang;
        String pin, menu, pecahan_uang ;

        System.out.print("----Bank Kanesa----"
            +"\nSelamat Datang Di Bank Kanesa"
            +"\nSilahkan Masukkan PIN (6 digit) :"
        );
        pin = jolang23.nextLine();
        //seleksi pin atm
        if(pin.equals("231209")){

            System.out.print("Daftar Transaksi"
                +"\n1. Cek Saldo"
                +"\n2. Tarik Tunai"
                +"\n3. Setor Tunai"
                +"\n4. Transfer"
                +"\nSilahkan Pilih Menu = "
            );
            menu = jolang23.nextLine();
            //memilih menu dengan switch-case

            switch (menu) {
                //pilihan 1       
                case "ceksaldo":
                    menu = "ceksaldo";
                    saldo=saldo;
                break;
                //pilihan 2
                case "tariktunai":
                    menu = "tariktunai";
                    System.out.print("---Menu Tarik Tunai---"
                        +"\n1. Pecahan 50k"
                        +"\n2. Pecahan 100k"
                        +"\nSilahkan Pilih Pecahan Uang = "
                    );
                    pecahan_uang = jolang23.nextLine();
                    //pecahan 50k
                      if (pecahan_uang.equals("50")|| (pecahan_uang.equals("1"))){
                        pecahan_uang = "50k";
                        System.out.print("Masukkan Nominal Tarik: Rp ");
                        nominal_uang = jolang23.nextInt();
                        if (nominal_uang % 50000 == 0){
                            saldo-=nominal_uang;

                        }else{
                            
                        }

                      }else  if (pecahan_uang.equals("100")|| (pecahan_uang.equals("2"))){

                      }

            
                default:
                    break;
            }

            //khusus struk transaksi
            System.out.println("---Struk Transaksi---"
                +"\n--------------------"
                +"\nSisa Saldo\t: Rp"+saldo
            );



        
        
        
        }else{
            System.out.println("Maaf PIN Anda Salah");
        }





    }
}
