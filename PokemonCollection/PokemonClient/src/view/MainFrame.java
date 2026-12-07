package view;

import javax.swing.JFrame;

public class MainFrame extends JFrame
{
    public MainFrame()
    {
        setTitle("Pokemon Collection");
        setSize(1200, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
    }
}
