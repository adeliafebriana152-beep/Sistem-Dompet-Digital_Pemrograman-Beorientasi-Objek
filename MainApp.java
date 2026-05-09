import java.util.Date;

public class MainApp {
    public static void main(String[] args) {

        User user1 = new User(1527, "Adelia Febriana", "adelia15@gmail.com", "Adelia15", "08814861456");
        User user2 = new User(0627, "Emilia", "emil06@gmail.com", "Emil1", "0881345678");

        System.out.println("=== SISTEM AUTENTIKASI USER ===");

        System.out.println("\nAkses Data.");
        boolean status1 = user1.login("adelia15@gmail.com", "Adelia15"); 
    
        if (status1) {
            user1.tampilkanProfil();
        } else {
            System.out.println("Sistem: Gagal memuat profil. Harap login kembali.");
        }
        System.out.println("\n===============================");
        user1.logout();

        System.out.println("\nAkses Data.");
        boolean status2 = user2.login("emil06.gmail.com", "Emil151"); 
    
        if (status2) {
            user2.tampilkanProfil();
        } else {
            System.out.println("Sistem: Gagal memuat profil. Harap login kembali.");

        System.out.println("\n===============================");
        user2.logout();
        }


        
    
        Dompet dompet = new Dompet(50000, 1234);
        dompet.tampilkanInformasi();

        System.out.println("\n--- TEST TOPUP ---");
        TopUp t1 = new TopUp(1, 100000, new Date(), "BCA", "0012345");
        t1.tampilkanInformasi();
        t1.processTopup(dompet,1234);

        System.out.println("\n--- TEST TOPUP ILLEGAL---");
        TopUp t2 = new TopUp(5, -50000, new Date(), "Mandiri", "009988");
        t2.tampilkanInformasi();
        t2.processTopup(dompet,4321);
    

        Dompet dompet2 = new Dompet(100000, 1234);
        dompet2.tampilkanInformasi();
        
        System.out.println("\n--- TEST PAYMENT ---");
        Payment p1 = new Payment(2, 30000, new Date(), 101 ,"Indomaret", "INV-001");
        p1.tampilkanInformasi();
        p1.processPayment(dompet2,1234);

        System.out.println("\n--- TEST PAYMENT ILLEGAL ---");
        Payment p2 = new Payment(3, 200000, new Date(), 102,"Alfart", "INV-002");
        p2.tampilkanInformasi();
        p2.processPayment(dompet2,4321);
    

        Dompet dompet3 = new Dompet(500000, 1234);
        dompet3.tampilkanInformasi();
        
        System.out.println("\n--- TEST TRANSFER ---");
        Transfer tr1 = new Transfer(4, 250000, new Date(),201, "Budi","Bank Lain", "014");
        tr1.tampilkanInformasi();
        tr1.processTransfer(dompet3,1234);

        System.out.println("\n--- TEST TRANSFER ILLEGAL ---");
        Transfer tr2 = new Transfer(5, -1000, new Date(), 202,"Ani","Antar Rekening", "002");
        tr1.tampilkanInformasi();
        tr2.processTransfer(dompet3,4321);
}
}