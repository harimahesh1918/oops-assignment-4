import java.net.*;

public class UDPServer {
    public static void main(String[] args) {
        DatagramSocket socket = null;
        try {
            socket = new DatagramSocket(8888);
            System.out.println("🔵 Server started. Waiting for discovery requests...");

            byte[] buffer = new byte[1024];

            while (true) {
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);

                String message = new String(packet.getData(), 0, packet.getLength());
                System.out.println("📩 Received: " + message + " from " + packet.getAddress().getHostAddress());

                if (message.equals("DISCOVER_SERVER")) {
                    String reply = "SERVER_RESPONSE";
                    DatagramPacket response = new DatagramPacket(
                        reply.getBytes(),
                        reply.getBytes().length,
                        packet.getAddress(),
                        packet.getPort()
                    );
                    socket.send(response);
                    System.out.println("📤 Sent response to client: " + packet.getAddress().getHostAddress());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (socket != null) socket.close();
        }
    }
}
