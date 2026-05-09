public class Dompet {
    private double saldo;
    private int pin;

    public Dompet(double saldo, int pin) {
        this.setsaldo(saldo);
        this.setpin(pin);
    }

    public double getsaldo() { return this.saldo; }
    public int getpin() { return this.pin; }

    public void setsaldo(double saldo) {
        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            System.out.println("Saldo tidak boleh negatif!");
        }
    }

    public void setpin(int pin) {
        if (pin >= 0) {
            this.pin = pin;
        } else {
            System.out.println("PIN tidak valid!");
        }
    }

    public void cekSaldo() {
        System.out.println("Saldo saat ini: " + this.saldo);
    }

    public void tampilkanInformasi() {
        System.out.println("\n=== DATA DOMPET ===");
        System.out.println("Saldo : " + this.saldo);
        System.out.println("PIN   : " + this.pin);
    }
}

