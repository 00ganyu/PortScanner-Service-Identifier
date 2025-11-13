import java.net.Socket;

public class PortWorker implements Runnable {

    private String host;
    private int port;

    public PortWorker(String host, int port) {
        this.host = host;
        this.port = port;
    }

    @Override
    public void run() {
        try (Socket socket = new Socket()) {
            socket.connect(new java.net.InetSocketAddress(host, port), 200);
            System.out.println("[OPEN] Port " + port + " - " + ServiceDetector.detect(port));
        } catch (Exception ignored) {}
    }
}
