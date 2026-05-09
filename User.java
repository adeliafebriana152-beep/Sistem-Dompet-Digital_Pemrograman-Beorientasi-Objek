public class User {
    private int idUser; 
    private String namaUser;
    private String email; 
    private String password; 
    private String noTelp; 

    public User(int idUser, String namaUser, String email, String password, String noTelp) {
        this.idUser = idUser;
        this.namaUser = namaUser;
        this.email = email;
        this.password = password;
        this.noTelp = noTelp;
    }

    public int getIdUser() { return idUser; }
    public String getNamaUser() { return namaUser; }
    public String getEmail() { return email; }
    public String getNoTelp() { return noTelp; }
    public String getPassword() { return password; }

    public void setPassword(String password) { this.password = password; }

    public void setEmail(String email) {
        if (email.contains("@")) {
            this.email = email;
        } else {
            System.out.println("Format email salah.");
        }
    }

    public void daftar() { 
        System.out.println("Proses pendaftaran user: " + this.namaUser); 
    }

    public boolean login(String inputEmail, String inputPassword) {
        if (this.email.equals(inputEmail) && this.password.equals(inputPassword)) {
            System.out.println("Login berhasil! Selamat datang, " + this.namaUser);
            return true;
        } else {
            System.out.println("Login gagal! Email atau Password salah.");
            return false;
        }
    } 
    public void tampilkanProfil() {
        System.out.println("--- PROFIL PENGGUNA ---");
        System.out.println("ID User   : " + this.getIdUser());
        System.out.println("Nama      : " + this.getNamaUser());
        System.out.println("Email     : " + this.getEmail());
    }

    public void logout() { 
        System.out.println("User " + this.namaUser + " telah logout."); 
    }

} 