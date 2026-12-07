package network;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server
{
    private final int port;

    // ThreadPool 생성
    private final int poolCount = 10;
    private final ExecutorService threadPool = Executors.newFixedThreadPool(poolCount);

    public Server(int port)
    {
        this.port = port;
    }

    // 서버 실행
    public void start()
    {
        // 서버 소켓 생성
        try (ServerSocket serverSocket = new ServerSocket(port))
        {
            System.out.println("Server Start");
            System.out.println("PORT : " + port);

            while (true)
            {
                System.out.println("Waiting for Client...");

                // `accept()` : 클라이언트가 접속할 때 까지 현재 스레드를 대기 시키는 Blocking 메소드
                // 접속 => 해당 클라이언트와 통신 할 수 있는 새로운 Socket 객체 반환
                Socket socket = serverSocket.accept();

                System.out.println("Client Connected");

                // 클라이언트 처리 스레드 생성
                ClientHandler handler = new ClientHandler(socket);

                // ClientHandle 스레드는 각 연결된 클라이언트를 담당
                // Thread thread = new Thread(handler);
                // thread.start();

                // ThreadPool에 작업 등록
                threadPool.execute(handler);
            }
        }
        catch (IOException e)
        {
            e.printStackTrace();
        }
        finally
        {
            // 새로운 작업 등록 중단, 이미 등록된 작업은 계속 처리
            threadPool.shutdown();
        }
    }
}
