package network;

import java.io.IOException;
import java.net.Socket;

public class Client
{
    private final String host;
    private final int port;

    private Socket socket;

    public Client(String host, int port)
    {
        this.host = host;
        this.port = port;
    }

    // 서버 연결
    public void connect()
    {
        try
        {
            // 접속할 서버의 ip 주소, port 번호 지정
            socket = new Socket(host, port);

            System.out.println("Server Connected");
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }

    // 서버 연결 종료
    public void disconnect()
    {
        try
        {
            if (socket != null && !socket.isClosed())
            {
                socket.close();

                System.out.println("Server Disconnected");
            }
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
    }
}
