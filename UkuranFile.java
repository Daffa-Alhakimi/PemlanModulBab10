import java.io.File;

public class UkuranFile {
    public static void main(String[] args) {

        File file = new File("test.txt");

        if (file.exists()) {

            double ukuran = file.length();

            if (ukuran < 1024 * 1024) {

                System.out.println("Ukuran file: "
                        + (ukuran / 1024)
                        + " KB");

            } else {

                System.out.println("Ukuran file: "
                        + (ukuran / (1024 * 1024))
                        + " MB");

            }

        } else {

            System.out.println("File tidak ditemukan");

        }
    }
}