import java.math.BigInteger;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class DS_TongHieuSoNguyenLon {
    public static void main(String[] args) {
        DatagramSocket socket = null;
        try {
            socket = new DatagramSocket();
            String mess = ";B22DCCN567;9vdi1FYi";
            byte[] buf = mess.getBytes();
            DatagramPacket senpaccket = new DatagramPacket(buf, buf.length, InetAddress.getByName("203.162.10.109"),
                    2207);
            socket.send(senpaccket);

            byte[] nhandata = new byte[1024];
            DatagramPacket nhandatapk = new DatagramPacket(nhandata, nhandata.length);
            socket.receive(nhandatapk);
            String data = new String(nhandatapk.getData(), 0, nhandatapk.getLength());
            System.out.println(data);

            String[] tach = data.split(";");
            String requestId = tach[0];
            BigInteger so1 = new BigInteger(tach[1]);
            BigInteger so2 = new BigInteger(tach[2]);

            BigInteger tong = so1.add(so2);
            BigInteger hieu = so1.subtract(so2);

            String res = requestId + ";" + tong.toString() + "," + hieu.toString();
            byte[] ketqua = res.getBytes();
            DatagramPacket guidata = new DatagramPacket(ketqua, ketqua.length, InetAddress.getByName("203.162.10.109"),
                    2207);
            socket.send(guidata);
        } catch (Exception e) {
            System.out.println("Error");
        }
    }
}
