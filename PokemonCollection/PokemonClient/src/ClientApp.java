import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.SwingUtilities;

import network.Client;
import view.MainFrame;

public class ClientApp
{
    public static void main(String[] args)
    {
        Client client = new Client("127.0.0.1", 5000);

        client.connect();

        // 네트워크 수신 스레드와 UI 처리 스레드 구분
        SwingUtilities.invokeLater(() ->
        {
            MainFrame frame = new MainFrame();

            frame.addWindowListener(new WindowAdapter()
            {
                // 윈도우가 닫힐 때 발생하는 이벤트
                @Override
                public void windowClosing(WindowEvent e)
                {
                    client.disconnect();
                }
            });

            frame.setVisible(true);
        });
    }
}