package network;

import java.io.IOException;
import java.net.Socket;

public class ClientHandler implements Runnable
{
    private final Socket socket;

    public ClientHandler(Socket socket)
    {
        this.socket = socket;
    }

    @Override
    public void run()
    {
        try (Socket connection = socket)
        {
            // 클라이언트 연결 유지 및 종료 감지
            // `read()` : 데이터가 들어올 때까지 대기하는 Blocking 메소드
            // -1 : 상대방의 송신 스트림 종료
            while (connection.getInputStream().read() != -1)
            {
                // 메세지 처리
            }
        }
        catch (IOException e)
        {
            System.out.println("Client Error : " + e.getMessage());
        }
        finally
        {
            System.out.println("Client Disconnected");
        }
    }
}
