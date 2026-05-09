import java.util.Date;

public class Transaksi {
    private int idTransaksi;
    private double amount;
    private Date tglTransaksi;
    
    public Transaksi(int idTransaksi, double amount, Date tglTransaksi) {
        setIdTransaksi (idTransaksi);
        setAmount (amount);
        this.tglTransaksi = tglTransaksi;
    } 
 
    public int getIdTransaksi() {return this.idTransaksi;}
    public double getAmount() {return this.amount;}
    public Date getTglTransaksi() {return this.tglTransaksi;}

    public void setIdTransaksi(int idTransaksi) {
        if (idTransaksi > 0) {
            this.idTransaksi = idTransaksi;
        } else {
            System.out.println("ID Transaksi harus lebih besar dari 0.");
        }
    }

    public void setAmount(double amount) {
        if (amount > 0) {
            this.amount = amount;
        } else {
            System.out.println("Masukkan Jumlah lebih dari 0.");
        }
    }

    public void jalankanCekSaldo(Dompet d) {
        d.cekSaldo();
    }

    public void tampilkanInformasi() {
        System.out.println("=== Detail Transaksi ===");
        System.out.println("ID Transaksi     : " + this.idTransaksi);
        System.out.println("Tanggal Transaksi: " + this.tglTransaksi);
        System.out.println("Ammount          : " + getAmount());
    }
}

class TopUp extends Transaksi {
    private String asalBank;
    private String norekAsal;

    public TopUp(int id, double amount, Date tgl, String asalBank, String norekAsal) {
        super(id, amount, tgl);
        this.asalBank = asalBank;
        this.norekAsal = norekAsal;
    }

    public String getAsalBank() { return this.asalBank; }
    public String getNorekAsal() { return this.norekAsal; }

    public void processTopup(Dompet d, int inputPin) {
        if (inputPin != d.getpin()) {
        System.out.println("TopUp Gagal: PIN Salah! Keamanan akun terjaga.");
        return; 
        }
        if (getAmount() > 0) {
            d.setsaldo(d.getsaldo() + getAmount());
            System.out.println("TopUp berhasil dari " + this.asalBank + " sebesar +" + getAmount());
            jalankanCekSaldo(d);
        } else {
            System.out.println("TopUp gagal!");
        }
    }
    @Override
    public void tampilkanInformasi() {
        super.tampilkanInformasi();
        System.out.println("Asal Bank        : " + this.asalBank);
        System.out.println("Nomor Rekening   : " + this.norekAsal);
    }
}

class Payment extends Transaksi {
    private int idMerchant;
    private String namaMerchant;
    private String noInvoice;

    public Payment(int id, double amount, Date tgl, int idMerchant, String namaMerchant, String noInvoice) {
        super(id,amount,tgl);
        this.idMerchant = idMerchant;
        this.namaMerchant = namaMerchant;
        this.noInvoice = noInvoice;
    }

    public int getIdMerchant() { return this.idMerchant; }
    public String getNamaMerchant() { return this.namaMerchant; }
    public String getNoInvoice() { return this.noInvoice; }

    public boolean processPayment(Dompet d, int inputPin) {
        if (inputPin != d.getpin()) {
        System.out.println("Transaksi Gagal: PIN Salah!");
        return false;
        }
        if (getAmount() <= d.getsaldo()) {
            d.setsaldo(d.getsaldo() - getAmount());
            System.out.println("Payment ke " + this.namaMerchant + " berhasil: -" + getAmount());
            jalankanCekSaldo(d);
            return true;
        } else {
            System.out.println("Payment gagal! Saldo tidak cukup.");
            jalankanCekSaldo(d);
            return false;
        }
    }
    @Override
    public void tampilkanInformasi() {
        super.tampilkanInformasi();
        System.out.println("Id Merchant      : " + this.idMerchant);
        System.out.println("Nama Merchant    : " + this.namaMerchant);
        System.out.println("No Invoice       : " + this.noInvoice);
    }
}

class Transfer extends Transaksi {
    private int idPenerima;
    private String namaPenerima;
    private String transferType;
    private String kodeBank;

    public Transfer(int id, double amount,Date tgl, int idPenerima, String namaPenerima, String transferType, String kodeBank) {
        super(id,amount,tgl);
        this.idPenerima = idPenerima;
        this.namaPenerima = namaPenerima;
        this.transferType = transferType;
        this.kodeBank = kodeBank;
    }


    public int getIdPenerima() { return this.idPenerima; }
    public String getNamaPenerima() { return this.namaPenerima; }
    public String getTransferType() { return this.transferType; }
    public String getKodeBank() { return this.kodeBank; }

    public boolean processTransfer(Dompet d, int inputPin) {
        if (inputPin != d.getpin()) {
        System.out.println("Transaksi Gagal: PIN Salah!");
        return false;
        }
        if (getAmount() > 0 && getAmount() <= d.getsaldo()) {
            d.setsaldo(d.getsaldo() - getAmount());
            System.out.println("Transfer ke " + this.namaPenerima + " berhasil: -" + getAmount());
            jalankanCekSaldo(d);
            return true;
        } else {
            System.out.println("Transfer gagal!");
            jalankanCekSaldo(d);
            return false;
        }
    }
    @Override
    public void tampilkanInformasi() {
        super.tampilkanInformasi();
        System.out.println("Id Penerima      : " + this.idPenerima);
        System.out.println("Nama Penerima    : " + this.namaPenerima);
        System.out.println("Tipe Transfer    : " + this.transferType);
        System.out.println("Kode Bank        : " + this.kodeBank);
    }
}