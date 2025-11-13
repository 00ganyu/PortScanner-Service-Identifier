import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("----- Java Cybersecurity Tool -----");
        System.out.print("Enter target IP / Domain: ");
        String host = sc.nextLine();

        System.out.print("Enter start port: ");
        int start = sc.nextInt();

        System.out.print("Enter end port: ");
        int end = sc.nextInt();

        PortScanner scanner = new PortScanner(host, start, end);
        scanner.scan();
        sc.close();
    }
    
}
