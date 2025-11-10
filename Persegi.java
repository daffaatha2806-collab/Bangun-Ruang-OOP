package LiveCode;

public class Persegi {
    int sisi;

    public Persegi(int sisi) {
        this.sisi = sisi;
    }

    public void setSisi(int sisi) {
        if (sisi > 0) {
            this.sisi = sisi;
        } else {
            System.out.println("Sisi harus lebih besar dari 0");
        }
    }

    public int hitungLuas() {
        return sisi * sisi;
    }

    public int hitungKeliling() {
        return 4 * sisi;
    }
}
