import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class SS_ChuanHoa {
    public static void main(String[] args) {
        DatagramSocket socket = null;
        try {
            socket = new DatagramSocket();
            String mess = ";B22DCCN567;3kS9jRDL";
            byte[] messbyte = mess.getBytes();
            DatagramPacket messPacket = new DatagramPacket(messbyte, messbyte.length, InetAddress.getByName("203.162.10.109"), 2208);
            socket.send(messPacket);

            byte[] nhandatabyte = new byte[1024];
            DatagramPacket nhanPacket = new DatagramPacket(nhandatabyte, 0, nhandatabyte.length);
            socket.receive(nhanPacket);
            String nhanString = new String(nhanPacket.getData(), 0, nhanPacket.getLength());
            System.out.println(nhanString);

            String[] tach = nhanString.split(";");
            String ma = tach[0];
            String[] data = tach[1].trim().split("\\s+");

            // for(int i =0; i< data.length; i++){
            //     System.out.println(data[i]);
            // }
            StringBuffer sb = new StringBuffer();

            for (String s : data) {
                sb.append(Character.toUpperCase(s.charAt(0)));
                sb.append(s.substring(1).toLowerCase());
                sb.append(" ");
            }

            String res = sb.toString();
            //System.out.println(res);
            String a = ma + ";" + res;
            byte[] resbyte = a.getBytes();
            DatagramPacket resPacket = new DatagramPacket(resbyte, resbyte.length, InetAddress.getByName("203.162.10.109"), 2208);
            socket.send(resPacket);


        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
