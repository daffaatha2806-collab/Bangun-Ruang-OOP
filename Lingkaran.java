package LiveCode;

public class Lingkaran {
    int radius;
    int diameter;

    Lingkaran(int radius) {
        this.radius = radius;
        this.diameter = 2 * radius;
        }
    

    public void setRadius(int radius) {
        if (radius > 0) {
            this.radius = radius;
            this.diameter = 2 * radius;
        } else {
            System.out.println("Jari-jari harus lebih besar dari 0");
        }
    }
    public double hitungLuas() {
        return Math.PI * radius * radius;
    }

    public double hitungKeliling() {
        return Math.PI * diameter;
    }
}
