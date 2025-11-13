import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PortScanner {

    private String host;
    private int startPort;
    private int endPort;
    private ExecutorService executor = Executors.newFixedThreadPool(100);

    public PortScanner(String host, int startPort, int endPort) {
        this.host = host;
        this.startPort = startPort;
        this.endPort = endPort;
    }

    public void scan() {
        System.out.println("\nStarting scan on " + host + "...");
        long startTime = System.currentTimeMillis();

        for (int port = startPort; port <= endPort; port++) {
            executor.submit(new PortWorker(host, port));
        }

        executor.shutdown();
        while (!executor.isTerminated()) {}

        long endTime = System.currentTimeMillis();
        System.out.println("\nScan complete! Time: " + (endTime - startTime) + "ms");
    }
}
