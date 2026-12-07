
// 서버 프로그램의 시작점
// 서버 객체의 생성 및 실행 담당
// 실제 네트워크 통신 로직 => `Server` 클래스에서 관리
// 프로그램 실행 및 초기화

import network.Server;

public class ServerApp
{
    public static void main(String[] args)
    {
        Server server = new Server(5000);
        server.start();
    }
}
