import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Arrays;

public class DS_MaxMin {
    public static void main(String[] args) {
        DatagramSocket socket = null;
        try {
            String mess = ";B22DCCN567;UywooJef";
            byte[] gui = mess.getBytes();
            socket = new DatagramSocket();
            DatagramPacket guiPacket = new DatagramPacket(gui, gui.length, InetAddress.getByName("203.162.10.109"),
                    2207);
            socket.send(guiPacket);

            byte[] nhan = new byte[1024];
            DatagramPacket nhanDatagramPacket = new DatagramPacket(nhan, nhan.length);
            socket.receive(nhanDatagramPacket);
            String nhanString = new String(nhanDatagramPacket.getData(), 0, nhanDatagramPacket.getLength());

            String[] tach = nhanString.split(";");
            String ma = tach[0];
            String data = tach[1];
            String[] dataString = data.split(",");

            int[] dataInt = new int[dataString.length];
            for (int i = 0; i < dataString.length; i++) {
                dataInt[i] = Integer.parseInt(dataString[i]);
            }

            Arrays.sort(dataInt);

            int sobe = dataInt[0];
            int solon = dataInt[dataInt.length - 1];

            String res = ma + ";" + solon + "," + sobe;
            byte[] resbyte = res.getBytes();
            DatagramPacket resPacket = new DatagramPacket(resbyte, resbyte.length,
                    InetAddress.getByName("203.162.10.109"), 2207);
            socket.send(resPacket);

        } catch (Exception e) {
            System.out.println("loi");
        }
    }
}
