import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.*;

public class DS_SoLonThu2VaSoNhoThu2 {
    public static void main(String[] args) {
        DatagramSocket socket = null;
        try {
            socket = new DatagramSocket();
            String mess = ";B22DCCN567;LKETEk7B";
            byte[] sentData = mess.getBytes();
            DatagramPacket sentPacket = new DatagramPacket(sentData, sentData.length, InetAddress.getByName("203.162.10.109"), 2207);
            socket.send(sentPacket);

            byte[] receiveData = new byte[1024];
            DatagramPacket receivePacket = new DatagramPacket(receiveData, receiveData.length);
            socket.receive(receivePacket);
            String receiveString = new String (receivePacket.getData(), 0, receivePacket.getLength());
            System.out.println(receiveString);

            String[] part = receiveString.split(";");
            String id = part[0];
            String[] numString = part[1].split(",");
            int[] numlist = new int[numString.length];

            for ( int i = 0; i < numString.length; i++) {
                numlist[i] = Integer.parseInt(numString[i]);
            }

            Arrays.sort(numlist);

            int soBeThu2 = numlist[numlist.length-2];
            int soLonThu2 = numlist[1];

            String res = id + ";" + soBeThu2 + "," + soLonThu2;
            byte[] resData = res.getBytes();
            DatagramPacket respacket = new DatagramPacket(resData, 0, resData.length, InetAddress.getByName("203.162.10.109"), 2207);
            socket.send(respacket);
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }


}
