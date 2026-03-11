import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner i = new Scanner(System.in);
        System.out.println("Iwan");
        
        System.out.println("Namamu: ");
        String nama = i.nextLine();

        System.out.println("Halo " + nama);
        i.close();
    }
}
