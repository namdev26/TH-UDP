import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Collections;

public class SS_SapXepChuoiNguoc {
    public static void main(String[] args) {
        DatagramSocket socket = null;
        try {
            
            socket = new DatagramSocket();
            String mess = ";B22DCCN567;U20bPQlQ";
            byte[] messbyte = mess.getBytes();
            DatagramPacket datagramPacket = new DatagramPacket(messbyte, messbyte.length, InetAddress.getByName("203.162.10.109"), 2208);
            socket.send(datagramPacket);

            byte[] databyte = new byte[1024];
            DatagramPacket nhan = new DatagramPacket(databyte, databyte.length);
            socket.receive(nhan);
            String dataString = new String(nhan.getData(), 0, nhan.getLength());
            System.out.println(dataString);

            String[] tach = dataString.trim().split(";");
            String id = tach[0];
            String[] data = tach[1].split("\\s+");

            Arrays.sort(data, String.CASE_INSENSITIVE_ORDER);

            Collections.reverse(Arrays.asList(data));

            StringBuffer sb = new StringBuffer();
            for ( int i =0; i < data.length; i++){
                if (i != data.length -1){
                    sb.append(data[i]);
                    sb. append(",");
                }
                else{
                    sb.append(data[i]);
                }
            }

            String res = sb.toString();

            String ress = id + ";" + res;
            byte[] resbyte = ress.getBytes();
            DatagramPacket resPacket = new DatagramPacket(resbyte, resbyte.length, InetAddress.getByName("203.162.10.109"), 2208);
            socket.send(resPacket);

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
